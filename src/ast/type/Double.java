package ast.type;

public class Double implements Type{
    private static Double instance;
    private Double(){

    }

    public Double getInstance(){
        if(instance==null){
            instance = new Double();
        }
        return instance;
    }
}
