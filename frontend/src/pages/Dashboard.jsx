import React, { useState, useEffect } from 'react';
import { DeliveryService, OrderService } from '../services/api';
import { StatCard, Card, Skeleton } from '../components/common/Components';
import { BarChart, Bar, XAxis, YAxis, CartesianGrid, Tooltip, ResponsiveContainer } from 'recharts';
import { Package, CheckCircle, Clock, AlertCircle } from 'lucide-react';

const Dashboard = () => {
    const [stats, setStats] = useState(null);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        // Simulate slight delay to show off skeleton
        const loadData = async () => {
            try {
                const data = await OrderService.getStats();
                // Fallback mock data if API returns empty/null during dev
                setStats(data || { total: 0, delivered: 0, pending: 0, failed: 0 });
            } catch (error) {
                console.error("Error fetching stats:", error);
            } finally {
                setLoading(false);
            }
        };
        loadData();
    }, []);

    const chartData = stats ? [
        { name: 'Total', value: stats.total },
        { name: 'Livrés', value: stats.delivered },
        { name: 'En cours', value: stats.pending },
        { name: 'Échoués', value: stats.failed },
    ] : [];

    return (
        <div className="space-y-8 animate-in slide-in-from-bottom-4 duration-500">
            <div>
                <h1 className="text-3xl font-bold text-gray-900 tracking-tight">Tableau de bord</h1>
                <p className="text-gray-500 mt-1">Aperçu de l'activité de livraison</p>
            </div>

            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
                <StatCard
                    title="Total Colis"
                    value={stats?.total || 0}
                    icon={Package}
                    color="indigo"
                    loading={loading}
                />
                <StatCard
                    title="Livrés"
                    value={stats?.delivered || 0}
                    icon={CheckCircle}
                    color="emerald"
                    loading={loading}
                />
                <StatCard
                    title="En Cours"
                    value={stats?.pending || 0}
                    icon={Clock}
                    color="amber"
                    loading={loading}
                />
                <StatCard
                    title="Échecs"
                    value={stats?.failed || 0}
                    icon={AlertCircle}
                    color="red"
                    loading={loading}
                />
            </div>

            <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
                <Card className="lg:col-span-2 shadow-lg shadow-indigo-500/5 min-h-[400px]">
                    <h2 className="text-xl font-bold text-gray-900 mb-6">Performance de Livraison</h2>
                    {loading ? (
                        <Skeleton height="h-[300px]" />
                    ) : (
                        <div className="h-[300px] w-full">
                            <ResponsiveContainer width="100%" height="100%">
                                <BarChart data={chartData}>
                                    <CartesianGrid strokeDasharray="3 3" vertical={false} stroke="#E2E8F0" />
                                    <XAxis
                                        dataKey="name"
                                        axisLine={false}
                                        tickLine={false}
                                        tick={{ fill: '#64748B', fontSize: 12 }}
                                        dy={10}
                                    />
                                    <YAxis
                                        axisLine={false}
                                        tickLine={false}
                                        tick={{ fill: '#64748B', fontSize: 12 }}
                                    />
                                    <Tooltip
                                        cursor={{ fill: '#F1F5F9' }}
                                        contentStyle={{ borderRadius: '12px', border: 'none', boxShadow: '0 4px 6px -1px rgb(0 0 0 / 0.1)' }}
                                    />
                                    <Bar
                                        dataKey="value"
                                        fill="#4F46E5"
                                        radius={[6, 6, 0, 0]}
                                        barSize={50}
                                        animationDuration={1500}
                                    />
                                </BarChart>
                            </ResponsiveContainer>
                        </div>
                    )}
                </Card>

                <Card className="shadow-lg shadow-indigo-500/5">
                    <h2 className="text-xl font-bold text-gray-900 mb-6">Activité Récente</h2>
                    <div className="space-y-6">
                        {loading ? (
                            <>
                                <div className="flex gap-4"><Skeleton width="w-10" height="h-10" /><div className="flex-1 space-y-2"><Skeleton height="h-4" /><Skeleton width="w-2/3" height="h-3" /></div></div>
                                <div className="flex gap-4"><Skeleton width="w-10" height="h-10" /><div className="flex-1 space-y-2"><Skeleton height="h-4" /><Skeleton width="w-2/3" height="h-3" /></div></div>
                                <div className="flex gap-4"><Skeleton width="w-10" height="h-10" /><div className="flex-1 space-y-2"><Skeleton height="h-4" /><Skeleton width="w-2/3" height="h-3" /></div></div>
                            </>
                        ) : (
                            [1, 2, 3].map((_, i) => (
                                <div key={i} className="flex items-start gap-4 p-3 hover:bg-gray-50 rounded-xl transition-colors cursor-pointer group">
                                    <div className="p-2 bg-indigo-50 text-indigo-600 rounded-lg group-hover:scale-110 transition-transform">
                                        <Package size={20} />
                                    </div>
                                    <div>
                                        <p className="text-sm font-semibold text-gray-900">Nouvelle commande CMD-{2045 + i}</p>
                                        <p className="text-xs text-gray-500 mt-1">Il y a {i * 15 + 5} minutes</p>
                                    </div>
                                </div>
                            ))
                        )}
                    </div>
                </Card>
            </div>
        </div>
    );
};

export default Dashboard;
