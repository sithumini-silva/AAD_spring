$(document).ready(function () {
    $('#signupForm').on('submit', function (e) {
        e.preventDefault();

        const username = $('#username').val().trim();
        const password = $('#password').val().trim();
        const role = $('#role').val();

        if (!username || !password || !role) {
            Swal.fire("Error", "All fields are required!", "error");
            return;
        }

        const user = {
            username: username,
            password: password,
            role: role
        };

        $('#signupText').addClass('d-none');
        $('#signupSpinner').removeClass('d-none');

        $.ajax({
            url: "http://localhost:8080/auth/register",
            method: "POST",
            contentType: "application/json",
            data: JSON.stringify(user),
            success: function (response) {
                // Assuming response = { token: "..." }
                const token = response.token;

                if (token) {
                    // Store token in cookie (expires in 1 day)
                    document.cookie = `token=${token}; path=/; max-age=86400; secure`;
                }

                Swal.fire("Success", "Account created successfully!", "success").then(() => {
                    window.location.href = "signIn.html"; // Redirect after success
                });

                $('#signupForm')[0].reset();
            },
            error: function (xhr) {
                let message = xhr.responseText || "Something went wrong!";
                Swal.fire("Registration Failed", message, "error");
            },
            complete: function () {
                $('#signupText').removeClass('d-none');
                $('#signupSpinner').addClass('d-none');
            }
        });
    });

    $('#togglePassword').on('click', function () {
        const input = $('#password');
        const icon = $('#passwordIcon');
        const type = input.attr('type') === 'password' ? 'text' : 'password';
        input.attr('type', type);
        icon.toggleClass('bi-eye-fill bi-eye-slash-fill');
    });
});
