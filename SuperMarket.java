class SuperMarket{
   public static void main(String[] supermarket){
        
		String fruits[] = {
		         "Apple","Bannana","Orange","Pineapple","Grapes",
				 "avacado","watermelon","muskmelon","Mosambi","lemon",
				 "Litchi","strawberry","blueberry","Mulberry","Cherry",
				 "peach","plum","parsimon","woodApple","CusturdApple",
				 "green apple","Kiwi","fig","papaya","mango"
		  };
		  
		String snacks[] = {
         "Chips", "Nachos", "Popcorn", "KurKure", "Mixture",
         "Murukku", "Samosa", "Kachori", "Peanuts", "Roasted Chana",
         "French Fries", "Spring Roll", "Biscuits", "Cookies",
         "Crackers", "Chikki", "Namkeen", "Corn Puffs",
         "Veg Puffs", "Cheese Balls"
      };  
        String vegitables[] = {
		         "potato","tomato","onion","carrot","beans",
				 "Sweet potato","brookly","spinach","chilli",
				 "cabbage","ladies finger","chikpeas","bringle",
				 "radish","ginger","garlic","cucumber","beetroot"
				 };
				 
		String stationeries[] = {
         "Pen", "Pencil", "Eraser", "Sharpener", "Notebook",
         "Diary", "Marker", "Highlighter", "Scale", "Compass",
         "Stapler", "Staple Pins", "Glue", "Paper Clips",
         "White Board", "Sketch Pen", "Chart Paper", "File",
         "Envelope", "Calculator"
      };		 
	  
        String dairyProducts[] = {
         "Milk", "Curd", "Butter", "Cheese", "Paneer",
         "Ghee", "Cream", "Flavoured Milk", "Buttermilk", "Lassi",
         "Ice Cream", "Milk Powder", "Condensed Milk", "Sour Cream",
         "Yogurt", "Whey", "Custard", "Khoya", "Cheddar", "Mozzarella"
      };

      String bakeryItems[] = {
         "Bread", "Brown Bread", "Buns", "Pav", "Croissant",
         "Cake", "Pastry", "Cookies", "Biscuits", "Donut",
         "Muffin", "Toast", "Rusk", "Garlic Bread", "Pizza Base",
         "Burger Bun", "Cup Cake", "Brownie", "Swiss Roll", "Pie"
      };

      String beverages[] = {
         "Tea", "Coffee", "Green Tea", "Black Tea", "Cold Coffee",
         "Soft Drink", "Energy Drink", "Fruit Juice", "Lemon Juice",
         "Milkshake", "Smoothie", "Soda", "Tonic Water", "Mocktail",
         "Iced Tea", "Hot Chocolate", "Buttermilk", "Lassi",
         "Coconut Water", "Flavoured Water"
      };

  

      String groceries[] = {
         "Rice", "Wheat Flour", "Maida", "Rava", "Poha",
         "Sugar", "Salt", "Jaggery", "Toor Dal", "Moong Dal",
         "Urad Dal", "Chana Dal", "Rajma", "Chickpeas", "Soya Beans",
         "Corn Flour", "Gram Flour", "Oats", "Vermicelli", "Pasta"
      };

      String spices[] = {
         "Turmeric", "Chilli Powder", "Coriander Powder", "Cumin",
         "Mustard Seeds", "Pepper", "Cloves", "Cardamom", "Cinnamon",
         "Bay Leaf", "Fennel", "Fenugreek", "Dry Ginger", "Star Anise",
         "Nutmeg", "Mace", "Kasuri Methi", "Sambar Powder",
         "Garam Masala", "Chat Masala"
      };

      String meatAndSeafood[] = {
         "Chicken", "Mutton", "Fish", "Prawns", "Crab",
         "Lobster", "Salmon", "Tuna", "Sardine", "Pomfret",
         "Eggs", "Chicken Sausage", "Mutton Mince", "Fish Fingers",
         "Chicken Nuggets", "Chicken Wings", "Turkey", "Duck",
         "Octopus", "Squid"
      };

      String frozenFoods[] = {
         "Frozen Peas", "Frozen Corn", "Frozen Fries", "Frozen Pizza",
         "Frozen Paratha", "Frozen Nuggets", "Frozen Momos",
         "Frozen Idli", "Frozen Dosa", "Frozen Vada",
         "Frozen Veggies", "Frozen Berries", "Frozen Chicken",
         "Frozen Fish", "Frozen Prawns", "Frozen Paneer",
         "Frozen Cheese", "Frozen Kulfi", "Frozen Ice Cream",
         "Frozen Desserts"
      };

      String personalCare[] = {
         "Soap", "Shampoo", "Conditioner", "Hair Oil", "Face Wash",
         "Face Cream", "Body Lotion", "Perfume", "Deodorant",
         "Toothpaste", "Toothbrush", "Mouthwash", "Shaving Cream",
         "Razor", "Sanitary Pads", "Tissues", "Hand Wash",
         "Hand Sanitizer", "Hair Gel", "Sunscreen"
      };

      String householdItems[] = {
         "Detergent Powder", "Detergent Liquid", "Dish Wash",
         "Floor Cleaner", "Phenyl", "Room Freshener", "Mosquito Repellent",
         "Toilet Cleaner", "Scrubber", "Sponge",
         "Garbage Bags", "Aluminium Foil", "Plastic Wrap",
         "Match Box", "Candles", "Broom", "Mop",
         "Dustpan", "Cleaning Cloth", "Bucket"
      };


      String babyCare[] = {
         "Baby Diapers", "Baby Wipes", "Baby Soap", "Baby Shampoo",
         "Baby Oil", "Baby Powder", "Baby Lotion", "Baby Cream",
         "Baby Food", "Feeding Bottle", "Teether", "Baby Towel",
         "Baby Clothes", "Baby Blanket", "Baby Pillow",
         "Baby Bib", "Baby Spoon", "Baby Plate", "Baby Socks",
         "Baby Shoes"
      };

      String petCare[] = {
         "Dog Food", "Cat Food", "Bird Food", "Fish Food",
         "Pet Shampoo", "Pet Soap", "Pet Collar", "Pet Leash",
         "Pet Toy", "Pet Bed", "Pet Bowl", "Pet Treats",
         "Pet Vitamins", "Pet Grooming Kit", "Pet Litter",
         "Pet Cage", "Pet Carrier", "Pet Training Pads",
         "Pet Brush", "Pet Nail Cutter"
      };

      String electronics[] = {
         "Bulb", "LED Light", "Extension Cord", "Adapter", "USB Cable",
         "Power Bank", "Headphones", "Earphones", "Bluetooth Speaker",
         "Electric Kettle", "Mixer Grinder", "Induction Stove",
         "Iron Box", "Table Fan", "Charger", "Remote",
         "Batteries", "Torch", "Emergency Light", "Smart Plug"
      };

      String kitchenUtensils[] = {
         "Plate", "Bowl", "Spoon", "Fork", "Knife",
         "Pressure Cooker", "Frying Pan", "Kadai", "Tawa",
         "Saucepan", "Ladle", "Spatula", "Chopping Board",
         "Mixer Jar", "Grater", "Peeler", "Colander",
         "Water Bottle", "Lunch Box", "Thermos"
      };

      String clothing[] = {
         "Shirt", "T-Shirt", "Jeans", "Trouser", "Shorts",
         "Skirt", "Dress", "Kurta", "Pyjama", "Jacket",
         "Sweater", "Sweatshirt", "Saree", "Dupatta",
         "Scarf", "Cap", "Socks", "Innerwear",
         "Nightwear", "Raincoat"
      };

      String sweetsAndDesserts[] = {
         "Chocolate", "Ladoo", "Jalebi", "Gulab Jamun",
         "Rasgulla", "Barfi", "Halwa", "Kheer",
         "Ice Cream", "Kulfi", "Brownie", "Cake",
         "Pastry", "Donut", "Cupcake", "Peda",
         "Mysore Pak", "Soan Papdi", "Chikki",
         "Caramel"
      };
 
   
   }


}