<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
    <title>Hello Spring Boot</title>
    <script type="text/javascript" src="/js/jquery.min.js"></script>
    <script type="text/javascript">
        function query1(clickObj) {
            //ajax请求
            $.ajax({
                type: "get",
                url: "/api/userList",
                contentType : "application/x-www-form-urlencoded;charset=utf-8",//请求数据格式(默认)
                dataType: "html",//返回数据格式html
                success: function(data) {
                    console.log(data);//打印服务端返回的数据(调试用)
                    $("#form2").html(data);
                },
                error: function(data) {
                    console.log(data);//打印服务端返回的数据(调试用)
                    alert("Error");
                }
            });
        }
        function query2(clickObj) {
            //ajax请求
            $.ajax({
                type: "get",
                url: "/api/userList1",
                contentType : "application/x-www-form-urlencoded;charset=utf-8",//请求数据格式(默认)
                dataType: "json",//返回数据格式json
                success: function(data) {
                    console.log(data);//打印服务端返回的数据(调试用)
                    var str="<table><tr><th>编号</th><th>名称</th><th>证件号码</th><th>证件类型</th><th>手机号</th><th>状态</th></tr>";
                    $.each(data, function(index, item){
                        str += "<tr><td>"+item.UserSeq+"</td>";
                        str += "<td>"+item.Name+"</td>";
                        str += "<td>"+item.IdNo+"</td>";
                        str += "<td>"+item.IdType+"</td>";
                        str += "<td>"+item.Mobile+"</td>";
                        str += "<td>"+item.State+"</td></tr>";
                    });
                    str += "</table>";
                    $("#div4").html(str);
                    $("#div3").attr("style","display:block;");
                },
                error: function(data) {
                    console.log(data);//打印服务端返回的数据(调试用)
                    alert("Error");
                }
            });
        }
        function addPer1(clickObj) {
            $("#form1").attr("method","get");
            $("#form1").attr("encoding","application/x-www-form-urlencoded;charset=utf-8");
            $("#form1").attr("action","/api/addUserPre");
            $("#form1").submit();
        }
        function addPer2(clickObj) {
            //ajax请求
            $.ajax({
                type: "get",
                url: "/api/addUserPre",
                contentType : "application/x-www-form-urlencoded;charset=utf-8",//请求数据格式(默认)
                dataType: "html",//返回数据格式html
                success: function(data) {
                    console.log(data);//打印服务端返回的数据(调试用)
                    $("#div1").html(data);
                },
                error: function(data) {
                    console.log(data);//打印服务端返回的数据(调试用)
                    alert("Error");
                }
            });
        }
    </script>
</head>
<body>
<div id="div1">
    <h3>用户查询</h3>
    <%--$(“#form1”).submit();--%>
    <form id="form1" method="get" action="/api/addUserPre">
        <table>
            <tr>
                <td><input type="button" value="查询" onclick="query1(this)"/></td>
                <td><input type="button" value="查询1" onclick="query2(this)"/></td>
                <td><input type="submit" value="新增"/></td>
                <td><input type="button" value="新增1" onclick="addPer1(this)"/></td>
                <td><input type="button" value="新增2" onclick="addPer2(this)"/></td>
            </tr>
        </table>
    </form>
</div>
<div id="div2">
    <form id="form2" method="post" action="#">
    </form>
</div>
<div id="div3" style="display: none">
    <form id="form3" method="post" action="#">
        <h3>用户列表</h3>
        <div id="div4">
        </div>
    </form>
</div>
</body>
</html>
