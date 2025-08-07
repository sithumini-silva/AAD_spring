$(document).ready(function () {

    // Toggle password visibility
    $('#togglePassword').on('click', function () {
        const passwordInput = $('#password');
        const icon = $('#passwordIcon');
        const type = passwordInput.attr('type') === 'password' ? 'text' : 'password';
        passwordInput.attr('type', type);
        icon.toggleClass('bi-eye-fill bi-eye-slash-fill');
    });

    // Handle login form submit
    $('#loginForm').on('submit', function (e) {
        e.preventDefault();

        const username = $('#username').val().trim();
        const password = $('#password').val().trim();

        if (!username || !password) {
            Swal.fire('Error', 'Please enter both username and password.', 'error');
            return;
        }

        $('#loginText').text('Signing in...');
        $('#loginSpinner').removeClass('d-none');
        $('#loginBtn').prop('disabled', true);

        $.ajax({
            url: 'http://localhost:8080/auth/login',
            type: 'POST',
            contentType: 'application/json',
            data: JSON.stringify({ username, password }),
            success: function (response) {
                const token = response.data.accessToken;

                // Save token in cookies
                document.cookie = `token=${token}; path=/; max-age=86400; secure`;

                // Decode JWT payload
                const payloadBase64 = token.split('.')[1];
                const decodedPayload = JSON.parse(atob(payloadBase64));
                const role = decodedPayload.role;

                console.log("Logged in as:", role);

                // Redirect based on role
                if (role === 'ADMIN') {
                    window.location.href = 'dashboard.html';
                } else if (role === 'USER') {
                    window.location.href = 'dashboard.html';
                } else {
                    Swal.fire('Error', 'Invalid role in token.', 'error');
                }
            },

            error: function (xhr) {
                let message = 'Login failed. Please try again.';
                if (xhr.responseJSON && xhr.responseJSON.message) {
                    message = xhr.responseJSON.message;
                }
                Swal.fire('Login Error', message, 'error');
            },

            complete: function () {
                $('#loginText').text('Sign In');
                $('#loginSpinner').addClass('d-none');
                $('#loginBtn').prop('disabled', false);
            }
        });
    });

});
