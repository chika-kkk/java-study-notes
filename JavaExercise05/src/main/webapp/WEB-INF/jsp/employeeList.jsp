<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List,com.javaexercise.list.Employee"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>従業員一覧</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/employee-list.css">
</head>
<body>
	<h2>従業員一覧画面</h2>

	<p>
		<a href="${pageContext.request.contextPath}/employees/create">新規従業員登録へ</a>
	</p>

	<form action="${pageContext.request.contextPath}/employees/Lists"
		method="">
		<%
		// サーブレットから渡されたリストを受け取る
		List<Employee> employeeList = (List<Employee>) request.getAttribute("employeeList");
		%>

		<%
		if (employeeList == null || employeeList.isEmpty()) {
		%>
		<p>従業員情報はありません</p>
		<%
		} else {
		%>
		<table border="1">
			<tr>
				<th>ID</th>
				<th>名前</th>
				<th>メールアドレス</th>
				<th>年齢</th>
				<th>プロフィール</th>
				<th>出身地</th>
				<th>身長</th>
				<th>体重</th>
				<th>ログインID</th>
				<th>更新日時</th>
			</tr>
			<%
			for (Employee emp : employeeList) {
			%>
			<tr>
				<td><%=emp.getId()%></td>
				<td><%=emp.getName()%></td>
				<td><%=emp.getEmail()%></td>
				<td><%=emp.getAge()%></td>
				<td><%=emp.getProfile()%></td>
				<td><%=emp.getBirthplace()%></td>
				<td><%=emp.getHeight()%>cm</td>
				<td><%=emp.getWeight()%>kg</td>
				<td><%=emp.getloginId()%></td>
				<td><%=emp.getupdated_at()%></td>
			</tr>
			<%
			}
			%>
		</table>
		<%
		}
		%>
	</form>
</body>
</html>