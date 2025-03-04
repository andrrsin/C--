package ast.type;

public class Array implements Type{
    private Type type;
    private int size;
    public Array(Type type, int size){
        this.size=size;
        this.type=type;
    }

    public String toString(){
        String aux = "Array: ";
        aux+= type.toString() + "[" + size + "]";
        return aux;
    }
}
