import javax.servlet.http.HttpServletRequest;

public class SameRuleTwice {
    void greet(HttpServletRequest request) {
        String name = request.getParameter("name");
        String format = "Hello " + name + request.getParameter("title");
        String.format(format, "x");
    }
}
