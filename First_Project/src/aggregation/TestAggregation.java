package aggregation;

public class TestAggregation {

	public static void main(String[] args) 
	{
		Address address =new Address("Trissur","kerala","india");
		
		Employee e =new Employee (1,"athira",address);
		
		Employee e1 =new Employee (2,"anna",address);
		
		Employee e2 =new Employee (3,"milan",address);
		
		Address address1 =new Address("chennai","tamilnadu","india");
		
		Employee e3 =new Employee (4,"nila",address1);
		
		Employee e4 =new Employee (5,"sinia",address1);
		
		e.display();
		e1.display();
		e2.display();
		e3.display();
		e4.display();
	}

}
