<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Đăng nhập</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">
<div class="container mt-5">
    <h2 class="text-center">Đăng nhập</h2>
    <form action="../login-servlet" method="post" class="w-50 mx-auto">
        <div class="mb-3">
            <label>Tên đăng nhập:</label>
            <input type="text" name="username" class="form-control" required>
        </div>
        <div class="mb-3">
            <label>Mật khẩu:</label>
            <input type="password" name="password" class="form-control" required>
        </div>
        <button type="submit" class="btn btn-primary w-100">Đăng nhập</button>
        <p class="text-danger mt-3">${error}</p>

        <!-- Liên kết đăng ký -->
        <div class="text-center mt-3">
            <a href="register.jsp">Chưa có tài khoản? Đăng ký ngay</a>
        </div>
    </form>
</div>
</body>
</html>
