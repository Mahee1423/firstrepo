<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
int num1=Integer.parseInt(request.getParameter("num1"));
int num2=Integer.parseInt(request.getParameter("num2"));
String op=request.getParameter("op");
double result=0;
if(op.equals("+")){
	result=num1+num2;
}
else if(op.equals("-")){
	result=num1-num2;
}
else if(op.equals("*")){
	result=num1*num2;
}
else if(op.equals("/")){
	result=num1/num2;
}
%>
<h2> Result</h2>
number1:<%=num1 %>
number2:<%=num2 %>
operation:<%=op %>
Result:<%=result %>

</body>
</html>