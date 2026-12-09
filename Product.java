package assign3;

public class Product {
	int productid;
	String productname;
	int productprice;
	
	Product(){
		productid = 0;
		productname = null;
		productprice = 0;
	}
	
	Product(int id, String name){
		productid = id;
		productname = name;
		productprice = 0;
		
	}
	
	Product(int id, String name, int price){
		productid = id;
		productname = name;
		productprice = price;
				
	}
	
	void display() {
		System.out.println("id: " + productid);
		System.out.println("name: " + productname);
		System.out.println("price: " + productprice);
		System.out.println("-------------------------");
		
	}
	
	
	public static void main(String[] args) {
		Product obj1 = new Product();
		Product obj2 = new Product(101,"mouse");
		Product obj3 = new Product(102,"keyboard",2500);
		
		obj1.display();
		obj2.display();
		obj3.display();
		
	}

}