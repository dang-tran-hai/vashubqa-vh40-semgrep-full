import javax.servlet.http.{HttpServletRequest, HttpServletRequestWrapper}

class XssFilter(request: HttpServletRequest) extends HttpServletRequestWrapper(request) {
  def stripXSS(value: String): String = {
    value.replaceAll("<", "")
  }
}
