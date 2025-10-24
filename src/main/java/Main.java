import org.apache.catalina.Context;
import org.apache.catalina.startup.Tomcat;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.XmlWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

public class Main {
    public static void main(String[] args) {
        try {
            // Create embedded Tomcat
            Tomcat tomcat = new Tomcat();
            tomcat.setPort(8080);
            tomcat.getConnector(); // initialize connector

            // Create Tomcat context (root context)
            Context context = tomcat.addContext("", System.getProperty("java.io.tmpdir"));

            // Initialize Spring WebApplicationContext
            WebApplicationContext webCtx = createWebApplicationContext();

            // Register DispatcherServlet
            DispatcherServlet dispatcher = new DispatcherServlet(webCtx);
            Tomcat.addServlet(context, "dispatcher", dispatcher).setLoadOnStartup(1);
            context.addServletMappingDecoded("/", "dispatcher");

            // Start server
            tomcat.start();
            System.out.println("✅ Server started at http://localhost:8080/");
            tomcat.getServer().await();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static WebApplicationContext createWebApplicationContext() {
        XmlWebApplicationContext appContext = new XmlWebApplicationContext();
        appContext.setConfigLocation("classpath:config/dispatcher-servlet.xml"); // point to your MVC config
        appContext.refresh();
        return appContext;
    }
}
