import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;

public class gui {
    private JFrame frame;
    private JPanel mainPanel;
    private JLabel label;
    private static App main = new App();

    public void go(){
        frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 700);

        JPanel labelPanel = createLabelPanel();
        main.createProducts();

        mainPanel = new JPanel();
        mainPanel.setBackground(new Color(245, 250, 255));
        mainPanel.setLayout(new GridLayout(0,3, 24, 24));

        for (Product item : main.ourProducts) {
            itemCard card = new itemCard(item, item.getUrl());
            JPanel cardPanel = card.createCard();
            mainPanel.add(cardPanel);
        }

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        frame.getContentPane().add(BorderLayout.NORTH, labelPanel);
        frame.getContentPane().add(BorderLayout.CENTER, scrollPane);
        frame.getContentPane().setBackground(new Color(245, 250, 255));
        frame.setVisible(true);
    }

    private JPanel createLabelPanel(){
        label = new JLabel("Happy Mart Supermarket");
        label.setFont(new Font("Segoe UI", Font.BOLD, 28));
        label.setForeground(new Color(36, 130, 119));
        label.setAlignmentY(Component.TOP_ALIGNMENT);
        
        ImageIcon cartIcon = new ImageIcon("src\\Images\\cart-removebg-preview.png");
        Image img = cartIcon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
        cartIcon = new ImageIcon(img);
        JLabel cartLabel = new JLabel(cartIcon);
        cartLabel.setAlignmentY(Component.TOP_ALIGNMENT);

        cartMouseListener(cartLabel);
        
        JPanel labelPanel = new JPanel();
        labelPanel.setBackground(new Color(220, 255, 241));
        labelPanel.setLayout(new BoxLayout(labelPanel, BoxLayout.X_AXIS));
        labelPanel.setPreferredSize(new Dimension(900, 60));

        labelPanel.add(label);
        labelPanel.add(Box.createHorizontalGlue());
        labelPanel.add(cartLabel);

        return labelPanel;
    }

    public class itemCard{
        private Product item;
        private String imgUrl;

        itemCard(Product item, String imgUrl){
            this.item = item;
            this.imgUrl = imgUrl;
        }

        public JPanel createCard(){
            DrawPanel itemImg = new DrawPanel(imgUrl);
            itemImg.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel itemName = new JLabel("Name: " + item.getName());
            itemName.setFont(new Font("Segoe UI", Font.BOLD, 20) );
            itemName.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel price = new JLabel("Price: " + item.getPrice() + "");
            price.setFont(new Font("Segoe UI", Font.PLAIN, 18) );
            price.setAlignmentX(Component.CENTER_ALIGNMENT);
            price.setForeground(new Color(80, 80, 80));

            JButton addtoCart = new JButton("Add to Cart");
            addtoCart.setFont(new Font("Segoe UI", Font.BOLD, 16));
            addtoCart.setBackground(new Color(36, 130, 119));
            addtoCart.setForeground(Color.WHITE);
            addtoCart.setFocusPainted(false);
            addtoCart.setBorder(BorderFactory.createCompoundBorder(
                new RoundBorder(20),
                new EmptyBorder(10, 24, 10, 24)));
            addtoCart.setAlignmentX(Component.CENTER_ALIGNMENT);
            addtoCart.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            addtoCart.addActionListener(new addListener(item));
            
            JPanel cardPanel = new JPanel();
            cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
            cardPanel.setBackground(Color.WHITE);
            cardPanel.setBorder(new CompoundBorder(
                new LineBorder(new Color(220, 225, 241), 2, true),
                new EmptyBorder(18, 18, 18, 18)
            ));
            cardPanel.setPreferredSize(new Dimension(220, 320));
            cardPanel.setMaximumSize(new Dimension(220, 320));
            cardPanel.add(Box.createVerticalGlue());
            cardPanel.add(itemImg);
            cardPanel.add(Box.createVerticalStrut(12));
            cardPanel.add(itemName);
            cardPanel.add(Box.createVerticalStrut(6));
            cardPanel.add(price);
            cardPanel.add(Box.createVerticalStrut(18));
            cardPanel.add(addtoCart);
            cardPanel.add(Box.createVerticalGlue());

            return cardPanel;
        }

        class addListener implements ActionListener{
            private Product product;

            public addListener(Product product){
                this.product = product;
            }

            public void actionPerformed(ActionEvent event){
                App.cart.addToCart(product, 1);
                JOptionPane.showMessageDialog(null, product.getName() + " added to cart!");
            }
        }
    }

    static class RoundBorder extends AbstractBorder {
        private int radius;
        RoundBorder(int radius){
            this.radius = radius;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height){
            g.setColor(new Color(36, 130, 119));
            g.drawRoundRect(x, y, width-1, height-1, radius, radius);
        }
    }

    private void cartMouseListener(JLabel cartLabel){
        cartLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        cartLabel.setToolTipText("View Cart");
        cartLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt){
                Cart myCart = new Cart();
                myCart.go();
            }
        });
    }
}
