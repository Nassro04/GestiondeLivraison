import React, { useState, useEffect } from 'react';
import { DriverService } from '../services/api';
import { Card, Badge, TableSkeleton } from '../components/common/Components';
import { useToast } from '../context/ToastContext';
import { User, Plus, Search, Filter, Phone, Mail, FileText, CheckCircle, XCircle, Clock, Trash2, Edit } from 'lucide-react';

const Drivers = () => {
    const [drivers, setDrivers] = useState([]);
    const [loading, setLoading] = useState(true);
    const [searchTerm, setSearchTerm] = useState('');
    const [showModal, setShowModal] = useState(false);
    const [modalMode, setModalMode] = useState('CREATE'); // 'CREATE' or 'EDIT'
    const [editingId, setEditingId] = useState(null);

    const { success, error } = useToast();

    const [formData, setFormData] = useState({
        firstName: '',
        lastName: '',
        email: '',
        phone: '',
        licenseNumber: '',
        status: 'AVAILABLE'
    });

    useEffect(() => {
        fetchDrivers();
    }, []);

    const fetchDrivers = async () => {
        try {
            const data = await DriverService.getAll();
            setDrivers(data);
        } catch (err) {
            console.error("Error fetching drivers:", err);
            error("Impossible de charger la liste des chauffeurs.");
        } finally {
            setLoading(false);
        }
    };

    const handleOpenCreate = () => {
        setFormData({
            firstName: '',
            lastName: '',
            email: '',
            phone: '',
            licenseNumber: '',
            status: 'AVAILABLE'
        });
        setModalMode('CREATE');
        setShowModal(true);
    };

    const handleOpenEdit = (driver) => {
        setFormData({
            firstName: driver.firstName,
            lastName: driver.lastName,
            email: driver.email || '',
            phone: driver.phone || '',
            licenseNumber: driver.licenseNumber || '',
            status: driver.status
        });
        setEditingId(driver.id);
        setModalMode('EDIT');
        setShowModal(true);
    };

    const handleDelete = async (id) => {
        if (window.confirm("Êtes-vous sûr de vouloir supprimer ce chauffeur ?")) {
            try {
                await DriverService.delete(id);
                success("Chauffeur supprimé avec succès.");
                fetchDrivers();
            } catch (err) {
                console.error("Error deleting driver:", err);
                error("Impossible de supprimer le chauffeur (il peut avoir des livraisons actives).");
            }
        }
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            if (modalMode === 'CREATE') {
                await DriverService.create(formData);
                success("Chauffeur créé avec succès !");
            } else {
                await DriverService.update(editingId, formData);
                success("Chauffeur mis à jour avec succès !");
            }
            setShowModal(false);
            fetchDrivers();
        } catch (err) {
            console.error("Error saving driver:", err);
            error("Erreur lors de l'enregistrement.");
        }
    };

    const getStatusInfo = (status) => {
        switch (status) {
            case 'AVAILABLE': return { color: 'success', icon: CheckCircle };
            case 'BUSY': return { color: 'warning', icon: Clock };
            case 'OFFLINE': return { color: 'secondary', icon: XCircle };
            default: return { color: 'info', icon: User };
        }
    };

    const filteredDrivers = drivers.filter(driver =>
        driver.lastName.toLowerCase().includes(searchTerm.toLowerCase()) ||
        driver.firstName.toLowerCase().includes(searchTerm.toLowerCase()) ||
        driver.email?.toLowerCase().includes(searchTerm.toLowerCase())
    );

    return (
        <div className="space-y-6 animate-in slide-in-from-bottom-4 duration-500">
            <div className="flex justify-between items-center">
                <div>
                    <h1 className="text-3xl font-bold text-gray-900 tracking-tight">Gestion des Chauffeurs</h1>
                    <p className="text-gray-500 mt-1">Administrez votre flotte de livreurs</p>
                </div>
                <button
                    onClick={handleOpenCreate}
                    className="btn-gradient px-6 py-2.5 rounded-xl font-semibold flex items-center gap-2"
                >
                    <Plus size={20} />
                    Nouveau Chauffeur
                </button>
            </div>

            <Card>
                <div className="flex flex-col md:flex-row gap-4 mb-6">
                    <div className="relative flex-1">
                        <Search className="absolute left-3 top-1/2 transform -translate-y-1/2 text-gray-400" size={20} />
                        <input
                            type="text"
                            placeholder="Rechercher par nom ou email..."
                            className="pl-10 pr-4 py-3 w-full border border-gray-200 rounded-xl focus:outline-none focus:ring-4 focus:ring-indigo-500/10 focus:border-indigo-500 transition-all font-medium"
                            value={searchTerm}
                            onChange={(e) => setSearchTerm(e.target.value)}
                        />
                    </div>
                </div>

                <div className="overflow-x-auto">
                    <table className="w-full">
                        <thead>
                            <tr className="text-left border-b border-gray-100/80">
                                <th className="pb-4 font-semibold text-gray-500 pl-4 text-sm uppercase tracking-wider">Chauffeur</th>
                                <th className="pb-4 font-semibold text-gray-500 text-sm uppercase tracking-wider">Contact</th>
                                <th className="pb-4 font-semibold text-gray-500 text-sm uppercase tracking-wider">Permis</th>
                                <th className="pb-4 font-semibold text-gray-500 text-sm uppercase tracking-wider">Statut</th>
                                <th className="pb-4 font-semibold text-gray-500 text-sm uppercase tracking-wider text-right pr-4">Actions</th>
                            </tr>
                        </thead>
                        <tbody className="divide-y divide-gray-50">
                            {loading ? (
                                <TableSkeleton cols={5} rows={5} />
                            ) : filteredDrivers.map((driver) => (
                                <tr key={driver.id} className="group hover:bg-gray-50/50 transition-colors">
                                    <td className="py-4 pl-4">
                                        <div className="flex items-center gap-3">
                                            <div className="p-2.5 bg-indigo-50 text-indigo-600 rounded-xl">
                                                <User size={20} />
                                            </div>
                                            <div>
                                                <p className="font-bold text-gray-900">{driver.firstName} {driver.lastName}</p>
                                                <p className="text-xs text-gray-400">ID: {driver.id}</p>
                                            </div>
                                        </div>
                                    </td>
                                    <td className="py-4">
                                        <div className="text-sm space-y-1">
                                            <p className="text-gray-600 flex items-center gap-2"><Mail size={14} /> {driver.email}</p>
                                            <p className="text-gray-600 flex items-center gap-2"><Phone size={14} /> {driver.phone}</p>
                                        </div>
                                    </td>
                                    <td className="py-4">
                                        <div className="text-sm text-gray-600 flex items-center gap-2">
                                            <FileText size={14} /> {driver.licenseNumber}
                                        </div>
                                    </td>
                                    <td className="py-4">
                                        <Badge variant={getStatusInfo(driver.status).color}>{driver.status}</Badge>
                                    </td>
                                    <td className="py-4 text-right pr-4">
                                        <div className="flex items-center justify-end gap-2 opacity-0 group-hover:opacity-100 transition-opacity">
                                            <button
                                                onClick={() => handleOpenEdit(driver)}
                                                className="text-gray-400 hover:text-indigo-600 p-2 hover:bg-indigo-50 rounded-lg transition-all"
                                                title="Modifier"
                                            >
                                                <Edit size={18} />
                                            </button>
                                            <button
                                                onClick={() => handleDelete(driver.id)}
                                                className="text-gray-400 hover:text-red-600 p-2 hover:bg-red-50 rounded-lg transition-all"
                                                title="Supprimer"
                                            >
                                                <Trash2 size={18} />
                                            </button>
                                        </div>
                                    </td>
                                </tr>
                            ))}
                        </tbody>
                    </table>
                    {filteredDrivers.length === 0 && !loading && (
                        <div className="text-center py-16">
                            <p className="text-gray-500">Aucun chauffeur trouvé.</p>
                        </div>
                    )}
                </div>
            </Card>

            {/* Modal de création/édition */}
            {showModal && (
                <div className="fixed inset-0 bg-slate-900/40 backdrop-blur-sm flex items-center justify-center z-50 p-4 animate-in fade-in duration-200">
                    <div className="bg-white rounded-2xl w-full max-w-lg shadow-2xl scale-100 animate-in zoom-in-95 duration-200 border border-white/20">
                        <div className="p-6 border-b border-gray-100 flex justify-between items-center bg-gray-50/50 rounded-t-2xl">
                            <h2 className="text-xl font-bold text-gray-900">
                                {modalMode === 'CREATE' ? 'Nouveau Chauffeur' : 'Modifier le Chauffeur'}
                            </h2>
                            <button
                                onClick={() => setShowModal(false)}
                                className="w-8 h-8 flex items-center justify-center rounded-full hover:bg-gray-200 text-gray-500 transition-colors"
                            >
                                ✕
                            </button>
                        </div>
                        <form onSubmit={handleSubmit} className="p-6 space-y-5">
                            <div className="grid grid-cols-2 gap-4">
                                <div className="space-y-1.5">
                                    <label className="text-sm font-semibold text-gray-700">Prénom</label>
                                    <input required type="text" className="w-full border border-gray-200 rounded-xl px-4 py-2.5 outline-none focus:ring-4 focus:ring-indigo-500/10 focus:border-indigo-500 transition-all text-sm"
                                        value={formData.firstName} onChange={e => setFormData({ ...formData, firstName: e.target.value })} />
                                </div>
                                <div className="space-y-1.5">
                                    <label className="text-sm font-semibold text-gray-700">Nom</label>
                                    <input required type="text" className="w-full border border-gray-200 rounded-xl px-4 py-2.5 outline-none focus:ring-4 focus:ring-indigo-500/10 focus:border-indigo-500 transition-all text-sm"
                                        value={formData.lastName} onChange={e => setFormData({ ...formData, lastName: e.target.value })} />
                                </div>
                            </div>
                            <div className="space-y-1.5">
                                <label className="text-sm font-semibold text-gray-700">Email</label>
                                <input required type="email" className="w-full border border-gray-200 rounded-xl px-4 py-2.5 outline-none focus:ring-4 focus:ring-indigo-500/10 focus:border-indigo-500 transition-all text-sm"
                                    value={formData.email} onChange={e => setFormData({ ...formData, email: e.target.value })} />
                            </div>
                            <div className="grid grid-cols-2 gap-4">
                                <div className="space-y-1.5">
                                    <label className="text-sm font-semibold text-gray-700">Téléphone</label>
                                    <input required type="tel" className="w-full border border-gray-200 rounded-xl px-4 py-2.5 outline-none focus:ring-4 focus:ring-indigo-500/10 focus:border-indigo-500 transition-all text-sm"
                                        value={formData.phone} onChange={e => setFormData({ ...formData, phone: e.target.value })} />
                                </div>
                                <div className="space-y-1.5">
                                    <label className="text-sm font-semibold text-gray-700">Numéro de Permis</label>
                                    <input required type="text" className="w-full border border-gray-200 rounded-xl px-4 py-2.5 outline-none focus:ring-4 focus:ring-indigo-500/10 focus:border-indigo-500 transition-all text-sm"
                                        value={formData.licenseNumber} onChange={e => setFormData({ ...formData, licenseNumber: e.target.value })} />
                                </div>
                            </div>
                            <div className="space-y-1.5">
                                <label className="text-sm font-semibold text-gray-700">Statut</label>
                                <select className="w-full border border-gray-200 rounded-xl px-4 py-2.5 outline-none focus:ring-4 focus:ring-indigo-500/10 focus:border-indigo-500 transition-all text-sm bg-white"
                                    value={formData.status} onChange={e => setFormData({ ...formData, status: e.target.value })}>
                                    <option value="AVAILABLE">Disponible</option>
                                    <option value="BUSY">Occupé</option>
                                    <option value="OFFLINE">Hors ligne</option>
                                </select>
                            </div>

                            <div className="flex justify-end gap-3 pt-6 mt-4 border-t border-gray-100">
                                <button type="button" onClick={() => setShowModal(false)} className="px-5 py-2.5 text-gray-600 hover:bg-gray-100 rounded-xl transition-colors font-semibold text-sm">Annuler</button>
                                <button type="submit" className="btn-gradient px-8 py-2.5 rounded-xl font-semibold text-sm shadow-lg shadow-indigo-500/20">
                                    {modalMode === 'CREATE' ? 'Créer le Chauffeur' : 'Sauvegarder'}
                                </button>
                            </div>
                        </form>
                    </div>
                </div>
            )}
        </div>
    );
};

export default Drivers;
