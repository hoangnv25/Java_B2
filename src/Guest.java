import java.util.ArrayList;
import java.util.Scanner;

public class Guest {
    Scanner cin = new Scanner(System.in);

    public void Start(ArrayList<Book> listBook, String out)
    {
        while(true)
        {
            System.out.println("---------------------------------------");
            System.out.println("Vui lòng chọn 1 trong 2 thao tác:");
            System.out.println("0. " + out);
            System.out.println("1. Tìm kiếm sách theo từ khóa.");
            System.out.println("2. Xem danh sách sách.");

            int a = cin.nextInt();
            cin.nextLine();
            if(a == 0)  break;
            else if(a == 1)  Search(listBook);
            else if(a == 2)  viewAll(listBook);
        }
    }
    private void Search(ArrayList<Book> listBook)
    {
        System.out.println("--------------------------------------------------------------------------------------");
        System.out.printf("Nhập từ khóa tìm kiếm: ");
        String S = cin.nextLine();

        ArrayList<Book> listBookSearch = new ArrayList<>();
        for(Book x : listBook)
        {
            String sum = x.getTitle() + " " + x.getAuthor() + " " + x.getTheme() + " " + x.getDate();
            if(sum.contains(S))
                listBookSearch.add(x);
        }
        viewAll(listBookSearch);
    }

    protected void viewAll(ArrayList<Book> listBook)
    {
        System.out.printf("%-5s %-30s %-20s %-15s %-10s\n", "No.", "Title", "Author", "Theme", "Date");
        System.out.println("--------------------------------------------------------------------------------------");

        int i = 1;
        for (Book x : listBook)
        {
            System.out.printf("%-5d %-30s %-20s %-15s %-10s\n",
                i++,
                x.getTitle(),
                x.getAuthor(),
                x.getTheme(),
                x.getDate());
        }
    }
}
