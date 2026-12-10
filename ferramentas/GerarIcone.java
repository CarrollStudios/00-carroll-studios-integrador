import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

class GerarIcone {
    public static void main(String[] args) throws Exception {
        BufferedImage original = ImageIO.read(new File(args[0]));
        int lado = Integer.parseInt(args[2]);
        BufferedImage icone = new BufferedImage(lado, lado, BufferedImage.TYPE_INT_ARGB);
        double escala = Math.min((double) lado / original.getWidth(), (double) lado / original.getHeight());
        int w = (int) Math.round(original.getWidth() * escala);
        int h = (int) Math.round(original.getHeight() * escala);
        Graphics2D g = icone.createGraphics();
        try {
            g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g.drawImage(original, (lado - w) / 2, (lado - h) / 2, w, h, null);
        } finally {
            g.dispose();
        }
        if (!ImageIO.write(icone, "png", new File(args[1]))) {
            throw new IllegalStateException("Nao foi possivel gerar PNG");
        }
    }
}
