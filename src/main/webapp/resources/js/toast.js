// Toast Notifications System
const Toast = {
    container: null,
    
    init() {
        if (!this.container) {
            this.container = document.createElement('div');
            this.container.className = 'toast-container';
            document.body.appendChild(this.container);
        }
    },
    
    show(message, type = 'info', duration = 3000) {
        this.init();
        
        const toast = document.createElement('div');
        toast.className = `toast toast-${type}`;
        
        const icon = this.getIcon(type);
        toast.innerHTML = `${icon} <span>${message}</span>`;
        
        toast.addEventListener('click', () => this.removeToast(toast));
        
        this.container.appendChild(toast);
        
        setTimeout(() => {
            this.removeToast(toast);
        }, duration);
    },
    
    removeToast(toast) {
        toast.style.animation = 'fadeOut 0.3s ease';
        setTimeout(() => {
            if (toast.parentNode) toast.remove();
        }, 300);
    },
    
    getIcon(type) {
        switch(type) {
            case 'success': return '✅';
            case 'error': return '❌';
            case 'warning': return '⚠️';
            default: return 'ℹ️';
        }
    }
};

// Mostrar toasts desde parámetros URL
document.addEventListener('DOMContentLoaded', function() {
    const urlParams = new URLSearchParams(window.location.search);
    
    if (urlParams.has('toast')) {
        Toast.show(decodeURIComponent(urlParams.get('toast')), urlParams.get('type') || 'info');
        // Limpiar URL sin recargar
        const newUrl = window.location.pathname;
        window.history.replaceState({}, document.title, newUrl);
    }
});
