package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class editProfile_jsp extends org.apache.jasper.runtime.HttpJspBase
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

      out.write('\n');
      out.write('\n');

String id = request.getParameter("id");

Connection con = null;
PreparedStatement ps = null;
ResultSet rs = null;

try {
    Class.forName("org.apache.derby.jdbc.ClientDriver");

    con = DriverManager.getConnection(
        "jdbc:derby://localhost:1527/student_profiles",
        "APP",
        "APP"
    );

    ps = con.prepareStatement("SELECT * FROM PROFILES WHERE ID=?");
    ps.setInt(1, Integer.parseInt(id));
    rs = ps.executeQuery();

    if(rs.next()){

      out.write("\n");
      out.write("\n");
      out.write("<h2>Edit Profile</h2>\n");
      out.write("\n");
      out.write("\n");
      out.write("UpdateServlet\n");
      out.write("\n");
      out.write("    <input type=\"hidden\" name=\"id\" value=\"");
      out.print( rs.getInt("ID") );
      out.write("\">\n");
      out.write("\n");
      out.write("    Name:\n");
      out.write("    <input type=\"text\" name=\"name\" value=\"");
      out.print( rs.getString("NAME") );
      out.write("\"><br>\n");
      out.write("\n");
      out.write("    Student ID:\n");
      out.write("    <input type=\"text\" name=\"studentId\" value=\"");
      out.print( rs.getString("STUDENTID") );
      out.write("\"><br>\n");
      out.write("\n");
      out.write("    Program:\n");
      out.write("    <input type=\"text\" name=\"program\" value=\"");
      out.print( rs.getString("PROGRAM") );
      out.write("\"><br>\n");
      out.write("\n");
      out.write("    Email:\n");
      out.write("    <input type=\"text\" name=\"email\" value=\"");
      out.print( rs.getString("EMAIL") );
      out.write("\"><br>\n");
      out.write("\n");
      out.write("    Hobbies:\n");
      out.write("    <input type=\"text\" name=\"hobbies\" value=\"");
      out.print( rs.getString("HOBBIES") );
      out.write("\"><br>\n");
      out.write("\n");
      out.write("    <button type=\"submit\">Update</button>\n");
      out.write("\n");
      out.write("</form>\n");
      out.write("\n");

    }

    con.close();

} catch(Exception e){
    out.println(e);
}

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
