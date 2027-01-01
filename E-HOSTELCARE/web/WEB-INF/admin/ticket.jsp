<%@ page contentType="text/html;charset=UTF-8" import="java.util.*,com.ehostelcare.model.*" %>
<%-- VIEW: papar tiket sahaja, tiada SQL. Data datang dari AdminTktServlet. --%>
<%@ include file="header.jspf" %>
<%
  List<Ticket> tickets = (List<Ticket>) request.getAttribute("tickets");
  String[][] filters = {
    {"status", "Pending", "In Progress", "Resolved"},
    {"category", "Electrical", "Plumbing", "Furniture", "Door & Lock", "Other"},
    {"block", "Block A", "Block B", "Block C"}
  };
%>
<%-- Form filter guna GET. --%>
<section class="box">
  <h2>Filter Tickets</h2>
  <form class="filters" action="AdminTktServlet" method="get">
    <% for (String[] f : filters) { %>
      <label><%= f[0] %><br>
        <select name="<%= f[0] %>">
          <option value="">All</option>
          <% for (int i = 1; i < f.length; i++) { %>
            <option <%= f[i].equals(request.getParameter(f[0])) ? "selected" : "" %>><%= h(f[i]) %></option>
          <% } %>
        </select>
      </label>
    <% } %>
    <button class="button" type="submit">Apply filter</button>
    <a class="button button-light" href="AdminTktServlet">Reset</a>
  </form>
</section>
<section class="box" style="overflow-x:auto">
  <h2>All Tickets</h2>
  <table>
    <tr><th>ID</th><th>Student</th><th>Category</th><th>Priority</th><th>Department</th><th>Location</th>
        <th>Description</th><th>Technician</th><th>Status</th><th>Delete</th></tr>
    <%-- Loop: satu row untuk satu tiket. Admin tengok dan delete sahaja. --%>
    <% for (Ticket t : tickets) { %>
    <tr>
      <td>#<%= t.getComplaintID() %></td>
      <td><%= h(t.getStudent()) %></td>
      <td><%= h(t.getCategory()) %></td>
      <td><span class="<%= h(t.getPriority()).toLowerCase() %>"><%= h(t.getPriority()) %></span></td>
      <td><%= h(t.getDepartment()) %></td>
      <td><%= h(t.getLocation()) %></td>
      <td><%= h(t.getDescription()) %></td>
      <td><%= t.getTechnician() == null ? "Not assigned" : h(t.getTechnician()) %></td>
      <td><%= h(t.getStatus()) %></td>
      <td>
        <form action="AdminTktServlet" method="post" onsubmit="return confirm('Delete this ticket?')">
          <input type="hidden" name="id" value="<%= t.getComplaintID() %>">
          <button class="button button-red" type="submit">Delete</button>
        </form>
      </td>
    </tr>
    <% } %>
  </table>
  <% if (tickets.isEmpty()) { %><p>No tickets found.</p><% } %>
</section>
</main></div></div>
</body>
</html>
