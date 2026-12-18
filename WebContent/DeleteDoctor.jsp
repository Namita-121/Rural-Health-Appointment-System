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
<% Connection con = DbConnection.connect();
int drid= Integer.parseInt(request.getParameter("drid"));
PreparedStatement pstmt = con.prepareStatement("delete  from doctor where drid=?");
pstmt.setInt(1,drid);
int i = pstmt.executeUpdate();

if(i>0){
	response.sendRedirect("dashboard.html");
}
else{
	response.sendRedirect("error.html");
}

%>


</body>
</html>