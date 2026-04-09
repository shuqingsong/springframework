<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
   <h3>用户列表</h3>
   <table>
    <tr>
     <th>编号</th>
     <th>名称</th>
     <th>证件号码</th>
     <th>证件类型</th>
     <th>手机号</th>
     <th>状态</th>
    </tr>
    <c:forEach items="${UserList}" var="user">
    <tr>
	 <td>${user.UserSeq}</td>
   	 <td>${user.Name}</td>
   	 <td>${user.IdNo}</td>
	 <td>${user.IdType}</td>
   	 <td>${user.Mobile}</td>
   	 <td>${user.State}</td>
    </tr>
    </c:forEach>
   </table>

