import React from 'react';
import { Outlet, Link, useLocation } from 'react-router-dom';
import { LayoutDashboard, Package, Truck, User, LogOut, Menu, MapPin } from 'lucide-react';

const SidebarItem = ({ icon: Icon, label, to, active }) => (
    <Link
        to={to}
        className={`nav-link group relative overflow-hidden ${active ? 'active' : ''}`}
    >
        {active && (
            <div className="absolute inset-0 bg-indigo-50/50 opacity-100 transition-opacity duration-300 pointer-events-none" />
        )}
        <div className={`relative z-10 flex items-center gap-3 transition-colors duration-300 ${active ? 'text-indigo-600' : 'text-slate-500 group-hover:text-indigo-600'}`}>
            <Icon size={20} className={`transition-transform duration-300 ${active ? 'scale-110' : 'group-hover:scale-110'}`} />
            <span className="font-medium tracking-wide">{label}</span>
        </div>
        {active && (
            <div className="absolute right-0 top-1/2 -translate-y-1/2 w-1 h-8 bg-indigo-600 rounded-l-full shadow-[0_0_10px_rgba(79,70,229,0.5)]"></div>
        )}
    </Link>
);

const MainLayout = () => {
    const location = useLocation();

    return (
        <div className="app-container">
            {/* Sidebar */}
            <aside className="app-sidebar">
                <div className="sidebar-header">
                    <div className="brand-logo">
                        <div className="w-8 h-8 rounded-lg flex items-center justify-center text-white" style={{ background: 'var(--primary-color)' }}>
                            <Package size={20} />
                        </div>
                        <span style={{ color: 'var(--text-main)' }}>DeliveryApp</span>
                    </div>
                </div>

                <nav className="sidebar-nav">
                    <SidebarItem
                        icon={LayoutDashboard}
                        label="Tableau de bord"
                        to="/"
                        active={location.pathname === '/' || location.pathname === '/dashboard'}
                    />
                    <SidebarItem
                        icon={Package}
                        label="Mes Commandes"
                        to="/orders"
                        active={location.pathname === '/orders'}
                    />
                    <SidebarItem
                        icon={Truck}
                        label="Livraisons"
                        to="/deliveries"
                        active={location.pathname === '/deliveries'}
                    />
                    <SidebarItem
                        icon={MapPin}
                        label="Suivi en direct"
                        to="/tracking"
                        active={location.pathname === '/tracking'}
                    />
                    <SidebarItem
                        icon={User}
                        label="Chauffeurs"
                        to="/drivers"
                        active={location.pathname === '/drivers'}
                    />
                </nav>

                <div className="p-4 border-t border-gray-200 mt-auto" style={{ borderTopColor: 'var(--border-light)' }}>
                    <button className="nav-link w-full text-red-600 hover:bg-red-50 hover:text-red-700" style={{ color: 'var(--danger-text)' }}>
                        <LogOut size={20} />
                        <span>Déconnexion</span>
                    </button>
                </div>
            </aside>

            {/* Main Wrapper */}
            <div className="main-wrapper">
                {/* Header */}
                <header className="app-header">
                    <button className="lg:hidden text-gray-500" style={{ color: 'var(--text-muted)' }}>
                        <Menu size={24} />
                    </button>

                    <div className="header-profile ml-auto">
                        <div className="text-right hidden sm:block">
                            <p className="text-sm font-semibold" style={{ color: 'var(--text-main)' }}>Admin User</p>
                            <p className="text-xs" style={{ color: 'var(--text-muted)' }}>Administrateur</p>
                        </div>
                        <div className="avatar-circle">
                            <User size={20} />
                        </div>
                    </div>
                </header>

                {/* Dynamic Content */}
                <main className="page-content">
                    <div className="container mx-auto max-w-7xl">
                        <Outlet />
                    </div>
                </main>
            </div>
        </div>
    );
};

export default MainLayout;
