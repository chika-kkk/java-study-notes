<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>従業員登録確認</title>
</head>
<body>
	<h2>入力内容確認画面</h2>
	<form action="${pageContext.request.contextPath}/employees/register"
		method="post">
		<div>
			<div>
				従業員情報
				<div>
					<input type="hidden" name="loginId"
						value="<%=request.getAttribute("loginId")%>"> <input
						type="hidden" name="name"
						value="<%=request.getAttribute("name")%>"> <input
						type="hidden" name="email"
						value="<%=request.getAttribute("email")%>"> <input
						type="hidden" name="password"
						value="<%=request.getAttribute("password")%>"> <input
						type="hidden" name="passwordConfirm"
						value="<%=request.getAttribute("passwordConfirm")%>"> <input
						type="hidden" name="age" value="<%=request.getAttribute("age")%>">
					<input type="hidden" name="profile"
						value="<%=request.getAttribute("profile")%>"> <input
						type="hidden" name="birthplace"
						value="<%=request.getAttribute("birthplace")%>"> <input
						type="hidden" name="height"
						value="<%=request.getAttribute("height")%>"> <input
						type="hidden" name="weight"
						value="<%=request.getAttribute("weight")%>">
					<p>
						ログインID：
						<%=request.getAttribute("loginId")%></p>
					<p>
						名前：
						<%=request.getAttribute("name")%></p>
					<p>
						メールアドレス：
						<%=request.getAttribute("email")%></p>
					<p>
						パスワード：
						<%=request.getAttribute("password")%></p>
					<p>
						パスワード（確認）：
						<%=request.getAttribute("passwordConfirm")%></p>
				</div>
			</div>

			<div>
				従業員詳細情報
				<div>
					<p>
						年齢：
						<%=request.getAttribute("age")%></p>
					<p>
						プロフィール：
						<%=request.getAttribute("profile")%></p>
					<p>
						出身地：
						<%=request.getAttribute("birthplace")%></p>
					<p>
						身長：
						<%=request.getAttribute("height")%>cm
					</p>
					<p>
						体重：
						<%=request.getAttribute("weight")%>kg
					</p>
				</div>
			</div>
		</div>


		<button type="button" onclick="history.back();">修正する</button>

		<button type="submit">登録する</button>
	</form>
</body>
</html>