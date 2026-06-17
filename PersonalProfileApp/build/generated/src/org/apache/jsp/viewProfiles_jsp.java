package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class viewProfiles_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("    <title>All Profiles</title>\n");
      out.write("\n");
      out.write("    \n");
      out.write("    <link rel=\"stylesheet\" href=\"style.css\">\n");
      out.write("<style>\n");
      out.write("\n");
      out.write(".container {\n");
      out.write("    width: 60%;\n");
      out.write("    margin: auto;\n");
      out.write("    background: rgba(255,255,255,0.9);\n");
      out.write("    padding: 25px;\n");
      out.write("    border-radius: 15px;\n");
      out.write("    text-align: center;\n");
      out.write("}\n");
      out.write("\n");
      out.write("table {\n");
      out.write("    width: 100%;\n");
      out.write("    margin: 20px auto;\n");
      out.write("    border-collapse: collapse;\n");
      out.write("    table-layout: fixed; \n");
      out.write("    background: white;\n");
      out.write("}\n");
      out.write("\n");
      out.write("table, th, td {\n");
      out.write("    border: 1px solid #333;\n");
      out.write("}\n");
      out.write("\n");
      out.write("th {\n");
      out.write("    background: #e6e6e6;\n");
      out.write("    font-weight: bold;\n");
      out.write("}\n");
      out.write("\n");
      out.write("th, td {\n");
      out.write("    padding: 8px;\n");
      out.write("    font-size: 14px;\n");
      out.write("    text-align: center;\n");
      out.write("    word-wrap: break-word; \n");
      out.write("}\n");
      out.write("\n");
      out.write("td a {\n");
      out.write("    display: block;\n");
      out.write("    margin: 3px;\n");
      out.write("    font-size: 13px;\n");
      out.write("    color: purple;\n");
      out.write("    text-decoration: underline;\n");
      out.write("}\n");
      out.write("\n");
      out.write("td a:hover {\n");
      out.write("    color: darkblue;\n");
      out.write("}\n");
      out.write("\n");
      out.write("th:nth-child(1), td:nth-child(1) { width: 5%; }\n");
      out.write("th:nth-child(2), td:nth-child(2) { width: 20%; }\n");
      out.write("th:nth-child(3), td:nth-child(3) { width: 15%; }\n");
      out.write("th:nth-child(4), td:nth-child(4) { width: 10%; }\n");
      out.write("th:nth-child(5), td:nth-child(5) { width: 25%; }\n");
      out.write("th:nth-child(6), td:nth-child(6) { width: 15%; }\n");
      out.write("th:nth-child(7), td:nth-child(7) { width: 10%; }\n");
      out.write("\n");
      out.write("</style>\n");
      out.write("\n");
      out.write("</head>\n");
      out.write("\n");
      out.write("<body>\n");
      out.write("\n");
      out.write("<div class=\"container\">\n");
      out.write("\n");
      out.write("<h2>All Student Profiles</h2>\n");
      out.write("\n");
      out.write("<table>\n");
      out.write("\n");
      out.write("<tr>\n");
      out.write("    <th>ID</th>\n");
      out.write("    <th>Name</th>\n");
      out.write("    <th>Student ID</th>\n");
      out.write("    <th>Program</th>\n");
      out.write("    <th>Email</th>\n");
      out.write("    <th>Hobbies</th>\n");
      out.write("    <th>Action</th>\n");
      out.write("</tr>\n");
      out.write("\n");

try {

  
    Class.forName("org.apache.derby.jdbc.ClientDriver");

    Connection con = DriverManager.getConnection(
        "jdbc:derby://localhost:1527/student_profiles",
        "APP",
        "APP"
    );

    Statement stmt = con.createStatement();

   
    ResultSet rs = stmt.executeQuery("SELECT * FROM PROFILES");

    while(rs.next()) {

      out.write("\n");
      out.write("\n");
      out.write("<tr>\n");
      out.write("    <td>");
      out.print( rs.getInt("ID") );
      out.write("</td>\n");
      out.write("    <td>");
      out.print( rs.getString("NAME") );
      out.write("</td>\n");
      out.write("    <td>");
      out.print( rs.getString("STUDENTID") );
      out.write("</td>\n");
      out.write("    <td>");
      out.print( rs.getString("PROGRAM") );
      out.write("</td>\n");
      out.write("    <td>");
      out.print( rs.getString("EMAIL") );
      out.write("</td>\n");
      out.write("    <td>");
      out.print( rs.getString("HOBBIES") );
      out.write("</td>\n");
      out.write("    \n");
      out.write("    \n");
      out.write("    <td>\n");
      out.write("        <a href=\"DeleteServlet?id=");
      out.print( rs.getInt("ID") );
      out.write("\">Delete</a>\n");
      out.write("        <a href=\"editProfile.jsp?id=");
      out.print( rs.getInt("ID") );
      out.write("\">Edit</a>\n");
      out.write("    </td>\n");
      out.write("\n");
      out.write("\n");
      out.write("    </tr>\n");
      out.write("\n");

    }

    con.close();

} catch(Exception e){
    out.println("<p style='color:red'>" + e + "</p>");
}

      out.write("\n");
      out.write("\n");
      out.write("</table>\n");
      out.write("\n");
      out.write("<br>\n");
      out.write("        \n");
      out.write("        <button type=\"button\" onclick=\"window.location.href='index.html'\">\n");
      out.write("            Back To Form\n");
      out.write("        </button>\n");
      out.write("\n");
      out.write("</div>\n");
      out.write("\n");
      out.write("</body>\n");
      out.write("</html>");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
