<%@ page import="java.sql.*" %>

<html>
<head>
    <title>All Profiles</title>

    
    <link rel="stylesheet" href="style.css">
<style>

.container {
    width: 60%;
    margin: auto;
    background: rgba(255,255,255,0.9);
    padding: 25px;
    border-radius: 15px;
    text-align: center;
}

table {
    width: 100%;
    margin: 20px auto;
    border-collapse: collapse;
    table-layout: fixed; 
    background: white;
}

table, th, td {
    border: 1px solid #333;
}

th {
    background: #e6e6e6;
    font-weight: bold;
}

th, td {
    padding: 8px;
    font-size: 14px;
    text-align: center;
    word-wrap: break-word; 
}

td a {
    display: block;
    margin: 3px;
    font-size: 13px;
    color: purple;
    text-decoration: underline;
}

td a:hover {
    color: darkblue;
}

th:nth-child(1), td:nth-child(1) { width: 5%; }
th:nth-child(2), td:nth-child(2) { width: 20%; }
th:nth-child(3), td:nth-child(3) { width: 15%; }
th:nth-child(4), td:nth-child(4) { width: 10%; }
th:nth-child(5), td:nth-child(5) { width: 25%; }
th:nth-child(6), td:nth-child(6) { width: 15%; }
th:nth-child(7), td:nth-child(7) { width: 10%; }

</style>

</head>

<body>

<div class="container">

<h2>All Student Profiles</h2>

<table>

<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Student ID</th>
    <th>Program</th>
    <th>Email</th>
    <th>Hobbies</th>
    <th>Action</th>
</tr>

<%
try {

  
    Class.forName("org.apache.derby.jdbc.ClientDriver");

    Connection con = DriverManager.getConnection(
        "jdbc:derby://localhost:1527/student_profiles",
        "APP",
        "APP"
    );

    Statement stmt = con.createStatement();

   
    ResultSet rs = stmt.executeQuery("SELECT * FROM PROFILES");

    while(rs.next()) {
%>

<tr>
    <td><%= rs.getInt("ID") %></td>
    <td><%= rs.getString("NAME") %></td>
    <td><%= rs.getString("STUDENTID") %></td>
    <td><%= rs.getString("PROGRAM") %></td>
    <td><%= rs.getString("EMAIL") %></td>
    <td><%= rs.getString("HOBBIES") %></td>
    
    
    <td>
        <a href="DeleteServlet?id=<%= rs.getInt("ID") %>">Delete</a>
        <a href="editProfile.jsp?id=<%= rs.getInt("ID") %>">Edit</a>
    </td>


    </tr>

<%
    }

    con.close();

} catch(Exception e){
    out.println("<p style='color:red'>" + e + "</p>");
}
%>

</table>

<br>
        
        <button type="button" onclick="window.location.href='index.html'">
            Back To Form
        </button>

</div>

</body>
</html>