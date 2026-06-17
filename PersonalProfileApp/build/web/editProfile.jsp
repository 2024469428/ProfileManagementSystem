<%@ page import="java.sql.*" %>

<%
String id = request.getParameter("id");

Connection con = null;
PreparedStatement ps = null;
ResultSet rs = null;

try {
    Class.forName("org.apache.derby.jdbc.ClientDriver");

    con = DriverManager.getConnection(
        "jdbc:derby://localhost:1527/student_profiles",
        "APP",
        "APP"
    );

    ps = con.prepareStatement("SELECT * FROM PROFILES WHERE ID=?");
    ps.setInt(1, Integer.parseInt(id));
    rs = ps.executeQuery();

    if(rs.next()){
%>


<html>
<head>
    <title>Edit Profile</title>
    <link rel="stylesheet" href="style.css">
    
    
<style>
        .container {
            width: 50%;
            margin: auto;
            margin-top: 80px;   /* ? bagi turun sikit */
            text-align: left;
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
        }
    </style>

</head>

<body>

<div class="container">

<h2>Edit Profile</h2>

<form action="UpdateServlet" method="post">


    <input type="hidden" name="id" value="<%= rs.getInt("ID") %>">

    Name:
    <input type="text" name="name" value="<%= rs.getString("NAME") %>"><br>

    Student ID:
    <input type="text" name="studentId" value="<%= rs.getString("STUDENTID") %>"><br>

    Program:
    <input type="text" name="program" value="<%= rs.getString("PROGRAM") %>"><br>

    Email:
    <input type="text" name="email" value="<%= rs.getString("EMAIL") %>"><br>

    Hobbies:
    <input type="text" name="hobbies" value="<%= rs.getString("HOBBIES") %>"><br>

    <button type="submit">Update</button>

</form>
    
</div>

</body>
</html>


<%
    }

    con.close();

} catch(Exception e){
    out.println(e);
}
%>