class Operation
{
	void add()
	{ 
	    int a=12,b=6, c=a+b;
        System.out.println("add:"+c);
	}
	void sub()
	{
	    int a=23,b=12, c=a-b;
        System.out.println("sub:"+c);
	}
}
class Method extends Operation
{
    void add()
	{ 
	    int a=54,b=12, c=a+b;
        System.out.println("add:"+c);
	}
	void sub()
	{
	    int a=45,b=15, c=a-b;
        System.out.println("sub:"+c);
    }
    void mult()
    {
       int a=7,b=5, c=a*b;
       System.out.println("multiply:"+c);
    }
	
}
class Math
{
	public static void main(String args[])
	{
	    Operation o=new Operation();
	    Method m=new Method();
	    Operation o1=new Method();
	    
	    o.add();
	    o.sub();
        m.add();
        m.sub();
        m.mult();
        o1.add();
        o1.sub();
	}   
}