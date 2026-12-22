public class UserDirectory
{
    public object Find(string filter)
    {
        return new System.DirectoryServices.DirectorySearcher(filter);
    }
}
