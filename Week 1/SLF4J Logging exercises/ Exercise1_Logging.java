class Exercise1_Logging {
    public static void main(String[] args) {

        String message = "Application Started";

        System.out.println("[INFO] " + message);
        System.out.println("[WARN] Low Memory");
        System.out.println("[ERROR] File Not Found");
    }
}
