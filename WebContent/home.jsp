<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="style.css">
<meta charset="UTF-8">
<title>Dashboard</title>

<style>
    body {
        margin: 0;
    	font-family: 'Segoe UI', sans-serif;
    	height: 100vh;
    }

    .container {
        background: rgba(255,255,255,0.15);
	    backdrop-filter: blur(15px);
	    border-radius: 15px;
	    padding: 30px;
	    width: 350px;
	    margin: 80px auto;
	    color: white;
	    box-shadow: 0 8px 32px rgba(0,0,0,0.2);
    }

    input, select {
	    width: 80%;
	    padding: 10px;
	    margin: 10px;
	    border-radius: 8px;
	    border: none;
	    outline: none;
	}
	
	input[type="submit"] {
	    background: #00d4ff;
	    color: black;
	    font-weight: bold;
	    cursor: pointer;
	    transition: 0.3s;
	}

	input[type="submit"]:hover {
	    background: #00a3cc;
	    transform: scale(1.05);
	}

    a {
        display: block;
        margin-top: 15px;
        text-decoration: none;
        background: #333;
        color: white;
        padding: 10px;
        border-radius: 5px;
    }

    a:hover {
        background: #555;
    }
</style>

</head>

<body class = "dashboard-bg">

<jsp:include page="navbar.jsp" />

<div class="container">

    <h2>Teacher Dashboard</h2>

    <!-- View Students -->
    <form action="students" method="get">
        <h3>Select Semester</h3>

        <select name="sem">
            <option value="1">Sem 1</option>
            <option value="2">Sem 2</option>
            <option value="3">Sem 3</option>
            <option value="4">Sem 4</option>
            <option value="5">Sem 5</option>
            <option value="6">Sem 6</option>
            <option value="7">Sem 7</option>
            <option value="8">Sem 8</option>
        </select>

        <br>
        <input type="submit" value="View Students">
    </form>

    <hr>

    <!-- Search -->
    <form action="viewResult" method="get">
        <h3>Search Student</h3>

        USN: <input type="text" name="usn" required>
        Sem: <input type="number" name="sem" required>

        <br>
        <input type="submit" value="Search">
    </form>

    <hr>

    <!-- Add Marks -->
    <a href="marks">➕ Add Student Marks</a>

</div>

</body>
</html>