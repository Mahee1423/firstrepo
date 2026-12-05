<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
   
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Bootstrap 4 Registration Form</title>

    <!-- Bootstrap 4 CSS -->
    <link rel="stylesheet"
          href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">

    <style>
        body{
            background:#f8f9fa;
        }

        .form-box{
            background:#fff;
            padding:30px;
            border-radius:8px;
            box-shadow:0 0 10px rgba(0,0,0,0.1);
            margin-top:40px;
            margin-bottom:40px;
        }

        footer{
            background:#343a40;
            color:white;
            text-align:center;
            padding:15px;
            margin-top:30px;
        }
    </style>
</head>
<body>

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <a class="navbar-brand" href="#">MyLogo</a>

    <button class="navbar-toggler" type="button" data-toggle="collapse"
            data-target="#navbarNav">
        <span class="navbar-toggler-icon"></span>
    </button>

    <div class="collapse navbar-collapse" id="navbarNav">
        <ul class="navbar-nav ml-auto">
            <li class="nav-item active">
                <a class="nav-link" href="#">Home</a>
            </li>

            <li class="nav-item">
                <a class="nav-link" href="#">About</a>
            </li>

            <li class="nav-item">
                <a class="nav-link" href="#">Services</a>
            </li>

            <li class="nav-item">
                <a class="nav-link" href="#">Contact</a>
            </li>
        </ul>
    </div>
</nav>

<!-- Main Content -->
<div class="container-fluid">
    <div class="row">

        <!-- Left Empty -->
        <div class="col-lg-3"></div>

        <!-- Form -->
        <div class="col-12 col-lg-6">

            <div class="form-box">
                <h2 class="text-center mb-4">Registration Form</h2>

                <form method="post" action="RegisterController">

                    <div class="form-group">
                        <label>Username</label>
                        <input type="text" class="form-control"
                               name="username" required>
                    </div>

                    <div class="form-group">
                        <label>First Name</label>
                        <input type="text" class="form-control"
                               name="firstname" required>
                    </div>

                    <div class="form-group">
                        <label>Last Name</label>
                        <input type="text" class="form-control"
                               name="lastname" required>
                    </div>

                    <div class="form-group">
                        <label>Password</label>
                        <input type="password" class="form-control"
                               name="password" required>
                    </div>

                    <div class="form-group">
                        <label>Confirm Password</label>
                        <input type="password" class="form-control"
                               name="confirmpassword" required>
                    </div>

                    <button type="submit" class="btn btn-primary btn-block">
                        Submit
                    </button>

                </form>
            </div>

        </div>

        <!-- Right Empty -->
        <div class="col-lg-3"></div>

    </div>
</div>

<!-- Footer -->
<footer>
    &copy; 2026 All Rights Reserved.
</footer>

<!-- Bootstrap JS -->
<script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/popper.js@1.16.1/dist/umd/popper.min.js"></script>
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>

</body>
</html>