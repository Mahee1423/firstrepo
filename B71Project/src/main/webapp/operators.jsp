<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
   <h1>Calculator</h1>
   <form action="resultt.jsp" method="post">
   <input type="number" name=num1><br>
   <input type="number" name=num2><br>
   
   <select name=op>
     <option va]ue="+">+</option>
     <option va]ue="-">-</option>
     <option va]ue="*">*</option>
     <option va]ue="%">%</option>
   </select>
   <input type="submit" value="calculations">
   </form>
</body>
</html>