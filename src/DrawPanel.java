import javax.swing.*;
import java.awt.*;

class DrawPanel extends JPanel{
    private String imgUrl;

    public DrawPanel(String imgUrl){
        this.imgUrl = imgUrl;
        setBackground(Color.WHITE);
        setOpaque(true);
    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Image itemImage = new ImageIcon(imgUrl).getImage();

        if (itemImage != null) {
            int x = (getWidth() - 128) / 2;
            int y = (getHeight() - 128) / 2;
            g.drawImage(itemImage, x, y, 128, 128, this);
        }
    }
    @Override
    public Dimension getPreferredSize(){
        return new Dimension(128, 128);
    }
}