package ast.type;

public class Char implements Type{
    private static Char instance;
    private Char(){

    }

    public Char getInstance(){
        if(instance==null){
            instance = new Char();
        }
        return instance;
    }
}
