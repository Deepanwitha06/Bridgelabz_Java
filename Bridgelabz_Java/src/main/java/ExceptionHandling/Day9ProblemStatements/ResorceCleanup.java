package ExceptionHandling.Day9ProblemStatements;

import java.util.Comparator;

class Connection{
    public void connect(){
        System.out.println("Connection established");
    }

    public void executeQuery(){
        System.out.println("Executing query....");
        throw new RuntimeException("Error which executing query");
    }

    public void close(){
        System.out.println("Connection closed");
    }
}

public class ResorceCleanup {
    public static void main(String[] args){
        Connection connection=new Connection();

        try{
            connection.connect();
            connection.executeQuery();
        }catch (RuntimeException e){
            System.out.println(e.getMessage());
        }finally{
            connection.close();
        }
    }
}
