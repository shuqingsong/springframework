<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="/data/list" method="post">
    用户1编号:<input type="text" name="userList[0].id"><br/>
    用户1名称:<input type="text" name="userList[0].name"><br/>
    用户1国家:<input type="text" name="userList[0].address.country"><br/>
    用户1地址:<input type="text" name="userList[0].address.city"><br/>
    <br/>
    用户2编号:<input type="text" name="userList[1].id"><br/>
    用户2名称:<input type="text" name="userList[1].name"><br/>
    用户2国家:<input type="text" name="userList[1].address.country"><br/>
    用户2地址:<input type="text" name="userList[1].address.city"><br/>
    <input type="submit" value="提交">
</form>
</body>
</html>
