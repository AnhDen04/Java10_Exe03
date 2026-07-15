public class Computer {

    public Computer() {
    }

    //Chỉ tính theo giá gốc
    public double calculatePrice(double basePrice) {
        System.out.println("[Using basePrice only]");
        return basePrice;
    }

    //Tính theo giá gốc + thuế
    public double calculatePrice(double basePrice, double tax) {
        System.out.println("[Using basePrice + tax]");
        return basePrice + (basePrice * tax / 100);
    }

    //Tính theo giá gốc + thuế - giảm giá
    public double calculatePrice(double basePrice, double tax, double discount) {
        System.out.println("[Using basePrice + tax + discount]");
        // Lưu ý: Để ra chính xác 1050.0 như kết quả mong muốn,
        // phần discount phải được tính dựa trên basePrice gốc.
        return basePrice + (basePrice * tax / 100) - (basePrice * discount / 100);
    }
}