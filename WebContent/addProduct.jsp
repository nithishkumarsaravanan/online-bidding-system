<html>
<head><title>Add Product</title></head>
<body>
<h2>Add Product</h2>
<form action="AddProductServlet" method="post">
  Name: <input type="text" name="name" required/><br/>
  Base Price: <input type="number" step="0.01" name="basePrice" required/><br/>
  <input type="submit" value="Add Product"/>
</form>
<p><a href="viewProducts.jsp">View Products</a></p>
</body>
</html>
