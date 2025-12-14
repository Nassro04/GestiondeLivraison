import React, { useState, useEffect } from 'react';
import { DeliveryService, DriverService } from '../services/api';
import { Card, Badge, Skeleton } from '../components/common/Components';
import { useToast } from '../context/ToastContext';
import { Truck, MapPin, User, Calendar, Clock, CheckCircle, Search, Filter } from 'lucide-react';

const Deliveries = () => {
    const [deliveries, setDeliveries] = useState([]);
    const [drivers, setDrivers] = useState([]);
    const [loading, setLoading] = useState(true);
    const [filterStatus, setFilterStatus] = useState('ALL');
    const [selectedDelivery, setSelectedDelivery] = useState(null);
    const [showAssignModal, setShowAssignModal] = useState(false);
    const [selectedDriverId, setSelectedDriverId] = useState('');

    const { success, error, info } = useToast();

    useEffect(() => {
        fetchData();
    }, []);

    const fetchData = async () => {
        try {
            const [deliveriesData, driversData] = await Promise.all([
                DeliveryService.getAll(),
                DriverService.getAll()
            ]);
            setDeliveries(deliveriesData);
            setDrivers(driversData);
        } catch (err) {
            console.error("Error fetching data:", err);
            error("Erreur lors du chargement des données.");
        } finally {
            setTimeout(() => setLoading(false), 600);
        }
    };

    const handleAssignDriver = async () => {
        if (!selectedDelivery || !selectedDriverId) return;
        try {
            // Mock update
            const updatedDelivery = { ...selectedDelivery, driver: { id: selectedDriverId } };
            await DeliveryService.update(selectedDelivery.id, updatedDelivery);
            setShowAssignModal(false);
            success("Chauffeur assigné avec succès !");
            fetchData();
        } catch (err) {
            console.error("Error assigning driver:", err);
            error("Impossible d'assigner le chauffeur.");
        }
    };

    const handleUpdateStatus = async (id, newStatus) => {
        try {
            await DeliveryService.updateStatus(id, newStatus);
            success(`Statut mis à jour : ${newStatus}`);
            fetchData();
        } catch (err) {
            console.error("Error updating status:", err);
            error("Échec de la mise à jour du statut.");
        }
    };

    const getStatusColor = (status) => {
        switch (status) {
            case 'DELIVERED': return 'success';
            case 'IN_TRANSIT': return 'info';
            case 'PENDING': return 'warning';
            case 'FAILED': return 'danger';
            default: return 'secondary';
        }
    };

    const filteredDeliveries = deliveries.filter(d => filterStatus === 'ALL' || d.status === filterStatus);

    return (
        <div className="space-y-8 animate-in slide-in-from-bottom-4 duration-500">
            <div className="flex flex-col sm:flex-row justify-between items-center gap-4">
                <div>
                    <h1 className="text-3xl font-bold text-gray-900 tracking-tight">Livraisons</h1>
                    <p className="text-gray-500 mt-1">Gérez l'affectation et le suivi des courses</p>
                </div>
                <div className="flex items-center gap-3 w-full sm:w-auto">
                    <div className="relative flex-1 sm:flex-none">
                        <Filter size={20} className="absolute left-3 top-1/2 -translate-y-1/2 text-gray-400" />
                        <select
                            className="w-full sm:w-auto pl-10 pr-8 py-2.5 border border-gray-200 rounded-xl focus:outline-none focus:ring-4 focus:ring-indigo-500/10 focus:border-indigo-500 bg-white font-medium appearance-none shadow-sm"
                            value={filterStatus}
                            onChange={(e) => setFilterStatus(e.target.value)}
                        >
                            <option value="ALL">Tous les statuts</option>
                            <option value="PENDING">En attente</option>
                            <option value="IN_TRANSIT">En transit</option>
                            <option value="DELIVERED">Livré</option>
                        </select>
                    </div>
                </div>
            </div>

            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
                {loading ? (
                    [...Array(6)].map((_, i) => (
                        <div key={i} className="p-6 rounded-2xl bg-white border border-gray-100 shadow-sm space-y-4">
                            <div className="flex justify-between">
                                <Skeleton width="w-1/3" height="h-6" />
                                <Skeleton width="w-20" height="h-6" className="rounded-full" />
                            </div>
                            <Skeleton width="w-3/4" height="h-4" />
                            <Skeleton width="w-1/2" height="h-4" />
                            <Skeleton width="w-full" height="h-10" className="rounded-xl mt-4" />
                        </div>
                    ))
                ) : filteredDeliveries.map(delivery => (
                    <div key={delivery.id} className="relative group perspective-1000">
                        <Card className="hover:shadow-glow hover:-translate-y-1 transition-all duration-300 border-indigo-50 h-full flex flex-col justify-between">
                            <div>
                                <div className="flex justify-between items-start mb-5">
                                    <div className="flex items-center gap-3">
                                        <div className={`p-2.5 rounded-xl ${delivery.status === 'DELIVERED' ? 'bg-green-50 text-green-600' : 'bg-indigo-50 text-indigo-600'}`}>
                                            <Truck size={20} />
                                        </div>
                                        <div>
                                            <h3 className="font-bold text-gray-900 text-lg">CMD-{delivery.orderId}</h3>
                                            <p className="text-xs text-gray-400 font-medium">#{delivery.id}</p>
                                        </div>
                                    </div>
                                    <Badge variant={getStatusColor(delivery.status)}>{delivery.status}</Badge>
                                </div>

                                <div className="space-y-4 mb-6">
                                    <div className="flex items-start gap-3 text-sm text-gray-600 bg-gray-50/50 p-3 rounded-xl border border-gray-100/50">
                                        <MapPin size={18} className="mt-0.5 text-indigo-400 shrink-0" />
                                        <span className="font-medium">{delivery.address}</span>
                                    </div>

                                    <div className="flex items-center justify-between text-sm text-gray-500 px-1">
                                        <div className="flex items-center gap-2">
                                            <Calendar size={16} className="text-gray-400" />
                                            <span>{new Date(delivery.scheduledDate).toLocaleDateString()}</span>
                                        </div>
                                        <div className="flex items-center gap-2">
                                            <Clock size={16} className="text-gray-400" />
                                            <span>{new Date(delivery.scheduledDate).toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })}</span>
                                        </div>
                                    </div>

                                    <div className="flex items-center gap-3 text-sm pt-2 border-t border-gray-50">
                                        <div className={`p-1.5 rounded-lg ${delivery.driver ? 'bg-blue-50 text-blue-500' : 'bg-orange-50 text-orange-500'}`}>
                                            <User size={16} />
                                        </div>
                                        {delivery.driver ? (
                                            <span className="font-semibold text-gray-900">{delivery.driver.firstName} {delivery.driver.lastName}</span>
                                        ) : (
                                            <span className="text-orange-500 font-medium italic">Non assigné</span>
                                        )}
                                    </div>
                                </div>
                            </div>

                            <div className="pt-4 mt-2 border-t border-gray-100">
                                {!delivery.driver ? (
                                    <button
                                        onClick={() => { setSelectedDelivery(delivery); setShowAssignModal(true); }}
                                        className="w-full py-2.5 rounded-xl border-dashed border-2 border-indigo-200 text-indigo-600 font-semibold hover:bg-indigo-50 hover:border-indigo-300 transition-all flex items-center justify-center gap-2"
                                    >
                                        <User size={18} /> Assigner un chauffeur
                                    </button>
                                ) : (
                                    delivery.status !== 'DELIVERED' ? (
                                        <button
                                            onClick={() => handleUpdateStatus(delivery.id, 'DELIVERED')}
                                            className="w-full py-2.5 rounded-xl bg-green-50 text-green-700 font-semibold hover:bg-green-100 transition-all flex items-center justify-center gap-2"
                                        >
                                            <CheckCircle size={18} /> Marquer comme livré
                                        </button>
                                    ) : (
                                        <div className="w-full py-2.5 rounded-xl bg-gray-50 text-gray-400 font-medium flex items-center justify-center gap-2 cursor-default">
                                            <CheckCircle size={18} /> Livraison terminée
                                        </div>
                                    )
                                )}
                            </div>
                        </Card>
                    </div>
                ))}
            </div>

            {showAssignModal && (
                <div className="fixed inset-0 bg-slate-900/40 backdrop-blur-sm flex items-center justify-center z-50 p-4 animate-in fade-in duration-200">
                    <div className="bg-white rounded-3xl w-full max-w-md shadow-2xl p-8 scale-100 animate-in zoom-in-95 border border-white/20">
                        <div className="text-center mb-8">
                            <div className="w-16 h-16 bg-indigo-50 rounded-full flex items-center justify-center mx-auto mb-4 text-indigo-600">
                                <User size={32} />
                            </div>
                            <h2 className="text-2xl font-bold text-gray-900">Assigner un Chauffeur</h2>
                            <p className="text-gray-500 mt-2">Sélectionnez le chauffeur responsable de la livraison <span className="font-mono font-semibold text-indigo-600">CMD-{selectedDelivery?.orderId}</span></p>
                        </div>

                        <div className="space-y-6">
                            <div className="relative">
                                <select
                                    className="w-full border border-gray-200 rounded-xl px-4 py-3.5 outline-none focus:ring-4 focus:ring-indigo-500/10 focus:border-indigo-500 appearance-none bg-white font-medium"
                                    value={selectedDriverId}
                                    onChange={(e) => setSelectedDriverId(e.target.value)}
                                >
                                    <option value="">-- Choisir un chauffeur --</option>
                                    {drivers.map(driver => (
                                        <option key={driver.id} value={driver.id}>
                                            {driver.firstName} {driver.lastName} • {driver.status}
                                        </option>
                                    ))}
                                </select>
                                <User className="absolute right-4 top-1/2 -translate-y-1/2 text-gray-400 pointer-events-none" size={20} />
                            </div>

                            <div className="grid grid-cols-2 gap-3">
                                <button onClick={() => setShowAssignModal(false)} className="w-full py-3 text-gray-600 hover:bg-gray-100 rounded-xl transition-all font-semibold">Annuler</button>
                                <button onClick={handleAssignDriver} className="w-full py-3 bg-indigo-600 text-white rounded-xl hover:bg-indigo-700 hover:shadow-lg hover:shadow-indigo-500/30 transition-all font-semibold">Confirmer</button>
                            </div>
                        </div>
                    </div>
                </div>
            )}
        </div>
    );
};

export default Deliveries;
