<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="/css/common.css">
    <title>로그인 페이지</title>
</head>
<body>
    <div class="login-wrapper">
        <h2>Login</h2>
        <form method="post" action="./actionLogin.do" id="login-form">
            <input type="text" name="userName" placeholder="Email" required />
            <input type="password" name="userPassword" placeholder="Password" required />
            <label for="remember-check"><input type="checkbox" id="remember-check" />아이디 저장하기</label>
            <input type="submit" value="Login">
        </form>
    </div>
</body>
</html>
