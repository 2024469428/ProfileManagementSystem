<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@page import="model.ProfileBean"%>

<%
    ProfileBean pb =
        (ProfileBean) request.getAttribute("profile");
%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Profile Information</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
}

body{

    background-image:url("images/2.jpg");

    background-size:cover;

    background-position:center;

    background-repeat:no-repeat;

    height:100vh;

    font-family:Arial, sans-serif;

    display:flex;

    justify-content:flex-end;

    align-items:center;

    padding-right:120px;
}

/* PROFILE BOX */

.profile-box{

    width:45%;

    background:rgba(255,255,255,0.85);

    padding:40px;

    border-radius:20px;

    backdrop-filter:blur(5px);

    box-shadow:0 10px 25px rgba(0,0,0,0.3);
}

h1{

    text-align:center;

    color:#1e3c72;

    margin-bottom:30px;

    font-size:42px;
}

p{

    margin:18px 0;

    font-size:20px;

    color:#222;

    line-height:1.5;
}

strong{

    color:#000;
}

/* BUTTON */

.btn{

    display:block;

    width:100%;

    text-align:center;

    margin-top:30px;

    padding:12px;

    background:#3498db;

    color:white;

    text-decoration:none;

    border-radius:10px;

    font-size:18px;

    transition:0.3s;
}

.btn:hover{

    background:#2980b9;
}

</style>

</head>

<body>

<div class="profile-box">

    <h1>Student Profile</h1>

    <p>
        <strong>Name:</strong>
        <%= pb.getName() %>
    </p>

    <p>
        <strong>Student ID:</strong>
        <%= pb.getStudentId() %>
    </p>

    <p>
        <strong>Program:</strong>
        <%= pb.getProgram() %>
    </p>

    <p>
        <strong>Email:</strong>
        <%= pb.getEmail() %>
    </p>

    <p>
        <strong>Hobbies:</strong>
        <%= pb.getHobbies() %>
    </p>

    <p>
        <strong>Introduction:</strong>
        <%= pb.getIntro() %>
    </p>

     <a href="viewProfiles.jsp" class="btn">
        View All Profile
    </a>
    
    <a href="index.html" class="btn">
        Back to Form
    </a>
    
    

</div>

</body>

</html>