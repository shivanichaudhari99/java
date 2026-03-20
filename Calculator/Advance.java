class Math
{
    public void add(int a, int b){
        System.out.println(a + b);
    }
}

class Calc extends Math
{
    public void multiply(int a, int b){
        System.out.println(a*b);
        
    }
}
class Advance
 {
    public static void main(String[] args) 
    {   
       Calc obj2 = new Calc();
       obj2.add(5, 10);
       obj2.multiply(5, 10);
    }
}