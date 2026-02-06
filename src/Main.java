public class Main {

    public static void main(String[] args) throws Exception {

        User user = new User(
                "EMP-002",
                "Mphumeleli Sithembele Ngema"
        );

        QrService qrService = new QrService();
        qrService.generateQrWithName(user);

        System.out.println("QR code generated successfully.");
    }
}
