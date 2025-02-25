package ast.type;

public class Void implements Type{
    private static Void instance;
    private Void(){

    }

    public Void getInstance(){
        if(instance==null){
            instance = new Void();
        }
        return instance;
    }
}
