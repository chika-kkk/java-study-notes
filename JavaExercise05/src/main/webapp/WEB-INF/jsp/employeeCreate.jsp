<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>従業員登録</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/employeeCreate.css">
</head>
<body>
	<h2>従業員登録</h2>

	<form action="${pageContext.request.contextPath}/employees/confirm"
		method="post">
		<div>
			<h3>従業員情報</h3>
			<div>
				<input type="hidden" name="csrfToken"
					value="${sessionScope.csrfToken}">
				<p>
					ログインID：<input type="text" name="loginId" value='${randomCode}'
						readonly>
				</p>
				<p>
					名前：<input type="text" name="name" required>
				</p>
				<p>
					メールアドレス：<input type="email" name="email" required>
				</p>
				<p>
					パスワード：<input type="password" name="password" required>
				</p>
				<p>
					パスワード（確認）：<input type="password" name="passwordConfirm" required>
				</p>
			</div>
		</div>

		<div>
			<h3>従業員詳細情報</h3>
			<div>
				<p>
					年齢：<input type="number" name="age">
				</p>
				<p>
					プロフィール：<br>
					<textarea name="profile" rows="4" cols="40"></textarea>
				</p>
				<p>
					出身地：<input type="text" name="birthplace">
				</p>
				<p>
					身長：<input type="number" step="0.1" name="height">cm
				</p>
				<p>
					体重：<input type="number" step="0.1" name="weight">kg
				</p>
			</div>
		</div>

		<button type="submit">確認画面へ進む</button>

		<p>
			<a href="${pageContext.request.contextPath}/employees">従業員一覧へ</a>
		</p>
	</form>
	<script src="${pageContext.request.contextPath}/js/employee-create.js"
		defer></script>
</body>
</html>
<!--SQLで取ってきたデータを、JSPを使ってブラウザに表示させる-->