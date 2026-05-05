<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
	<link rel="stylesheet" href="style.css">
    <title>Add Marks</title>
    <style>
       body {
		    margin: 0;
		    font-family: 'Segoe UI', sans-serif;
		    height: 100vh;
		}
		
		/* Overlay for darkening background */
		.overlay {
		    background: rgba(0,0,0,0.6);
		    height: 100vh;
		    display: flex;
		    justify-content: center;
		    align-items: center;
		}
		
		/* Glass card */
		.container {
		    background: rgba(255,255,255,0.15);
		    backdrop-filter: blur(12px);
		    padding: 30px;
		    border-radius: 15px;
		    width: 90%;
		    max-width: 900px;   /* IMPORTANT */
		    color: white;
		    box-shadow: 0 8px 32px rgba(0,0,0,0.3);
		    overflow-x: auto
		}
		
		/* Inputs */
		input {
		    padding: 10px;
		    margin: 5px;
		    border-radius: 6px;
		    border: none;
		    outline: none;
		}
		
		/* Table */
		table {
		    width: 100%;
		    margin-top: 15px;
		    border-collapse: collapse;
		}
		
		th {
		    background: rgba(0,0,0,0.5);
		    color: white;
		}
		
		td, th {
		    padding: 10px;
		    text-align: center;
		}
		
		td input {
		    width: 90%;
		    box-sizing: border-box;
		}
		
		/* Button */
		input[type="submit"] {
		    background: #00d4ff;
		    color: black;
		    font-weight: bold;
		    cursor: pointer;
		    margin-top: 15px;
		    transition: 0.3s;
		}
		
		input[type="submit"]:hover {
		    background: #00a3cc;
		    transform: scale(1.05);
		}
    </style>
</head>
<body class = "marks-bg">

<jsp:include page="navbar.jsp" />

<div class="overlay">
    <div class="container">

        <h2>Enter Student Marks</h2>

        <form action="addMarks" method="post">

            USN: <input type="text" name="usn" value="${param.usn}"><br>
            Name: <input type="text" name="name" required><br>
            Semester: <input type="number" name="sem" value="${param.sem}"><br><br>

            <table border="1">
                <tr>
                    <th>Subject</th>
                    <th>Marks</th>
                    <th>Credits</th>
                </tr>

                <% for(int i=1; i<=5; i++) { %>
                <tr>
                    <td><input type="text" name="sub<%=i%>"></td>
                    <td><input type="number" name="marks<%=i%>"></td>
                    <td><input type="number" name="cred<%=i%>"></td>
                </tr>
                <% } %>

            </table>

            <input type="submit" value="Submit">

        </form>

    </div>
</div>
</body>
</html>