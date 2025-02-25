package ast.type;

public class Int implements Type{
    private static Int instance;
    private Int(){

    }

    public Int getInstance(){
        if(instance==null){
            instance = new Int();
        }
        return instance;
    }
}
