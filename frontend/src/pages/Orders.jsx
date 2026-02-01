import React, { useState, useEffect } from 'react';
import { OrderService, DriverService, DeliveryService } from '../services/api';
import { Card, Badge, TableSkeleton } from '../components/common/Components';
import { useToast } from '../context/ToastContext';
import { Package, Truck, Search, Plus, Filter, Calendar, MapPin, Trash2, CheckCircle, AlertCircle } from 'lucide-react';

const Orders = () => {
    const [orders, setOrders] = useState([]);
    const [loading, setLoading] = useState(true);
    const [filterStatus, setFilterStatus] = useState('ALL');
    const [searchTerm, setSearchTerm] = useState('');
    const [showCreateModal, setShowCreateModal] = useState(false);

    // Delivery Modal State
    const [showDeliveryModal, setShowDeliveryModal] = useState(false);
    const [selectedOrder, setSelectedOrder] = useState(null);
    const [availableDrivers, setAvailableDrivers] = useState([]);
    const [selectedDriverId, setSelectedDriverId] = useState('');
    const [deliveryLoading, setDeliveryLoading] = useState(false);

    const { success, error } = useToast();

    const [newOrder, setNewOrder] = useState({
        orderNumber: '',
        senderName: '',
        senderAddress: '',
        senderEmail: '',
        senderPhone: '',
        recipientName: '',
        recipientAddress: '',
        recipientEmail: '',
        recipientPhone: '',
        weight: ''
    });

    useEffect(() => {
        fetchOrders();
    }, []);

    const fetchOrders = async () => {
        try {
            const data = await OrderService.getAll();
            setOrders(data);
        } catch (err) {
            console.error("Error fetching orders:", err);
            error("Impossible de charger les commandes.");
        } finally {
            // Small delay to show skeleton animation
            setTimeout(() => setLoading(false), 500);
        }
    };

    const handleCreateOrder = async (e) => {
        e.preventDefault();
        try {
            const weightVal = parseFloat(newOrder.weight);
            if (isNaN(weightVal)) {
                error("Le poids doit être un nombre valide.");
                return;
            }

            const payload = {
                ...newOrder,
                weight: weightVal
            };
            await OrderService.create(payload);
            setShowCreateModal(false);
            success("Commande créée avec succès !");
            setLoading(true);
            fetchOrders();
            fetchOrders();
            setNewOrder({
                orderNumber: '',
                senderName: '', senderAddress: '', senderEmail: '', senderPhone: '',
                recipientName: '', recipientAddress: '', recipientEmail: '', recipientPhone: '',
                weight: ''
            });
        } catch (err) {
            console.error("Error creating order:", err);
            const msg = err.response?.data?.message || err.response?.data?.error || "Erreur lors de la création";
            error(msg);
        }
    };

    const handleOpenDeliveryModal = async (order) => {
        if (order.status !== 'PENDING' && order.status !== 'CONFIRMED') {
            error("La livraison ne peut être créée que pour les commandes en attente ou confirmées.");
            return;
        }
        setSelectedOrder(order);
        setSelectedDriverId('');
        setShowDeliveryModal(true);
        try {
            const drivers = await DriverService.getAvailable();
            setAvailableDrivers(drivers);
        } catch (err) {
            console.error("Error fetching drivers:", err);
            error("Impossible de charger la liste des chauffeurs.");
        }
    };

    const handleCreateDelivery = async (e) => {
        e.preventDefault();
        if (!selectedDriverId) {
            error("Veuillez sélectionner un chauffeur.");
            return;
        }

        setDeliveryLoading(true);
        try {
            const payload = {
                orderId: selectedOrder.id,
                deliveryPersonId: parseInt(selectedDriverId)
            };
            await DeliveryService.create(payload);
            success("Livraison créée avec succès !");
            setShowDeliveryModal(false);
            fetchOrders(); // Refresh status
        } catch (err) {
            console.error("Error creating delivery:", err);
            error("Erreur lors de la création de la livraison.");
        } finally {
            setDeliveryLoading(false);
        }
    };

    const handleMarkAsDelivered = async (order) => {
        if (!window.confirm("Voulez-vous vraiment marquer cette commande comme livrée ?")) return;
        try {
            await OrderService.markAsDelivered(order.id);
            success("Statut mis à jour avec succès !");
            // Optimistic update
            setOrders(orders.map(o => o.id === order.id ? { ...o, status: 'DELIVERED' } : o));
        } catch (err) {
            console.error("Error updating status:", err);
            error("Erreur lors de la mise à jour du statut.");
        }
    };

    const handleMarkAsFailed = async (order) => {
        if (!window.confirm("Voulez-vous vraiment marquer cette commande comme échouée ?")) return;
        try {
            await OrderService.markAsFailed(order.id);
            success("Statut mis à jour avec succès !");
            // Optimistic update
            setOrders(orders.map(o => o.id === order.id ? { ...o, status: 'FAILED' } : o));
        } catch (err) {
            console.error("Error updating status:", err);
            error("Erreur lors de la mise à jour du statut.");
        }
    };

    const getStatusColor = (status) => {
        switch (status) {
            case 'CONFIRMED': return 'success';
            case 'PENDING': return 'warning';
            case 'CANCELLED': return 'danger';
            case 'DELIVERED': return 'info';
            case 'FAILED': return 'danger';
            default: return 'secondary';
        }
    };

    const filteredOrders = orders.filter(order => {
        const matchesStatus = filterStatus === 'ALL' || order.status === filterStatus;
        const matchesSearch = order.orderNumber.toLowerCase().includes(searchTerm.toLowerCase()) ||
            order.recipientName.toLowerCase().includes(searchTerm.toLowerCase());
        return matchesStatus && matchesSearch;
    });

    return (
        <div className="space-y-6 animate-in slide-in-from-bottom-4 duration-500">
            <div className="flex justify-between items-center">
                <div>
                    <h1 className="text-3xl font-bold text-gray-900 tracking-tight">Gestion des Commandes</h1>
                    <p className="text-gray-500 mt-1">Gérez et suivez toutes vos expéditions</p>
                </div>
                <button
                    onClick={() => setShowCreateModal(true)}
                    className="btn-gradient px-6 py-2.5 rounded-xl font-semibold flex items-center gap-2"
                >
                    <Plus size={20} />
                    Nouvelle Commande
                </button>
            </div>

            <Card>
                <div className="flex flex-col md:flex-row gap-4 mb-6">
                    <div className="relative flex-1">
                        <Search className="absolute left-3 top-1/2 transform -translate-y-1/2 text-gray-400" size={20} />
                        <input
                            type="text"
                            placeholder="Rechercher par N° ou destinataire..."
                            className="pl-10 pr-4 py-3 w-full border border-gray-200 rounded-xl focus:outline-none focus:ring-4 focus:ring-indigo-500/10 focus:border-indigo-500 transition-all font-medium"
                            value={searchTerm}
                            onChange={(e) => setSearchTerm(e.target.value)}
                        />
                    </div>
                    <div className="flex items-center gap-2">
                        <div className="relative">
                            <Filter size={20} className="absolute left-3 top-1/2 -translate-y-1/2 text-gray-400" />
                            <select
                                className="pl-10 pr-8 py-3 border border-gray-200 rounded-xl focus:outline-none focus:ring-4 focus:ring-indigo-500/10 focus:border-indigo-500 bg-white font-medium appearance-none min-w-[180px]"
                                value={filterStatus}
                                onChange={(e) => setFilterStatus(e.target.value)}
                            >
                                <option value="ALL">Tous les statuts</option>
                                <option value="PENDING">En attente</option>
                                <option value="CONFIRMED">Confirmé</option>
                                <option value="DELIVERED">Livré</option>
                                <option value="CANCELLED">Annulé</option>
                            </select>
                        </div>
                    </div>
                </div>

                <div className="overflow-x-auto">
                    <table className="w-full">
                        <thead>
                            <tr className="text-left border-b border-gray-100/80">
                                <th className="pb-4 font-semibold text-gray-500 pl-4 text-sm uppercase tracking-wider">Commande</th>
                                <th className="pb-4 font-semibold text-gray-500 text-sm uppercase tracking-wider">Expéditeur</th>
                                <th className="pb-4 font-semibold text-gray-500 text-sm uppercase tracking-wider">Destinataire</th>
                                <th className="pb-4 font-semibold text-gray-500 text-sm uppercase tracking-wider">Date</th>
                                <th className="pb-4 font-semibold text-gray-500 text-sm uppercase tracking-wider">Statut</th>
                                <th className="pb-4 font-semibold text-gray-500 text-sm uppercase tracking-wider text-right pr-4">Actions</th>
                            </tr>
                        </thead>
                        <tbody className="divide-y divide-gray-50">
                            {loading ? (
                                <TableSkeleton cols={6} rows={5} />
                            ) : filteredOrders.map((order) => (
                                <tr key={order.id} className="group hover:bg-gray-50/50 transition-colors">
                                    <td className="py-4 pl-4">
                                        <div className="flex items-center gap-3">
                                            <div className="p-2.5 bg-indigo-50 text-indigo-600 rounded-xl group-hover:scale-110 group-hover:bg-indigo-600 group-hover:text-white transition-all duration-300">
                                                <Package size={20} />
                                            </div>
                                            <span className="font-bold text-gray-900">#{order.orderNumber}</span>
                                        </div>
                                    </td>
                                    <td className="py-4">
                                        <div className="text-sm">
                                            <p className="font-semibold text-gray-900">{order.senderName}</p>
                                            <p className="text-gray-500 text-xs flex items-center gap-1 mt-0.5">
                                                <MapPin size={12} /> {order.senderAddress}
                                            </p>
                                        </div>
                                    </td>
                                    <td className="py-4">
                                        <div className="text-sm">
                                            <p className="font-semibold text-gray-900">{order.recipientName}</p>
                                            <p className="text-gray-500 text-xs flex items-center gap-1 mt-0.5">
                                                <MapPin size={12} /> {order.recipientAddress}
                                            </p>
                                        </div>
                                    </td>
                                    <td className="py-4 text-sm font-medium text-gray-500">
                                        <div className="flex items-center gap-2">
                                            <Calendar size={14} className="text-gray-400" />
                                            {new Date(order.createdAt).toLocaleDateString()}
                                        </div>
                                    </td>
                                    <td className="py-4">
                                        <Badge variant={getStatusColor(order.status)}>{order.status}</Badge>
                                    </td>
                                    <td className="py-4 text-right pr-4">
                                        <div className="flex items-center justify-end gap-2 opacity-0 group-hover:opacity-100 transition-opacity">
                                            <button
                                                onClick={() => handleOpenDeliveryModal(order)}
                                                className="text-gray-400 hover:text-indigo-600 p-2 hover:bg-indigo-50 rounded-lg transition-all"
                                                title="Créer une livraison"
                                            >
                                                <Truck size={18} />
                                            </button>
                                            {(order.status === 'PENDING' || order.status === 'CONFIRMED') && (
                                                <button
                                                    onClick={() => handleMarkAsDelivered(order)}
                                                    className="text-gray-400 hover:text-green-600 p-2 hover:bg-green-50 rounded-lg transition-all"
                                                    title="Marquer comme livrée"
                                                >
                                                    <CheckCircle size={18} />
                                                </button>
                                            )}
                                            {(order.status === 'PENDING' || order.status === 'CONFIRMED') && (
                                                <button
                                                    onClick={() => handleMarkAsFailed(order)}
                                                    className="text-gray-400 hover:text-red-600 p-2 hover:bg-red-50 rounded-lg transition-all"
                                                    title="Marquer comme échouée"
                                                >
                                                    <AlertCircle size={18} />
                                                </button>
                                            )}
                                            <button className="text-gray-400 hover:text-red-600 p-2 hover:bg-red-50 rounded-lg transition-all" title="Supprimer">
                                                <Trash2 size={18} />
                                            </button>
                                        </div>
                                    </td>
                                </tr>
                            ))}
                        </tbody>
                    </table>
                    {filteredOrders.length === 0 && !loading && (
                        <div className="text-center py-16">
                            <div className="bg-gray-50 rounded-full w-20 h-20 flex items-center justify-center mx-auto mb-4 border border-gray-100">
                                <Package size={32} className="text-gray-400" />
                            </div>
                            <h3 className="text-lg font-bold text-gray-900">Aucune commande trouvée</h3>
                            <p className="text-gray-500 mt-1 max-w-sm mx-auto">Il semble qu'aucune commande ne corresponde à vos critères.</p>
                        </div>
                    )}
                </div>
            </Card>

            {/* Modal de création */}
            {showCreateModal && (
                <div className="fixed inset-0 bg-slate-900/40 backdrop-blur-sm flex items-center justify-center z-50 p-4 animate-in fade-in duration-200">
                    <div className="bg-white rounded-2xl w-full max-w-lg shadow-2xl scale-100 animate-in zoom-in-95 duration-200 border border-white/20">
                        <div className="p-6 border-b border-gray-100 flex justify-between items-center bg-gray-50/50 rounded-t-2xl">
                            <h2 className="text-xl font-bold text-gray-900">Nouvelle Commande</h2>
                            <button
                                onClick={() => setShowCreateModal(false)}
                                className="w-8 h-8 flex items-center justify-center rounded-full hover:bg-gray-200 text-gray-500 transition-colors"
                            >
                                ✕
                            </button>
                        </div>
                        <form onSubmit={handleCreateOrder} className="p-6 space-y-5">
                            <div className="grid grid-cols-2 gap-5">
                                <div className="space-y-1.5">
                                    <label className="text-sm font-semibold text-gray-700">N° Commande</label>
                                    <input required type="text" className="w-full border border-gray-200 rounded-xl px-4 py-2.5 outline-none focus:ring-4 focus:ring-indigo-500/10 focus:border-indigo-500 transition-all text-sm font-medium"
                                        value={newOrder.orderNumber} onChange={e => setNewOrder({ ...newOrder, orderNumber: e.target.value })} placeholder="CMD-XXXX" />
                                </div>
                                <div className="space-y-1.5">
                                    <label className="text-sm font-semibold text-gray-700">Poids (kg)</label>
                                    <input required type="number" className="w-full border border-gray-200 rounded-xl px-4 py-2.5 outline-none focus:ring-4 focus:ring-indigo-500/10 focus:border-indigo-500 transition-all text-sm font-medium"
                                        value={newOrder.weight} onChange={e => setNewOrder({ ...newOrder, weight: e.target.value })} placeholder="0.0" />
                                </div>
                            </div>

                            <div className="space-y-3 pt-2">
                                <p className="text-xs font-bold text-indigo-500 uppercase tracking-wider flex items-center gap-2">
                                    <span className="w-full h-px bg-indigo-100"></span> Expéditeur <span className="w-full h-px bg-indigo-100"></span>
                                </p>
                                <input required type="text" placeholder="Nom complet" className="w-full border border-gray-200 rounded-xl px-4 py-2.5 outline-none focus:ring-4 focus:ring-indigo-500/10 focus:border-indigo-500 transition-all text-sm"
                                    value={newOrder.senderName} onChange={e => setNewOrder({ ...newOrder, senderName: e.target.value })} />
                                <div className="grid grid-cols-2 gap-3">
                                    <input required type="email" placeholder="Email" className="w-full border border-gray-200 rounded-xl px-4 py-2.5 outline-none focus:ring-4 focus:ring-indigo-500/10 focus:border-indigo-500 transition-all text-sm"
                                        value={newOrder.senderEmail} onChange={e => setNewOrder({ ...newOrder, senderEmail: e.target.value })} />
                                    <input required type="tel" placeholder="Téléphone" className="w-full border border-gray-200 rounded-xl px-4 py-2.5 outline-none focus:ring-4 focus:ring-indigo-500/10 focus:border-indigo-500 transition-all text-sm"
                                        value={newOrder.senderPhone} onChange={e => setNewOrder({ ...newOrder, senderPhone: e.target.value })} />
                                </div>
                                <input required type="text" placeholder="Adresse complète" className="w-full border border-gray-200 rounded-xl px-4 py-2.5 outline-none focus:ring-4 focus:ring-indigo-500/10 focus:border-indigo-500 transition-all text-sm"
                                    value={newOrder.senderAddress} onChange={e => setNewOrder({ ...newOrder, senderAddress: e.target.value })} />
                            </div>

                            <div className="space-y-3 pt-2">
                                <p className="text-xs font-bold text-indigo-500 uppercase tracking-wider flex items-center gap-2">
                                    <span className="w-full h-px bg-indigo-100"></span> Destinataire <span className="w-full h-px bg-indigo-100"></span>
                                </p>
                                <input required type="text" placeholder="Nom complet" className="w-full border border-gray-200 rounded-xl px-4 py-2.5 outline-none focus:ring-4 focus:ring-indigo-500/10 focus:border-indigo-500 transition-all text-sm"
                                    value={newOrder.recipientName} onChange={e => setNewOrder({ ...newOrder, recipientName: e.target.value })} />
                                <div className="grid grid-cols-2 gap-3">
                                    <input required type="email" placeholder="Email" className="w-full border border-gray-200 rounded-xl px-4 py-2.5 outline-none focus:ring-4 focus:ring-indigo-500/10 focus:border-indigo-500 transition-all text-sm"
                                        value={newOrder.recipientEmail} onChange={e => setNewOrder({ ...newOrder, recipientEmail: e.target.value })} />
                                    <input required type="tel" placeholder="Téléphone" className="w-full border border-gray-200 rounded-xl px-4 py-2.5 outline-none focus:ring-4 focus:ring-indigo-500/10 focus:border-indigo-500 transition-all text-sm"
                                        value={newOrder.recipientPhone} onChange={e => setNewOrder({ ...newOrder, recipientPhone: e.target.value })} />
                                </div>
                                <input required type="text" placeholder="Adresse complète" className="w-full border border-gray-200 rounded-xl px-4 py-2.5 outline-none focus:ring-4 focus:ring-indigo-500/10 focus:border-indigo-500 transition-all text-sm"
                                    value={newOrder.recipientAddress} onChange={e => setNewOrder({ ...newOrder, recipientAddress: e.target.value })} />
                            </div>

                            <div className="flex justify-end gap-3 pt-6 mt-4 border-t border-gray-100">
                                <button type="button" onClick={() => setShowCreateModal(false)} className="px-5 py-2.5 text-gray-600 hover:bg-gray-100 rounded-xl transition-colors font-semibold text-sm">Annuler</button>
                                <button type="submit" className="btn-gradient px-8 py-2.5 rounded-xl font-semibold text-sm shadow-lg shadow-indigo-500/20">Créer la commande</button>
                            </div>
                        </form>
                    </div>
                </div>
            )}

            {/* Delivery Assignment Modal */}
            {showDeliveryModal && (
                <div className="fixed inset-0 bg-slate-900/40 backdrop-blur-sm flex items-center justify-center z-50 p-4 animate-in fade-in duration-200">
                    <div className="bg-white rounded-2xl w-full max-w-md shadow-2xl scale-100 animate-in zoom-in-95 duration-200 border border-white/20">
                        <div className="p-6 border-b border-gray-100 flex justify-between items-center bg-gray-50/50 rounded-t-2xl">
                            <h2 className="text-xl font-bold text-gray-900">Assigner une Livraison</h2>
                            <button
                                onClick={() => setShowDeliveryModal(false)}
                                className="w-8 h-8 flex items-center justify-center rounded-full hover:bg-gray-200 text-gray-500 transition-colors"
                            >
                                ✕
                            </button>
                        </div>
                        <form onSubmit={handleCreateDelivery} className="p-6 space-y-6">
                            <div className="bg-indigo-50 p-4 rounded-xl border border-indigo-100">
                                <p className="text-sm text-indigo-800 font-medium mb-1">Commande #{selectedOrder?.orderNumber}</p>
                                <p className="text-xs text-indigo-600 truncate">{selectedOrder?.recipientAddress}</p>
                            </div>

                            <div className="space-y-2">
                                <label className="text-sm font-semibold text-gray-700">Sélectionner un Chauffeur</label>
                                <select
                                    required
                                    className="w-full border border-gray-200 rounded-xl px-4 py-3 outline-none focus:ring-4 focus:ring-indigo-500/10 focus:border-indigo-500 transition-all text-sm font-medium bg-white"
                                    value={selectedDriverId}
                                    onChange={(e) => setSelectedDriverId(e.target.value)}
                                >
                                    <option value="">-- Choisir un chauffeur disponible --</option>
                                    {availableDrivers.map(driver => (
                                        <option key={driver.id} value={driver.id}>
                                            {driver.firstName} {driver.lastName} ({driver.status})
                                        </option>
                                    ))}
                                </select>
                                {availableDrivers.length === 0 && (
                                    <p className="text-xs text-amber-600 font-medium mt-1">Aucun chauffeur disponible actuellement.</p>
                                )}
                            </div>

                            <div className="flex justify-end gap-3 pt-2">
                                <button type="button" onClick={() => setShowDeliveryModal(false)} className="px-5 py-2.5 text-gray-600 hover:bg-gray-100 rounded-xl transition-colors font-semibold text-sm">Annuler</button>
                                <button
                                    type="submit"
                                    disabled={deliveryLoading || !selectedDriverId}
                                    className="btn-gradient px-8 py-2.5 rounded-xl font-semibold text-sm shadow-lg shadow-indigo-500/20 disabled:opacity-50 disabled:cursor-not-allowed"
                                >
                                    {deliveryLoading ? 'Création...' : 'Confirmer la Livraison'}
                                </button>
                            </div>
                        </form>
                    </div>
                </div>
            )}
        </div>
    );
};

export default Orders;
