public class Main {
    public static void main(String[] args) {
        //1. Khởi tạo đối tượng
        Computer comp = new Computer();

        //2. Gọi phương thức và in kết quả đúng form đề bài yêu cầu
        double price1 = comp.calculatePrice(1000);
        System.out.println("Final Price = " + price1 + "\n");

        double price2 = comp.calculatePrice(1000, 10);
        System.out.println("Final Price = " + price2 + "\n");

        double price3 = comp.calculatePrice(1000, 10, 5);
        System.out.println("Final Price = " + price3);
    }
}