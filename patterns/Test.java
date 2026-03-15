package patterns;

class ConstructorsTest
{
    public static void main(String[] args)
    {
        Demo u = new Demo();
        Demo u1 = new Demo(1);
        V v = new V();
        V v1 = new V(1);
        T t = new T();
        T t1 = new T(1);
    }
}
class Demo {
    V v = new V();

    Demo() 
    { 
     System.out.print("U"); 
    }

    Demo(int i) 
    {
     System.out.print("u");
    }
}

class V
{
    V() 
    {
     System.out.print("V");
    }

    V(int i)
    {
     System.out.print("v"); 
    }
}

class T extends V 
{
    T() 
    {
     System.out.print("T"); 
    }

    T(int i) 
    {
     System.out.print("t"); 
    }
}

