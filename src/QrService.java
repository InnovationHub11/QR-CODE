import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class QrService {

    public void generateQrWithName(User user) throws Exception {

        int qrSize = 300;
        int textHeight = 50;

        // Generate QR code
        BitMatrix matrix = new MultiFormatWriter()
                .encode(user.getId(), BarcodeFormat.QR_CODE, qrSize, qrSize);

        BufferedImage qrImage = new BufferedImage(qrSize, qrSize, BufferedImage.TYPE_INT_RGB);
        for (int x = 0; x < qrSize; x++) {
            for (int y = 0; y < qrSize; y++) {
                qrImage.setRGB(
                        x,
                        y,
                        matrix.get(x, y) ? Color.BLACK.getRGB() : Color.WHITE.getRGB()
                );
            }
        }

        // Combine QR code with space for name
        BufferedImage finalImage = new BufferedImage(qrSize, qrSize + textHeight, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = finalImage.createGraphics();
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, finalImage.getWidth(), finalImage.getHeight());
        g.drawImage(qrImage, 0, 0, null);

        // Draw initials + surname
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 18));

        String nameToDisplay = getInitialsAndSurname(user.getFullName());

        FontMetrics fm = g.getFontMetrics();
        int textWidth = fm.stringWidth(nameToDisplay);
        int x = (qrSize - textWidth) / 2;
        int y = qrSize + 30;

        g.drawString(nameToDisplay, x, y);
        g.dispose();

        // Save the final image
        ImageIO.write(finalImage, "PNG", new File("qr_" + user.getId() + "_named.png"));
    }

    // Helper method to convert full name to initials + surname
    private String getInitialsAndSurname(String fullName) {
        String[] parts = fullName.trim().split(" ");
        if (parts.length == 1) {
            return parts[0]; // Single name, just return it
        } else {
            StringBuilder initials = new StringBuilder();
            for (int i = 0; i < parts.length - 1; i++) {
                initials.append(parts[i].charAt(0)).append(". ");
            }
            String surname = parts[parts.length - 1];
            return initials + surname;
        }
    }
}