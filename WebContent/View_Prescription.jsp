<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import ="java.sql.*" %>
<%@ page import = "com.r3.sys.*" %>
 
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

<table border="2">
<thead>
  <tr>
    <th>id</th>
    <th>Aid</th>
    <th>Pid</th>
     <th>Drid</th>
     <th>PName</th>
     <th>prtext</th>
     <th>prdate</th>
     
  </tr>
</thead>


<% Connection con = DbConnection.connect();
//int pid= Integer.parseInt(request.getParameter("pid"));
int aid =setget.getAid();
int pid= pojo.getPid();

PreparedStatement pstmt = con.prepareStatement("select * from prescriptions where pid=?");
pstmt.setInt(1, pid);
ResultSet rs = pstmt.executeQuery();


while(rs.next()){
%>
	<tbody>
    <tr>
      <td><%=rs.getInt(1)%></td>
      <td><%=rs.getInt(2)%></td>
      <td><%=rs.getInt(3)%></td>
      <td><%=rs.getInt(4)%></td>
      <td><%=rs.getString(5)%></td>
      <td><%=rs.getString(6)%></td>
      <td><%=rs.getString(7)%></td>
  
   
    </tr>
    
  
    
  </tbody>
<%
}

%>

</table>

</body>
</html>