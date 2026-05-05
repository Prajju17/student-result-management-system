<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="style.css">
<meta charset="UTF-8">
<title>Student List</title>
 <style>
        body {
            font-family: Arial;
            padding: 20px;
        }
        h2{
        	color:white;
        }
        
        form{
        	color:white;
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

        a {
            text-decoration: none;
            color: blue;
        }

        a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body class = "list-bg">

<jsp:include page="../navbar.jsp" />

<%@ page import="java.util.*, model.StudentResult" %>

<h2>Students - Semester ${sem}</h2>

<form action="viewResult" method="get" style="margin-top:20px;">
    Search USN:
    <input type="text" name="usn" required>

    Sem:
    <input type="number" name="sem" required>

    <input type="submit" value="Search">
</form>

<table border="1">
<tr>
    <th>USN</th>
    <th>Name</th>
    <th>SGPA</th>
    <th>CGPA</th>
    <th>Action</th>
</tr>

<%
List<StudentResult> list = (List<StudentResult>) request.getAttribute("list");

for(StudentResult s : list) {
%>

<tr>
    <td><%= s.getUsn() %></td>
    <td><%= s.getName() %></td>
    <td><%= s.getSgpa() %></td>
    <td><%= s.getCgpa() %></td>
    <td>
       <a href="viewResult?usn=<%=s.getUsn()%>&sem=${sem}">
        View / Edit
    </a>

    <br><br>

    <a href="marks?usn=<%=s.getUsn()%>&sem=<%=Integer.parseInt(request.getAttribute("sem").toString()) + 1%>">
        Add Next Sem
    </a>
    </td>
</tr>

<% } %>

</table>
</body>
</html>