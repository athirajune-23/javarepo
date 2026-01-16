package inheritance;

public class Cat extends Animal 
{
	int price=211;
	void eat()
	{
		System.out.println("cat starts eat");
	}
	public static void main(String[]args) 
	{
		Cat c=new Cat();
		System.out.println(c.price);
		c.sound();
		c.eat();
		System.out.println(c.type);
	}

}
