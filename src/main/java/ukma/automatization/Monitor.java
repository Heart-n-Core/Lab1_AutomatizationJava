package ukma.automatization;

import com.sun.management.OperatingSystemMXBean;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.lang.management.ManagementFactory;

@WebServlet(name = "monitorServlet", value = "/monitor")
public class Monitor extends HttpServlet {

    private record SystemData(String name, String architecture, int cpuCores, int cpuLoadPercent, int totalRamMB, int freeRamMB) {}

    private final OperatingSystemMXBean osBean = (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();

    private SystemData getSystemData() {
        return new SystemData(
                osBean.getName(),
                osBean.getArch(),
                osBean.getAvailableProcessors(),
                (int) (osBean.getCpuLoad() * 100),
                (int) (osBean.getTotalMemorySize() / (1024 * 1024)),
                (int) (osBean.getFreeMemorySize() / (1024 * 1024))
        );
    }

    public void init() {

    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");

        SystemData systemData = getSystemData();

        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h2> System Monitor </h2   >");

        out.println("""
        <div class="metric">
            <span class="label">OS Name:</span>
            <span class="value">""" + systemData.name() + "</span></div>");

        out.println("""
        <div class="metric">
            <span class="label">Architecture:</span>
            <span class="value">""" + systemData.architecture() + "</span></div>");

        out.println("""
        <div class="metric">
            <span class="label">CPU Cores:</span>
            <span class="value">""" + systemData.cpuCores() + "</span></div>");

        out.println("""
        <div class="metric">
            <span class="label">CPU Load:</span>
            <span class="value">""" + systemData.cpuLoadPercent() + "%</span></div>");

        out.println("""
        <div class="metric">
            <span class="label">Total RAM:</span>
            <span class="value">""" + systemData.totalRamMB() + " MB</span></div>");

        out.println("""
        <div class="metric">
            <span class="label">Free RAM:</span>
            <span class="value">""" + systemData.freeRamMB() + " MB</span></div>");

        out.println("<a href=\"author\">Back to author</a>");
        out.println("</body></html>");
    }

    public void destroy() {

    }

}