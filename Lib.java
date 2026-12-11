import java.util.Scanner;
class Lib{
	public static void main(String[]args){
		
		int BookID[] = new int[100];
		String Title[] = new String[100];
		String Author[] = new String[100];
		int no_copies[] = new int[100];

		int i = 0;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("1.Add Book\n2.Issue\n3.Return\n4.Search\n5.Display\n6.EXIT");

		while(true)
		{
			System.out.print("\nChoose an option (1 - 6) : ");
			int ch = sc.nextInt();
			switch(ch)
		{
			case 1:
				System.out.println("Add Book Details");
				
				System.out.print("Enter Book ID : ");
				BookID[i] = sc.nextInt();
				sc.nextLine();
				
				System.out.print("Enter Book's Title : ");
				Title[i] = sc.next();
				
				System.out.print("Enter Author : ");
				Author[i] = sc.next();
				
				System.out.print("Enter no.of copies available : ");
				no_copies[i] = sc.nextInt();
				
				System.out.println("Book details added successfully!");
				i++;
				break;
				
			case 2:
				System.out.println("Issue");
				System.out.print("Enter the Book ID that you want to issue : ");
				int bId = sc.nextInt();
				boolean flag = false;
				
				for(int j=0;j<i;j++)
				{
					if(bId == BookID[j] && no_copies[j]>0)
				{
					no_copies[j]--;
					System.out.println("Book Issued Successully\nKindly return the book after 14 days.");
					flag = true;
					break;
				}
				
				}
				if(!flag)
					System.out.println("Book NOT available.");
				
				break;
			case 3:
				System.out.println("Return");
				System.out.print("Enter the Book ID that you want to return : ");
				int bID = sc.nextInt();
				
				for(int j=0;j<i;j++)
				{
					if(bID == BookID[j])
					{no_copies[j]++;
					break;}
				}
				System.out.println("Book Returned Successfully.");
				
				break;
			case 4:
				System.out.println("Search");
				System.out.print("Enter the Book ID that you want to search : ");
				int bookID = sc.nextInt();
				boolean f = false;
				
				for(int j=0;j<i;j++)
				{
					if(bookID==BookID[j])
				{
					System.out.println("Book ID : "+BookID[j]);
					System.out.println("Book Title : "+Title[j]);
					System.out.println("Author : "+Author[j]);
					System.out.println("Available Copies : "+no_copies[j]);
					
					f = true;
				}
				}
				if(!f)
					System.out.println("Book NOT found.");
				break;
			case 5:
				for(int j=0;j<i;j++)
				{
					System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
					System.out.println("Book ID : "+BookID[j]);
					System.out.println("Book Title : "+Title[j]);
					System.out.println("Author : "+Author[j]);
					System.out.println("Available Copies : "+no_copies[j]);
				}
				break;
			case 6:
				System.exit(0);
			default:
				System.out.println("OOPS!! Invalid Choice");	
		}	
		}
		
	}
}