import java.util.Scanner;
class Library{
	public static void main(String[]args){
		int BookID = 0;
		String Title = "";
		String Author = "";
		int no_copies = 0;
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("1.Add Book\n2.Issue\n3.Return\n4.Search\n5.Display\n6.EXIT");

		while(true)
		{
			System.out.println("\nChoose an option (1 - 6) : ");
			int ch = sc.nextInt();
			switch(ch)
		{
			case 1:
				System.out.println("Add Book Details");
				
				System.out.print("Enter Book ID : ");
				BookID = sc.nextInt();
				
				System.out.print("Enter Book's Title : ");
				Title = sc.next();
				
				System.out.print("Enter Author : ");
				Author = sc.next();
				
				System.out.print("Enter no.of copies available : ");
				no_copies = sc.nextInt();
				
				System.out.println("Book details added successfully!");
				break;
				
			case 2:
				System.out.println("Issue");
				System.out.print("Enter the Book ID that you want to issue : ");
				int bId = sc.nextInt();
				
				if(bId == BookID && no_copies>0)
				{
					no_copies--;
					System.out.println("Book Issued Successully\nKindly return the book after 14 days.");
				}
					
				else
					System.out.println("Book NOT available.");
				break;
			case 3:
				System.out.println("Return");
				System.out.print("Enter the Book ID that you want to return : ");
				int bID = sc.nextInt();
				
				if(bID == BookID && no_copies>0)
					no_copies++;
				
				System.out.println("Book Returned Successfully.");
				break;
			case 4:
				System.out.println("Search");
				System.out.print("Enter the Book ID that you want to search : ");
				int bookID = sc.nextInt();
				
				if(bookID==BookID)
				{
					System.out.println("Book ID : "+BookID);
					System.out.println("Book Title : "+Title);
					System.out.println("Author : "+Author);
					System.out.println("Available Copies : "+no_copies);
				}
				else
					System.out.println("Book NOT found.");
				break;
			case 5:
				System.out.println("Book ID : "+BookID);
				System.out.println("Book Title : "+Title);
				System.out.println("Author : "+Author);
				System.out.println("Available Copies : "+no_copies);
				break;
			case 6:
				System.exit(0);
			default:
				System.out.println("OOPS!! Invalid Choice");	
		}	
		}
		
	}
}