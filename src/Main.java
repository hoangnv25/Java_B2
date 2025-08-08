import java.io.FileNotFoundException;
import java.util.ArrayList;

public class Main
{
    public static void main(String[] args) throws FileNotFoundException
    {
        Manager quanLy = new Manager();
        Admin ad = new Admin();
        Guest guest = new Guest();
        ArrayList<Book> listBook = new ArrayList<>();

        quanLy.khoiTao(listBook);
        while(quanLy.login())
        {
            System.out.println("Đăng nhập thành công");
            ad.adminStart(listBook);
        }

        System.out.println("Chào mừng khách");
        guest.Start(listBook, "Thoát.");
    }
}