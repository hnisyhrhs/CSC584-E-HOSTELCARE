<%@ page contentType="text/html;charset=UTF-8" import="java.util.*" %>
<%-- VIEW: dashboard. Data datang dari AdminDbServlet. --%>
<%@ include file="header.jspf" %>
<%
  List<String[]> status = (List<String[]>) request.getAttribute("status");
  List<String[]> tech = (List<String[]>) request.getAttribute("tech");
  String[][] charts = {{"block", "Average Resolution Time per Block", " hours"},
                       {"category", "Volume of Tickets by Category", " tickets"}};
%>
<%-- Kad jumlah tiket ikut status. --%>
<section class="summary">
  <% for (String name : new String[]{"Pending", "In Progress", "Resolved"}) {
       String total = "0";
       for (String[] r : status) if (name.equals(r[0])) total = r[1]; %>
    <div class="card"><span class="number"><%= total %></span><%= name %></div>
  <% } %>
</section>
<%-- Bar chart: lebar bar = nilai / nilai paling besar x 100. --%>
<% for (String[] c : charts) {
     List<String[]> data = (List<String[]>) request.getAttribute(c[0]);
     double max = 1;
     for (String[] r : data) if (r[1] != null) max = Math.max(max, Double.parseDouble(r[1])); %>
<section class="box">
  <h2><%= c[1] %></h2>
  <table>
    <% for (String[] r : data) { double v = r[1] == null ? 0 : Double.parseDouble(r[1]); %>
      <tr>
        <td width="160"><%= h(r[0]) %></td>
        <td><div class="bar" style="width:<%= Math.round(v * 100 / max) %>%"></div></td>
        <td width="100"><%= Math.round(v * 10) / 10.0 %><%= c[2] %></td>
      </tr>
    <% } %>
  </table>
</section>
<% } %>
<section class="box">
  <h2>Technician Performance</h2>
  <table>
    <tr><th>Technician</th><th>Tickets Resolved</th><th>Average Hours</th></tr>
    <% for (String[] r : tech) { %>
      <tr><td><%= h(r[0]) %></td><td><%= r[1] %></td>
          <td><%= r[2] == null ? "-" : String.format("%.1f", Double.parseDouble(r[2])) %></td></tr>
    <% } %>
  </table>
</section>
</main></div></div>
</body>
</html>
