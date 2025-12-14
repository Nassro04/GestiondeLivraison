import React from 'react';

// Enhanced Card with hover effects and glassmorphism support
export const Card = ({ children, className = '', glass = false }) => (
    <div className={`p-6 rounded-2xl ${glass ? 'glass' : 'bg-white'} border border-gray-100 shadow-sm transition-all duration-300 ${className}`}>
        {children}
    </div>
);

// Enhanced Badge with soft colors
export const Badge = ({ children, variant = 'secondary' }) => {
    const variants = {
        success: 'bg-emerald-50 text-emerald-700 border-emerald-100',
        warning: 'bg-amber-50 text-amber-700 border-amber-100',
        danger: 'bg-red-50 text-red-700 border-red-100',
        info: 'bg-indigo-50 text-indigo-700 border-indigo-100',
        secondary: 'bg-slate-100 text-slate-600 border-slate-200'
    };
    return (
        <span className={`px-2.5 py-1 rounded-full text-xs font-semibold border ${variants[variant] || variants.secondary}`}>
            {children}
        </span>
    );
};

// Enhanced StatCard with gradient icons and skeleton support
export const StatCard = ({ title, value, icon: Icon, color = 'indigo', loading = false }) => {
    // Color mapping for icons
    const colorClasses = {
        indigo: 'bg-indigo-50 text-indigo-600',
        emerald: 'bg-emerald-50 text-emerald-600',
        amber: 'bg-amber-50 text-amber-600',
        red: 'bg-red-50 text-red-600',
        blue: 'bg-blue-50 text-blue-600'
    };

    if (loading) return <Skeleton height="h-32" />;

    return (
        <Card className="hover:shadow-lg hover:-translate-y-1 transition-all duration-300">
            <div className="flex items-center justify-between">
                <div>
                    <p className="text-sm font-medium text-gray-500 mb-1">{title}</p>
                    <h3 className="text-2xl font-bold text-gray-900 tracking-tight">{value}</h3>
                </div>
                <div className={`p-3 rounded-xl ${colorClasses[color] || colorClasses.indigo} shadow-sm transition-transform duration-300 group-hover:scale-110`}>
                    <Icon size={24} />
                </div>
            </div>
            {/* Optional Trend Indicator Placeholder */}
            {/*<div className="mt-4 flex items-center text-xs text-green-600 font-medium">
                <span>+12%</span>
                <span className="text-gray-400 ml-1">depuis hier</span>
            </div>*/}
        </Card>
    );
};

// Skeleton Loader Component
export const Skeleton = ({ className = '', height = 'h-4', width = 'w-full' }) => (
    <div className={`skeleton ${height} ${width} ${className}`} />
);

// Table Row Skeleton
export const TableSkeleton = ({ rows = 5, cols = 4 }) => (
    <>
        {[...Array(rows)].map((_, i) => (
            <tr key={i} className="animate-pulse">
                {[...Array(cols)].map((_, j) => (
                    <td key={j} className="py-4">
                        <div className="h-4 bg-gray-100 rounded w-3/4"></div>
                    </td>
                ))}
            </tr>
        ))}
    </>
);
