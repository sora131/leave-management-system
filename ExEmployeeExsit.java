public class ExEmployeeExsit extends Exception{
    public ExEmployeeExsit(){
        super();
    }

    public String getMessage(){
        return "Employee already exists!";
    }
}
