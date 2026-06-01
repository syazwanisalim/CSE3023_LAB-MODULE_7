<%-- 
    Document   : viewSubject
    Created on : 19 May 2026, 3:44:39?pm
    Author     : USER
--%>

<%@page import="com.lab.bean.*, com.lab.dao.*, java.util.*"%>
<%
    StudentBean user = (StudentBean) session.getAttribute("loggedUser");
    if(user == null) { response.sendRedirect("../login.html"); return; }
    SubjectDAO dao = new SubjectDAO();
    List<SubjectBean> subjects = dao.getSubjectsByMatric(user.getMatricNo());
%>
<html>
<body>
    <h2>Your Subjects</h2>
    <table border="1">
        <tr><th>Code</th><th>Name</th><th>Action</th></tr>
        <% for(SubjectBean sb : subjects) { %>
        <tr>
            <td><%= sb.getSubjectCode() %></td>
            <td><%= sb.getSubjectName() %></td>
            <td><a href="../SubjectServlet?action=delete&id=<%= sb.getId() %>">Delete</a></td>
        </tr>
        <% } %>
    </table>
    <br><a href="registerSubject.jsp">Add New Subject</a> | <a href="../dashboard.jsp">Back to Dashboard</a>
</body>
</html>