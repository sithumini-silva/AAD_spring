$(document).ready(function() {
    // Retrieve user data from localStorage (you can change to cookies if needed)
    const userRole = localStorage.getItem('userRole') || 'USER'; // Default to USER
    const username = localStorage.getItem('username') || 'User';

    // Set user info in the UI
    $('#usernameDisplay').text(username);
    $('#roleDisplay').text(userRole === 'ADMIN' ? 'Administrator' : 'Standard User');

    // Display welcome heading
    $('#welcomeHeading').text(`Welcome, ${userRole === 'ADMIN' ? 'Admin' : 'User'}!`);

    // Show/hide admin-only content
    if (userRole === 'ADMIN') {
        $('.admin-only').show();
    } else {
        $('.admin-only').hide();
    }

    // Sidebar toggle
    $('#sidebarToggle').click(function() {
        $('#sidebar').toggleClass('show');
        $('#mainContent').toggleClass('show');
    });

    // Logout
    $('#logoutBtn').click(function(e) {
        e.preventDefault();
        Swal.fire({
            title: 'Logout?',
            text: 'Are you sure you want to logout?',
            icon: 'question',
            showCancelButton: true,
            confirmButtonColor: '#0d6efd',
            cancelButtonColor: '#6c757d',
            confirmButtonText: 'Yes, logout'
        }).then((result) => {
            if (result.isConfirmed) {
                // Clear user session
                localStorage.removeItem('userRole');
                localStorage.removeItem('username');
                window.location.href = 'signIn.html';
            }
        });
    });

    // Responsive sidebar
    $(window).resize(function() {
        if ($(window).width() > 768) {
            $('#sidebar').removeClass('show');
            $('#mainContent').removeClass('show');
        }
    });

    // Initialize charts
    initCharts();
});

// Charts
function initCharts() {
    // Sales Chart
    const salesCtx = document.getElementById('salesChart').getContext('2d');
    const salesChart = new Chart(salesCtx, {
        type: 'line',
        data: {
            labels: ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul'],
            datasets: [{
                label: 'Sales 2023',
                data: [1250, 1900, 1700, 2100, 2400, 2300, 2550],
                backgroundColor: 'rgba(13, 110, 253, 0.1)',
                borderColor: 'rgba(13, 110, 253, 1)',
                borderWidth: 2,
                tension: 0.4,
                fill: true
            }]
        },
        options: {
            responsive: true,
            plugins: {
                legend: {
                    position: 'top',
                }
            },
            scales: {
                y: {
                    beginAtZero: true
                }
            }
        }
    });

    // Products Chart
    const productsCtx = document.getElementById('productsChart').getContext('2d');
    const productsChart = new Chart(productsCtx, {
        type: 'doughnut',
        data: {
            labels: ['Electronics', 'Clothing', 'Groceries', 'Home Goods', 'Other'],
            datasets: [{
                data: [35, 25, 20, 15, 5],
                backgroundColor: [
                    'rgba(13, 110, 253, 0.8)',
                    'rgba(108, 117, 125, 0.8)',
                    'rgba(25, 135, 84, 0.8)',
                    'rgba(255, 193, 7, 0.8)',
                    'rgba(220, 53, 69, 0.8)'
                ],
                borderWidth: 1
            }]
        },
        options: {
            responsive: true,
            plugins: {
                legend: {
                    position: 'right',
                }
            }
        }
    });
}
