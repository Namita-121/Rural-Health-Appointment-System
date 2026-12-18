<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import ="java.sql.*" %>
<%@ page import = "com.r3.sys.DbConnection" %>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Status Update</title>
<style>
  body {
    margin: 0;
    padding: 0;
    height: 100vh;
    background: linear-gradient(135deg, #fbc2eb, #f5d5f5);
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    display: flex;
    justify-content: center;
    align-items: center;
  }
  .message-box {
    background-color: #ffffffcc;
    padding: 40px 60px;
    border-radius: 20px;
    box-shadow: 0 6px 20px rgba(0, 0, 0, 0.1);
    text-align: center;
  }
  h1 {
    color: #c75d93;
    font-size: 24px;
    margin-bottom: 10px;
  }
  p {
    font-size: 16px;
    color: #a44f75;
  }
</style>
<script>
  // Auto-redirect after 3 seconds
  setTimeout(function() {
    window.location.href = "View_Doctor.jsp";
  }, 3000);
</script>
</head>
<body>
<%
try {
    int drid = Integer.parseInt(request.getParameter("drid"));
    String dstatus = request.getParameter("dstatus");

    Connection con = DbConnection.connect();

    PreparedStatement pstmt = con.prepareStatement("update doctor set dstatus=? where drid=?");
    pstmt.setString(1, dstatus);
    pstmt.setInt(2, drid);
    int i = pstmt.executeUpdate();
    if (i > 0) {
%>
    <div class="message-box">
      <h1>Status Updated Successfully</h1>
      <p>Redirecting to doctor list...</p>
    </div>
<%
    } else {
        response.sendRedirect("Error.html");
    }
} catch (Exception e) {
    e.printStackTrace();
    response.sendRedirect("error.html");
}
%>
</body>
</html>
