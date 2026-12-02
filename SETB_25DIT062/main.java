public class main
{
    public static void main(String[] args)
    {
        Item a=new Item("Sushi",400);

        a.pizza(300);
        a.pasta(250);
        a.soup(150);
        a.display();
    }
}
try{
} catch(Exception e){
    System.out.println(e.getMessage());
} finally {
}

class MyException extends Exception{
    MyException(String msg){super(msg);}
}
void method() throws MyException{
    throw new MyException("error");
}


lass Parent {
    void show() { }
}
class Child extends Parent {
    @Override
    void show() { super.show(); }
}

// ========== 9. ABSTRACT CLASS ==========
abstract class Shape {
    abstract void draw();
}

// ========== 10. INTERFACE ==========
interface Printable {
    void print();
}
class Page implements Printable {
    public void print() { }
}
