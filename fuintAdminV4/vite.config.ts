import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import path from 'node:path'

export default defineConfig({
  base: '/admin-v4/',
  plugins: [vue()],
  resolve: {
    alias: {
      '@': path.resolve(__dirname, 'src')
    }
  },
  server: {
    port: 8088,
    proxy: {
      '/backendApi': {
        target: 'http://localhost:18800',
        changeOrigin: true
      },
      '/tz': {
        target: 'http://localhost:18800',
        changeOrigin: true
      },
      '/clientApi': {
        target: 'http://localhost:18800',
        changeOrigin: true
      }
    }
  }
})
