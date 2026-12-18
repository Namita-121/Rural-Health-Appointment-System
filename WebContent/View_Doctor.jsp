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
    <th>DrId</th>
    <th>Drname</th>
    <th>DrSpecialization</th>
     <th>Drcontact</th>
     <th>Dremail</th>
     <th>Drpassword<th>

<th colspan = "2">Action</th> <%--Merged Action column for approved disapproved,delete --%>
</tr>

<%
try{
   Connection con = DbConnection.connect();
		PreparedStatement pstmt = con.prepareStatement("select * from doctor");
		ResultSet rs = pstmt.executeQuery();
		System.out.println("Successfully executed:");
		while(rs.next()){
			int drid = rs.getInt(1);
			String drname = rs.getString(2);
			String drspecialization = rs.getString(3);
			int drcontact =rs.getInt(4);
			String dremail = rs.getString(5);
			String drpassword = rs.getString(6);
			String dstatus = rs.getString(7);

%>

<tr>
    <td><%=drid%></td>
    <td><%=drname%></td>
    <td><%=drspecialization%></td>
    <td><%=drcontact%></td>
    <td><%=dremail%></td>
    <td><%=drpassword%></td>
    <td><%=dstatus%></td>
    
    <td><a class="btn approve"href="UpdateDoctorStatus.jsp?drid=<%=rs.getInt(1)%>&dstatus=Approved">Approve</a>
     <td><a class="btn approve"href="UpdateDoctorStatus.jsp?drid=<%=rs.getInt(1)%>&dstatus=DisApproved">DisApprove</a>
     
     </td>
     <td><a class = "btn delete" href="DeleteDoctor.jsp?drid=<%=rs.getInt(1)%>">Delete</a></td>
    
 <% 
 
     }
}catch(Exception e){
	e.printStackTrace();
	response.sendRedirect("Error.html");
	
}
%>
</table>

</body>
</html>