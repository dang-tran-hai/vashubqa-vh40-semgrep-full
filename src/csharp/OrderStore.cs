using System.Data.SqlClient;

public class OrderStore
{
    public SqlCommand Find(string id, SqlConnection connection)
    {
        string sql = "SELECT * FROM Orders WHERE Id = '" + id + "'";
        return new SqlCommand(sql, connection);
    }
}
