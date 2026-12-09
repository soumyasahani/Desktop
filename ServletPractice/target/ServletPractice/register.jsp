<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Registration</title>
    <link rel="stylesheet" href="css/style.css">

    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>

    <script>
        $(document).ready(function () {
            $("#registrationForm").on("submit", function (event) {
                let name = $("#name").val().trim();
                let email = $("#email").val().trim();
                let password = $("#password").val();
                let mobile = $("#mobile").val().trim();

                let message = "";

                if (!name || !email || !password || !mobile) {
                    message = "Please fill in all fields.";
                } else if (name.length < 2) {
                    message = "Name must contain at least 2 characters.";
                } else if (!/^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$/.test(email)) {
                    message = "Please enter a valid email address.";
                } else if (password.length < 6) {
                    message = "Password must contain at least 6 characters.";
                } else if (!/^[0-9]{10}$/.test(mobile)) {
                    message = "Mobile number must contain exactly 10 digits.";
                }

                if (message !== "") {
                    event.preventDefault();
                    $("#validationMessage").text(message);
                }
            });
        });
    </script>
</head>
<body>

    <div class="container">
        <h2>Student Registration</h2>

        <% if (request.getAttribute("message") != null) { %>
            <p class="error">
                <%= request.getAttribute("message") %>
            </p>
        <% } %>

        <p id="validationMessage" class="error"></p>

        <form id="registrationForm" action="student" method="post">
            <input type="hidden" name="action" value="register">

            <label for="name">Name:</label>
            <input type="text" id="name" name="name" required>

            <label for="email">Email:</label>
            <input type="text" id="email" name="email" required>

            <label for="password">Password:</label>
            <input type="password" id="password" name="password" required>

            <label for="mobile">Mobile:</label>
            <input type="text" id="mobile" name="mobile" required>

            <button type="submit">Register</button>
        </form>

        <p><a href="login.jsp">Already registered? Login</a></p>
        <p><a href="index.html">Back to Home</a></p>
    </div>

</body>
</html>