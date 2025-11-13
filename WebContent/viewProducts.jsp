<%@ page import="java.util.*, com.obs.dao.ProductDAO, com.obs.model.Product" %>
<html>
<head><title>Products</title></head>
<body>
<h2>Available Products</h2>
<table border="1">
<tr><th>Name</th><th>Base Price</th><th>Highest Bid</th><th>Highest Bidder</th><th>Action</th></tr>
<%
    ProductDAO dao = new ProductDAO();
    List<Product> list = dao.getAllProducts();
    for(Product p : list){
%>
<tr>
  <td><%= p.getName() %></td>
  <td><%= p.getBasePrice() %></td>
  <td><%= p.getHighestBid() %></td>
  <td><%= p.getBidderName() == null ? "-" : p.getBidderName() %></td>
  <td>
    <form action="PlaceBidServlet" method="post" style="display:inline">
      <input type="hidden" name="productId" value="<%= p.getId() %>"/>
      Bid Amount: <input type="number" step="0.01" name="bidAmount" required/>
      Your Name: <input type="text" name="bidderName" required/>
      <input type="submit" value="Place Bid"/>
    </form>
  </td>
</tr>
<%
    }
%>
</table>
<p><a href="index.jsp">Home</a></p>
</body>
</html>
