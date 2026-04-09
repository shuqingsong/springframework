<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
    <title>Hello Spring Boot</title>
   <script type="text/javascript" src="/js/jquery.min.js"></script>
</head>
<body>
   <h3>用户新增结果</h3>
   <table>
      <tr>
         <td>UserSeq:</td>
         <td>${UserSeq}</td>
      </tr>
      <tr>
         <td>Name:</td>
         <td>${Name}</td>
      </tr>
      <tr>
         <td>IdNo:</td>
         <td>${IdNo}</td>
      </tr>
      <tr>
         <td>IdType:</td>
         <td>${IdType}</td>
      </tr>
      <tr>
         <td>Mobile:</td>
         <td>${Mobile}</td>
      </tr>
      <tr>
         <td>State:</td>
         <td>${State}</td>
      </tr>
   </table>  
</body>
</html>
