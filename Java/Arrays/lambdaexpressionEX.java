@FunctionalInterface 
interface A{
    void show(int i);
}

public class lambdaexpressionEX {
    public static void main(String[] args) {
        A obj = (int i) ->
        {
            System.out.println(i);
        };
        obj.show(1);
    }
}
