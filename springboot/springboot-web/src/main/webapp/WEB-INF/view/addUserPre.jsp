<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
	<title>Hello Spring Boot</title>
    <script type="text/javascript" src="/js/jquery.min.js"></script>
    <script type="text/javascript">
        function add(clickObj) {
            $("#form1").attr("method","post");
            $("#form1").attr("encoding","application/x-www-form-urlencoded;charset=utf-8");
            $("#form1").attr("action","/api/addUserResult");
            $("#form1").submit();
        }
        function add1(clickObj) {
            //ajax请求
            $.ajax({
                type: "post",
                url: "/api/addUserResult",
                contentType : "application/x-www-form-urlencoded;charset=utf-8",//请求数据格式(默认)
                data: $("#form1").serialize(),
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
       function add2(clickObj) {
           var param ={
               "UserSeq": $("#UserSeq").val(),
               "Name": $("#Name").val(),
               "IdNo": $("#IdNo").val(),
               "IdType": $("#IdType").val(),
               "Mobile": $("#Mobile").val(),
               "State": $("#State").val()
           };
           //ajax请求
           $.ajax({
               type: "post",
               url: "/api/addUserResult1",
               contentType : "application/json;charset=utf-8",//请求数据格式(json)
               data:JSON.stringify(param),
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
   <h3>用户新增</h3>
   <%--$(“#form1”).submit();--%>
   <form id="form1" method="post" action="/api/addUserResult">
   <table>
      <tr>
         <td><label>UserSeq:</label></td>
         <td><input id="UserSeq" name="UserSeq" type="text"/></td>
      </tr>
      <tr>
         <td><label>Name:</label></td>
         <td><input id="Name" name="Name" type="text"/></td>
      </tr>
      <tr>
         <td><label>IdNo:</label></td>
         <td><input id="IdNo" name="IdNo" type="text"/></td>
      </tr>
      <tr>
         <td><label>IdType:</label></td>
         <td><input id="IdType" name="IdType" type="text"/></td>
      </tr>
      <tr>
         <td><label>Mobile:</label></td>
         <td><input id="Mobile" name="Mobile" type="text"/></td>
      </tr>
      <tr>
         <td><label>State:</label></td>
         <td><input id="State" name="State" type="text"/></td>
      </tr>
      <tr>
         <td><input type="submit" value="新增"/></td>
         <td><input type="button" value="新增1" onclick="add1(this)"/></td>
         <td><input type="button" value="新增2" onclick="add2(this)"/></td>
      </tr>
   </table>  
   </form>
</div>
</body>
</html>
