import React, { useState } from 'react';
import { TrackingService, OrderService } from '../services/api';
import { Card, Badge, Skeleton } from '../components/common/Components';
import { useToast } from '../context/ToastContext';
import { Search, MapPin, Clock, Calendar, CheckCircle, Package, ArrowRight, Truck } from 'lucide-react';

const Tracking = () => {
    const [packageId, setPackageId] = useState('');
    const [history, setHistory] = useState(null);
    const [loading, setLoading] = useState(false);
    const [hasSearched, setHasSearched] = useState(false);

    const { error } = useToast();

    const handleSearch = async (e) => {
        e.preventDefault();
        if (!packageId.trim()) return;

        setLoading(true);
        setHasSearched(true);
        setHistory(null);

        try {
            // 1. Resolve Order Number to Order ID
            const order = await OrderService.getByNumber(packageId.trim());

            // 2. Fetch Status History using Order ID
            const data = await TrackingService.getStatusHistory(order.id);
            setHistory(data);

            if (!data || data.length === 0) {
                // Optional: You could show a default "Order Created" state here if the order exists
                error("Aucun historique disponible pour le moment.");
            }
        } catch (err) {
            console.error("Tracking Error:", err);
            // Distinguish between Order Not Found and other errors
            if (err.response && err.response.status === 404) {
                error(`Aucune commande trouvée avec le numéro "${packageId}".`);
            } else {
                error("Impossible de récupérer les informations de suivi.");
            }
        } finally {
            setLoading(false);
        }
    };

    const getStatusIcon = (status) => {
        switch (status) {
            case 'DELIVERED': return <CheckCircle className="text-white fill-green-500" size={32} />;
            case 'IN_TRANSIT': return <Truck className="text-white fill-indigo-500 p-1" size={32} />;
            default: return <Clock className="text-white fill-gray-400 p-1" size={32} />;
        }
    };

    return (
        <div className="max-w-3xl mx-auto space-y-12 animate-in slide-in-from-bottom-4 duration-500 py-8">
            <div className="text-center space-y-6">
                <div className="inline-flex p-3 bg-indigo-50 rounded-2xl mb-2 text-indigo-600">
                    <Package size={32} />
                </div>
                <h1 className="text-4xl font-extrabold text-gray-900 tracking-tight">Suivi de Colis</h1>
                <p className="text-lg text-gray-500 max-w-xl mx-auto">
                    Entrez votre numéro de suivi pour voir l'état d'avancement de votre livraison.
                </p>
            </div>

            <Card className="shadow-2xl shadow-indigo-500/10 border-indigo-100 !p-1 transform hover:-translate-y-1 transition-all duration-300">
                <form onSubmit={handleSearch} className="flex gap-2 p-2">
                    <div className="relative flex-1">
                        <Search className="absolute left-6 top-1/2 transform -translate-y-1/2 text-gray-400" size={24} />
                        <input
                            type="text"
                            placeholder="Ex: CMD-12345"
                            className="w-full pl-16 pr-4 py-4 text-lg border-none rounded-2xl outline-none focus:ring-0 transition-all font-medium placeholder:text-gray-300"
                            value={packageId}
                            onChange={(e) => setPackageId(e.target.value)}
                        />
                    </div>
                    <button
                        type="submit"
                        disabled={loading || !packageId.trim()}
                        className="px-10 py-4 bg-gray-900 text-white rounded-2xl hover:bg-black transition-all font-bold text-lg shadow-xl shadow-gray-900/20 disabled:opacity-50 disabled:cursor-not-allowed flex items-center gap-3"
                    >
                        {loading ? <Clock className="animate-spin" /> : <span>Suivre</span>}
                        {!loading && <ArrowRight size={20} />}
                    </button>
                </form>
            </Card>

            {loading && (
                <div className="space-y-8 pl-8 border-l-2 border-gray-100 relative">
                    <div className="absolute -left-[9px] top-0 w-4 h-4 rounded-full bg-gray-200 animate-pulse"></div>
                    <Card className="ml-6 space-y-3">
                        <div className="flex justify-between">
                            <Skeleton width="w-40" height="h-6" />
                            <Skeleton width="w-20" height="h-6" className="rounded-full" />
                        </div>
                        <Skeleton width="w-3/4" height="h-4" />
                        <Skeleton width="w-1/2" height="h-4" />
                    </Card>
                    <div className="absolute -left-[9px] top-40 w-4 h-4 rounded-full bg-gray-200 animate-pulse"></div>
                    <Card className="ml-6 space-y-3">
                        <div className="flex justify-between">
                            <Skeleton width="w-40" height="h-6" />
                            <Skeleton width="w-20" height="h-6" className="rounded-full" />
                        </div>
                        <Skeleton width="w-3/4" height="h-4" />
                        <Skeleton width="w-1/2" height="h-4" />
                    </Card>
                </div>
            )}

            {!loading && history && history.length > 0 && (
                <div className="relative pl-8 border-l-2 border-indigo-100 space-y-12 py-4 animate-in fade-in duration-700">
                    {history.map((event, index) => (
                        <div key={index} className="relative group">
                            <div className="absolute -left-[50px] top-0 bg-white p-1 rounded-full border-4 border-white shadow-sm group-hover:scale-110 transition-transform duration-300 z-10">
                                {getStatusIcon(event.status)}
                            </div>
                            <Card className={`ml-4 transform transition-all duration-300 hover:shadow-xl hover:-translate-y-1 border-l-4 ${index === 0 ? 'border-l-indigo-500 shadow-indigo-500/5' : 'border-l-gray-200'}`}>
                                <div className="flex flex-col sm:flex-row justify-between items-start sm:items-center mb-3 gap-2">
                                    <h3 className={`font-bold text-lg ${index === 0 ? 'text-gray-900' : 'text-gray-600'}`}>{event.location}</h3>
                                    <Badge variant={index === 0 ? 'info' : 'secondary'}>{event.status}</Badge>
                                </div>
                                <p className="text-gray-500 font-medium mb-4">{event.description || "Mise à jour du statut"}</p>
                                <div className="flex items-center gap-6 text-sm text-gray-400 border-t border-gray-50 pt-3">
                                    <div className="flex items-center gap-2">
                                        <Calendar size={16} />
                                        {new Date(event.timestamp).toLocaleDateString(undefined, { weekday: 'long', year: 'numeric', month: 'long', day: 'numeric' })}
                                    </div>
                                    <div className="flex items-center gap-2">
                                        <Clock size={16} />
                                        {new Date(event.timestamp).toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })}
                                    </div>
                                </div>
                            </Card>
                        </div>
                    ))}
                </div>
            )}

            {!loading && hasSearched && (!history || history.length === 0) && (
                <div className="text-center py-12 animate-in fade-in zoom-in-95">
                    <div className="bg-orange-50 w-20 h-20 rounded-full flex items-center justify-center mx-auto mb-4 text-orange-500">
                        <Search size={32} />
                    </div>
                    <h3 className="text-xl font-bold text-gray-900">Aucun résultat</h3>
                    <p className="text-gray-500 mt-2">Nous n'avons trouvé aucun colis correspondant au numéro "{packageId}".</p>
                </div>
            )}
        </div>
    );
};

export default Tracking;
