<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="java.sql.*" %>
<%@ page import="com.r3.sys.getset" %>
<%@ page import="com.r3.sys.DbConnection" %>

<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Appointments</title>
<style>
  body {
    margin: 0;
    padding: 0;
    background: linear-gradient(135deg, #fbc2eb, #f5d5f5);
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    display: flex;
    justify-content: center;
    align-items: flex-start;
    padding: 40px;
  }

  table {
    border-collapse: collapse;
    width: 90%;
    background-color: #fff0f7;
    box-shadow: 0 6px 20px rgba(0, 0, 0, 0.1);
    border-radius: 12px;
    overflow: hidden;
  }

  th, td {
    padding: 14px 18px;
    text-align: center;
    border-bottom: 1px solid #f5c6de;
  }

  th {
    background-color: #f49ac2;
    color: white;
    font-size: 16px;
  }

  tr:hover {
    background-color: #fde2f2;
  }

  a {
    text-decoration: none;
    color: #d9489d;
    font-weight: bold;
    transition: color 0.3s ease;
  }

  a:hover {
    color: #a83078;
  }

  h1 {
    text-align: center;
    color: #c75d93;
  }
</style>
</head>
<body>

<%
Connection con = DbConnection.connect();
int drid = getset.getDrid();
PreparedStatement pstmt = con.prepareStatement("select * from appointments where drid=?");
pstmt.setInt(1, drid);
ResultSet rs = pstmt.executeQuery();
%>

<table>
  <thead>
    <tr>
      <th>AID</th>
      <th>PID</th>
      <th>DRID</th>
      <th>ADate</th>
      <th>ATime</th>
      <th>Astatus</th>
      <th>Prescription</th>
    </tr>
  </thead>
  <tbody>
  <%
  while(rs.next()) {
  %>
    <tr>
      <td><%= rs.getInt(1) %></td>
      <td><%= rs.getInt(2) %></td>
      <td><%= rs.getInt(3) %></td>
      <td><%= rs.getString(4) %></td>
      <td><%= rs.getString(5) %></td>
      <td><%= rs.getString(6) %></td>
      <td><a href="10_Add_Prescription.html">Add Prescription</a></td>
    </tr>
  <%
  }
  %>
  </tbody>
</table>

</body>
</html>
