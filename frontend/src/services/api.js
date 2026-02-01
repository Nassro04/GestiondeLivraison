import axios from 'axios';

const api = axios.create({
    baseURL: '/api',
    headers: {
        'Content-Type': 'application/json',
    },
});

export const DeliveryService = {
    getAll: () => api.get('/deliveries').then(res => res.data),
    getById: (id) => api.get(`/deliveries/${id}`).then(res => res.data),
    create: (delivery) => api.post('/deliveries', delivery).then(res => res.data),
    update: (id, delivery) => api.put(`/deliveries/${id}`, delivery).then(res => res.data),
    updateStatus: (id, status) => api.put(`/deliveries/${id}/status`, null, { params: { status } }).then(res => res.data),
    getStats: () => api.get('/deliveries/stats').then(res => res.data),
    getByStatus: (status) => api.get(`/deliveries/status/${status}`).then(res => res.data),
};

export const OrderService = {
    getAll: () => api.get('/orders').then(res => res.data),
    getById: (id) => api.get(`/orders/${id}`).then(res => res.data),
    getByNumber: (number) => api.get(`/orders/number/${number}`).then(res => res.data),
    create: (order) => api.post('/orders', order).then(res => res.data),
    update: (id, order) => api.put(`/orders/${id}`, order).then(res => res.data),
    delete: (id) => api.delete(`/orders/${id}`).then(res => res.data),
    getByStatus: (status) => api.get(`/orders/status/${status}`).then(res => res.data),
    confirm: (id) => api.put(`/orders/${id}/confirm`).then(res => res.data),
    cancel: (id) => api.put(`/orders/${id}/cancel`).then(res => res.data),
    markAsDelivered: (id) => api.put(`/orders/${id}/delivered`).then(res => res.data),
    markAsFailed: (id) => api.put(`/orders/${id}/failed`).then(res => res.data),
    getStats: () => api.get('/orders/stats').then(res => res.data),
};

export const TrackingService = {
    getStatusHistory: (packageId) => api.get(`/tracking/status/package/${packageId}`).then(res => res.data),
    createStatus: (statusData) => api.post('/tracking/status', statusData).then(res => res.data),
    getLatestStatus: (id) => api.get(`/tracking/status/${id}`).then(res => res.data),
};

export const DriverService = {
    getAll: () => api.get('/drivers').then(res => res.data),
    getAvailable: () => api.get('/drivers/available').then(res => res.data),
    create: (driver) => api.post('/drivers', driver).then(res => res.data),
    update: (id, driver) => api.put(`/drivers/${id}`, driver).then(res => res.data),
    updateStatus: (id, status) => api.put(`/drivers/${id}/status`, null, { params: { status } }).then(res => res.data),
    delete: (id) => api.delete(`/drivers/${id}`).then(res => res.data),
};

export default api;
