import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Admin extends Guest {
    Scanner cin = new Scanner(System.in);

    public void adminStart(ArrayList<Book> listBook)
    {
        while(true)
        {
            System.out.println("---------------------------------------");
            System.out.println("Vui lòng chọn 1 trong 5 thao tác:");
            System.out.println("0. Đăng xuất.");
            System.out.println("1. Thêm sách.");
            System.out.println("2. Xóa sách.");
            System.out.println("3. Sửa sách.");
            System.out.println("4. Chức năng khác.");

            int a = cin.nextInt();
            cin.nextLine();
            if(a == 0)  break;
            else if(a == 1)  add(listBook);
            else if(a == 2)  delete(listBook);
            else if(a == 3)  edit(listBook);
            else if(a == 4)  Start(listBook, "Trở về.");
        }
    }
    private void add(ArrayList<Book> listBook)
    {
        System.out.println("Thêm sách---------------------------------------");
        Book book = new Book();
        System.out.printf("Tiêu đề: ");
        book.setTitle(cin.nextLine());
        System.out.printf("Tác giả: ");
        book.setAuthor(cin.nextLine());
        System.out.printf("Thể loại: ");
        book.setTheme(cin.nextLine());
        System.out.printf("Ngày xuất bản: ");
        book.setDate(cin.nextLine());

        listBook.add(book);
        try
        {
            FileWriter fw = new FileWriter("src/Data.txt", true); // true để ghi tiếp
            fw.write( book.getTitle() + "\n");
            fw.write( book.getAuthor() + "\n");
            fw.write( book.getTheme() + "\n");
            fw.write( book.getDate() + "\n");
            fw.close();
            System.out.println("Đã thêm sách thành công.");
        }
        catch (IOException e)
        {
            System.out.println("Lỗi khi ghi file: " + e.getMessage());
        }
    }


    private void delete(ArrayList<Book> listBook)
    {
        System.out.println("Xóa sách---------------------------------------");
        viewAll(listBook);
        System.out.println("Nhập 0 để trở về.");
        System.out.printf("Nhập STT một cuốn sách để xóa: ");
        int a = cin.nextInt();
        cin.nextLine();
        if(a == 0) return;
        if(a > listBook.size() || a < 1)
        {
            System.out.println("Không tồn tại!");
            return;
        }

        listBook.remove(a - 1);
        System.out.println("Xóa thành công cuốn sách thứ " + a);
        update_file(listBook);
        return;
    }

    private void edit(ArrayList<Book> listBook)
    {
        System.out.println("Sửa sách---------------------------------------");
        viewAll(listBook);
        System.out.println("Nhập 0 để trở về.");
        System.out.printf("Nhập STT một cuốn sách cần sửa: ");
        int a = cin.nextInt();
        cin.nextLine();
        if(a == 0) return;
        if(a > listBook.size() || a < 1)
        {
            System.out.println("Không tồn tại!");
            return;
        }

        Book book = listBook.get(a - 1);

        System.out.println("Bỏ trống nếu muốn giữ nguyên giá trị cũ.");
        System.out.printf("Sửa Tiêu đề \"%s\" thành: ", book.getTitle());
        String newTitle = cin.nextLine();
        if(!newTitle.isEmpty()) book.setTitle(newTitle);

        System.out.printf("Sửa Tác giả \"%s\" thành: ", book.getAuthor());
        String newAuthor = cin.nextLine();
        if(!newAuthor.isEmpty()) book.setAuthor(newAuthor);

        System.out.printf("Sửa Thể loại \"%s\" thành: ", book.getTheme());
        String newTheme = cin.nextLine();
        if(!newTheme.isEmpty()) book.setTheme(newTheme);

        System.out.printf("Sửa Ngày xuất bản \"%s\" thành: ", book.getDate());
        String newDate = cin.nextLine();
        if(!newDate.isEmpty()) book.setDate(newDate);

        update_file(listBook);
        System.out.println("Đã sửa thông tin sách thành công.");
    }

    private void update_file(ArrayList<Book> listBook)
    {
        try
        {
            FileWriter fw = new FileWriter("src/Data.txt", false);

            for (Book x : listBook)
            {
                fw.write(x.getTitle() + "\n");
                fw.write(x.getAuthor() + "\n");
                fw.write(x.getTheme() + "\n");
                fw.write(x.getDate() + "\n");
            }
            fw.close();
        }
        catch (IOException e)
        {
            System.out.println("Lỗi khi ghi file: " + e.getMessage());
        }
    }
}
