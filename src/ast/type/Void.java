package ast.type;

import semantic.Visitor;

public class Void extends AbstractType implements Type{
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

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }

    @Override
    public int getNumberOfBytes() {
        return 0;
    }
}
