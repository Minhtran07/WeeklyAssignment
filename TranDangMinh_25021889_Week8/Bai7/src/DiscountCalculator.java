// ============================================================
// BÀI 7: THE DISCOUNT INSPECTOR
// ============================================================
// Lớp chứa hàm cần test
public class DiscountCalculator {

    /**
     * Tính tỷ lệ chiết khấu dựa trên giá và loại thành viên.
     *
     * @param price      Giá sản phẩm (phải >= 0)
     * @param memberType "GUEST", "MEMBER", "VIP"
     * @return tỷ lệ chiết khấu (0.0 – 0.20)
     * @throws IllegalArgumentException nếu price < 0 hoặc memberType không hợp lệ
     */
    public static double calculateDiscount(double price, String memberType) {
        if (price < 0) {
            throw new IllegalArgumentException("price must be >= 0");
        }
        switch (memberType) {
            case "GUEST":
                return 0.0;
            case "MEMBER":
                return price < 100 ? 0.05 : 0.10;
            case "VIP":
                return price < 100 ? 0.15 : 0.20;
            default:
                throw new IllegalArgumentException("Unknown memberType: " + memberType);
        }
    }
}
