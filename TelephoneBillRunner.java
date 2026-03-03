class TelephoneBillRunner{
       
	   public static void main(String[] bill){
		   // className refrenceVariable = new className(constructor)
		   // className refrenceVariable = new constructor ---> OBJECT creation-+++++++++++++++++++++++*
		   
		   
		   //one obeject(bill)
	         TelephoneBill telePhoneBill = new TelephoneBill();
			 
			    telePhoneBill.billId = 1;
				telePhoneBill.billAmount = 588.00;
	            telePhoneBill.billInvoiceNo = "cccc11";
	            telePhoneBill.billIssueDate= "02/08";
	            telePhoneBill.billDueDate= "02/09";
	            telePhoneBill.isBillOverDue=false;
	            telePhoneBill.isLatestBill=true;
	            telePhoneBill.isFinalBill=false;
				
			 System.out.println("BILL Id: "+telePhoneBill.billId );
			 System.out.println("AMOUNT: "+telePhoneBill.billAmount);
			 System.out.println("INVOICE NO: "+telePhoneBill.billInvoiceNo);
			  System.out.println("ISSUE DATE : "  +telePhoneBill.billIssueDate);
			   System.out.println("DUE DATE: "+ telePhoneBill.billDueDate);
			    System.out.println("IS BILL OVER DUE"+ telePhoneBill.isBillOverDue);
				 System.out.println("IS LATEST BILL"+ telePhoneBill.isLatestBil);
				  System.out.println("IS IT Final Bill:"+ telePhoneBill.isFinalBill);
	   
	   
	   }



}