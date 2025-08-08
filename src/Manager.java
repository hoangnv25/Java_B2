import java.io.FileNotFoundException;
import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Manager
{
    Scanner cin = new Scanner(System.in);

    public void khoiTao(ArrayList<Book> listBook) throws FileNotFoundException
    {
        File file_name = new File("src/Data.txt");
        Scanner cin_file = new Scanner(file_name);

        while (cin_file.hasNextLine())
        {
            Book book = new Book();
            book.setTitle(cin_file.nextLine());
            book.setAuthor(cin_file.nextLine());
            book.setTheme(cin_file.nextLine());
            book.setDate(cin_file.nextLine());
            listBook.add(book);
        }
        cin_file.close();
    }

    public boolean login()
    {
        System.out.printf("Đăng nhập với tư cách là:\n1. Admin\n2. Khách\n");
        int a;
        a =  cin.nextInt();
        cin.nextLine();
        if(a == 1)
        {
            System.out.printf("Tên đăng nhập: ");
            String userName = cin.nextLine();
            System.out.printf("Mật khẩu: ");
            String password = cin.nextLine();

            if(password.equals("admin") && userName.equals("admin"))
            {
                System.out.println("Đúng");
                return true;
            }
            else
            {
                System.out.println("Sai");
                login();
            }
        }
        else if(a == 2)
        {
            return false;
        }
        else
        {
            System.out.println("Vui lòng chỉ nhập \"1\" hoặc \"2\"");
            login();
        }
        return true;
    }
}
