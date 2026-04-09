<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="/save" method="post">
    用户id:<input type="text" name="id"><br/>
    用户名:<input type="text" name="name"><br/>
    用户国家:<input type="text" name="address.country"><br/>
    用户城市:<input type="text" name="address.city"><br/>
    <input type="submit" value="注册">
</form>
</body>
</html>
