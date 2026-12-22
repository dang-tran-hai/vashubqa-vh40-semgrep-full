import java.nio.file.Path

class NoOwasp {
  def connect(url: String): java.sql.Connection = {
    java.sql.DriverManager.getConnection(url, "app", "QA-FAKE-ScalaPass-03")
  }

  def openToEveryone(path: Path): Unit = {
    java.nio.file.Files.setPosixFilePermissions(path, java.nio.file.attribute.PosixFilePermissions.fromString("rwxrwxrwx"))
  }

  def normalize(text: String): String = {
    java.text.Normalizer.normalize(text, java.text.Normalizer.Form.NFKC)
  }
}
