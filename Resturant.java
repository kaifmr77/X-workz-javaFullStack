class Resturant{
    public static void main(String[] res){
	   String name = "Udupi Resturant";
	   String owner = "vinod";
	   String address = "Majestic";
	   String branches[] = {"Majestic","jayanagar","jp nagar","rajajinagar","malleshwaram"};
	   String managers[] = {"kaif","vinod","anirudh","sulaim","affan"};
	   
		System.out.println("Name of Resturant:"+name);
		System.out.println("owner name:"+owner);
		System.out.println("Address:"+address);
		
		System.out.println("the number of branches is:"+branches.length);
		
		for(String branchName:branches){
		System.out.println(branchName);
		}
		
		System.out.println("the number of managers is: "+managers.length);
		
		for(String managerName:managers){
		System.out.println(managerName);
		}
	}
}