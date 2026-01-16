public class Main {
    public static void main(String[] args) {
        // วันนี้คือ 16 มกราคม 2026
        User john = new User("John", 1990, 1, 16);
        Admin nicolas = new Admin("Nicolas", 1964, 1, 16);

        System.out.println("--- Birthday Test ---");
        john.displayHappyBirthday();
        nicolas.displayHappyBirthday();

        System.out.println("\n--- Admin Info Test ---");
        // เพิ่มตามที่โจทย์สั่ง
        nicolas.displayInfo(true);
        System.out.println("--------------------");
        nicolas.displayInfo(false);
    }
}