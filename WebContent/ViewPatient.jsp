<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
     <%@ page import ="java.sql.*" %>
     <%@ page import = "com.r3.sys.DbConnection" %>
    
    
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>


<table border="1">
<thead>
  <tr>
    <th>pid</th>
    <th>pname</th>
    <th>pcontact</th>
     <th>paddress</th>
     <th>pemail</th>
     <th>ppassword</th>
     <th>Disease</th>
     <th>AddPrescription</th>
     
  </tr>
</thead>

<% Connection con = DbConnection.connect();
PreparedStatement pstmt = con.prepareStatement("select * from patient ");
ResultSet rs = pstmt.executeQuery();


while(rs.next()){
%>
	<tbody>
    <tr>
      <td><%=rs.getInt(1)%></td>
      <td><%=rs.getString(2)%></td>
      <td><%=rs.getInt(3)%></td>
      <td><%=rs.getString(4)%></td>
      <td><%=rs.getString(5)%></td>
      <td><%=rs.getString(6)%></td>
       <td><%=rs.getString(7)%></td>
      <td><a href = "10_Add_Prescription.html">Add prescription</a></td>
   
    </tr>
    
  
    
  </tbody>
<%
}

%>

</body>
</html>