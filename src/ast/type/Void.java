package ast.type;

public class Void implements Type{
    private static Void instance;
    private Void(){

    }

    public static Void getInstance(){
        if(instance==null){
            instance = new Void();
        }
        return instance;
    }

    public String toString(){
        String aux = "Void Type";
        return aux;
    }
}
