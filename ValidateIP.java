public class ValidateIP {
    public static void main(String[] args) {

        String ip = "192.168.1.1";
        boolean isValid = true;

        String[] parts = ip.split("\\.");

        if (parts.length != 4) {
            isValid = false;
        } else {
            for (String part : parts) {
                int num = Integer.parseInt(part);
                if (num < 0 || num > 255) {
                    isValid = false;
                    break;
                }
            }
        }

        if (isValid)
            System.out.println("Valid IP Address");
        else
            System.out.println("Invalid IP Address");
    }
}
