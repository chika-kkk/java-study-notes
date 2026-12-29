<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
  // 【Java/Servlet側とのつながりヒント】
  // 1. 認証成功時、Servlet側で session.setAttribute("キー名", 値) を入れる想定
  // 2. JSPでは session.getAttribute("キー名") を確認して、未ログインかログイン済みかを判定する
  // 3. 認証NG時は Servlet側で request.setAttribute("errorMessage", "...") をセットして戻す想定
  Object authSession = session.getAttribute("authUser");
  boolean isAuthenticated = (authSession != null);
  String errorMessage = (String) request.getAttribute("errorMessage");
%>
<!DOCTYPE html>
<html lang="ja">
<head>
  <meta charset="UTF-8">
  <title>認証・メイン表示</title>
</head>
<body>

<% if (!isAuthenticated) { %>
  <!-- ▼ 未ログイン時：認証フォーム -->
  <h1>ログイン</h1>

  <% if (errorMessage != null) { %>
    <p style="color: red;"><%= errorMessage %></p>
  <% } %>

  <!-- 【ヒント】action はこれから作る認証用ServletのURL（例: auth）に合わせる -->
  <form action="auth" method="post">
    <div>
      <label for="loginId">ログインID：</label>
      <input type="text" id="loginId" name="loginId" required>
    </div>
    <div>
      <label for="password">パスワード：</label>
      <input type="password" id="password" name="password" required>
    </div>
   
    <div></div>
    
    <button type="submit">ログイン</button>
  </form>

<% } else { %>
  <!-- ▼ ログイン済み時：認証後に見せるエリア -->
  <h1>認証完了</h1>
  <p>ログインIDとパスワードが一致しました。</p>

  <!-- 【ヒント】session に保存した値やオブジェクトをここから取り出して表示できる -->
  <p>セッション情報：<%= authSession %></p>

  <!-- 【ヒント】ログアウト用のServletやリンクをあとで追加すると、フラグを消す動きも試せる -->
  <p><a href="employees">従業員一覧画面へ</a></p>
<% } %>

</body>
</html>