import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

// https://vite.dev/config/
export default defineConfig({
  plugins: [react()],
  server: {
    proxy: {
      '/api/orders': {
        target: 'http://localhost:8082',
        changeOrigin: true,
        secure: false,
      },
      '/api/deliveries': {
        target: 'http://localhost:8083',
        changeOrigin: true,
        secure: false,
      },
      '/api/drivers': {
        target: 'http://localhost:8083',
        changeOrigin: true,
        secure: false,
      },
      '/api/vehicles': {
        target: 'http://localhost:8083',
        changeOrigin: true,
        secure: false,
      },
      '/api/routes': {
        target: 'http://localhost:8083',
        changeOrigin: true,
        secure: false,
      },
      '/api/tracking': {
        target: 'http://localhost:8084',
        changeOrigin: true,
        secure: false,
      },
    }
  }
})
