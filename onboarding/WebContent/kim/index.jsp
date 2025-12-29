<%@page import="dc.DcDatabase"%>
<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.PreparedStatement"%>
<%@page import="java.sql.Connection"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
		Connection conn = null;
		PreparedStatement psmt = null;
		ResultSet rs = null;
		String sql = "SELECT id, reg_dt, contents FROM tb_test WHERE id = ? ORDER BY reg_dt DESC";
		
		
		try{
			conn = DcDatabase.getConnection();
			psmt = conn.prepareStatement(sql);
			//바인딩
			psmt.setString(1, "2");
			
			rs = psmt.executeQuery();
			
			while(rs.next())
			{ // result
				%>
					<span><%=rs.getString("contents") %></span>
				
				<% 				
			}
			
		}
		finally
		{
			DcDatabase.close(rs, psmt, conn); //버퍼는 무조건 닫아주세요
		}
				
	
	
	%>


</body>
</html>