<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
<div>
    <h1><%= "Chuyển đổi tiền tệ" %>
</h1>
    <br/>
   <form method="get" action="result">
       <label></label>
       <input type="number" name="rate" placeholder="Enter your rate">
       <input type="number" name="usd" placeholder="Enter your usd">
       <button type="submit">Convert</button>
   </form></div>

</body>
</html>