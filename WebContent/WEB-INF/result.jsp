<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
	<link rel="stylesheet" href="style.css">
    <title>Student Result</title>
    <style>
        body { 
        	font-family: Arial; 
        	padding: 20px; 
        }
        table {
		    width: 80%;
		    margin: 30px auto;
		    border-collapse: collapse;
		    background: rgba(255,255,255,0.9);
		    border-radius: 10px;
		    overflow: hidden;
		}
		
		th {
		    background: #2c3e50;
		    color: white;
		    padding: 12px;
		}
		
		td {
		    padding: 10px;
		    text-align: center;
		}
		
		tr:hover {
		    background: #f1f1f1;
		    transition: 0.3s;
		}
		
		button, input[type="submit"] {
		    padding: 8px 14px;
		    border: none;
		    border-radius: 6px;
		    cursor: pointer;
		    transition: 0.3s;
		    font-weight: bold;
		}
		
		button:hover, input[type="submit"]:hover {
		    transform: scale(1.08);
		}
		
		/* Update button */
		.update-btn {
		    background: #527de3;
		    color: white;
		}
		
		/* Delete button */
		.delete-btn {
		    background: #e74c3c;
		    color: white;
		}
		.result-container {
		    background: rgba(0,0,0,0.6);
		    padding: 20px;
		    border-radius: 10px;
		    color: white;
		    width: 80%;
		    margin: 20px auto;
		}
    </style>
</head>
<body class = "result-bg">

<jsp:include page="../navbar.jsp" />

<div class="result-container">

<h2>Student Result</h2>

<p><b>USN:</b> ${usn}</p>
<p><b>Name:</b> ${name}</p>
<p><b>Semester:</b> ${sem}</p>

<table>
<tr>
    <th>Subject</th>
    <th>Marks</th>
    <th>Credits</th>
    <th>Action</th>
    
</tr>

<%
    java.sql.ResultSet rs = (java.sql.ResultSet) request.getAttribute("rs");
    while(rs.next()) {
%>

  <tr>
	<form method="post">
	    <td>
	        <input type="text" name="subject" value="<%= rs.getString("subject") %>">
	    </td>
	    <td>
	        <input type="number" name="marks" value="<%= rs.getInt("marks") %>">
	    </td>
	    <td>
	        <input type="number" name="credits" value="<%= rs.getInt("credits") %>">
	    </td>
	
	    <input type="hidden" name="id" value="<%= rs.getInt("id") %>">
	    <input type="hidden" name="usn" value="${usn}">
	    <input type="hidden" name="sem" value="${sem}">
	
	    <td>
	        <!-- UPDATE BUTTON -->
	        <button class="update-btn" type="submit" formaction="updateMarks">Update</button>

			<button class="delete-btn" type="submit" formaction="deleteMarks" onclick="return confirm('Are you sure?')">Delete</button>
	    </td>
	</form>
</tr>  
	
<% } %>

</table>

<br>
<h3>SGPA: ${sgpa}</h3>
<h3>CGPA: ${cgpa}</h3>
</div>

</body>
</html>