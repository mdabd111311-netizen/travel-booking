// Main Application Logic
const API_BASE = '/api';

// Utility to fetch data
async function fetchData(endpoint, options = {}) {
    try {
        const response = await fetch(`${API_BASE}${endpoint}`, {
            headers: {
                'Content-Type': 'application/json'
            },
            ...options
        });
        if (!response.ok) throw new Error('Network response was not ok');
        return await response.json();
    } catch (error) {
        console.error('Fetch error:', error);
        return null;
    }
}

// Check auth status
function checkAuth() {
    const user = JSON.parse(localStorage.getItem('user'));
    if (!user) {
        window.location.href = '/login.html';
    }
    return user;
}

// Logout
function logout() {
    localStorage.removeItem('user');
    window.location.href = '/index.html';
}

function renderNav() {
    const user = JSON.parse(localStorage.getItem('user'));
    const navLinks = document.querySelector('.nav-links');
    
    if (user) {
        let dashboardLink = '';
        if (user.role === 'ADMIN') dashboardLink = '<a href="/admin-dashboard.html">Admin Dashboard</a>';
        else if (user.role === 'AGENT') dashboardLink = '<a href="/agent-dashboard.html">Agent Dashboard</a>';
        else dashboardLink = '<a href="/traveler-dashboard.html">My Trips</a>';

        navLinks.innerHTML = `
            ${dashboardLink}
            <a href="#" onclick="logout()">Logout (${user.name})</a>
        `;
    } else {
        navLinks.innerHTML = `
            <a href="/login.html">Login</a>
            <a href="/register.html" class="btn-primary">Sign Up</a>
        `;
    }
}
