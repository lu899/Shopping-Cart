import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class Cart {
    private JFrame myFrame;
    private JPanel myPanel;
    private JLabel total;
    private JPanel itemsPanel;
    private JScrollPane scrollPane;
    private JButton checkoutBtn;

    public void go(){
        myFrame = new JFrame("Shopping Cart");
        myFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        myFrame.setSize(600, 600);

        myPanel = new JPanel();
        myPanel.setLayout(new BoxLayout(myPanel, BoxLayout.Y_AXIS));
        myPanel.setBackground(new Color(245, 250, 255));
        myPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel headerLabel = new JLabel("Your Shopping Cart");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerLabel.setForeground(new Color(36, 130, 119));
        headerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        myPanel.add(headerLabel);
        myPanel.add(Box.createVerticalStrut(20));

        JPanel bottomPanel = createBottomPanel();

        itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        itemsPanel.setBackground(new Color(245, 250, 255));

        scrollPane = new JScrollPane(itemsPanel);
        scrollPane.setBorder(null);
        scrollPane.setBackground(new Color(245, 250, 255));

        updateCartDisplay();

        myPanel.add(scrollPane);
        myPanel.add(Box.createVerticalStrut(20));
        myPanel.add(bottomPanel);
      
        myFrame.getContentPane().add(myPanel);
        myFrame.setVisible(true);
    }

    private void updateCartDisplay(){
        itemsPanel.removeAll();

        for(cartItem cartItems : App.cart.cartItems){
            JPanel itemPanel = createItemPanel(cartItems);
            itemsPanel.add(itemPanel);
            itemsPanel.add(Box.createVerticalStrut(10));
        }

        total.setText("Total: Ksh " + App.cart.calculateTotal());

        itemsPanel.revalidate();
        itemsPanel.repaint();
        scrollPane.revalidate();
        scrollPane.repaint();
    }

    private JPanel createItemPanel(cartItem cartItems){
        Product itemProduct = cartItems.getItem();

        JPanel itemPanel = new JPanel();
        itemPanel.setLayout(new BoxLayout(itemPanel, BoxLayout.X_AXIS));
        itemPanel.setBackground(Color.WHITE);
        itemPanel.setBorder(new CompoundBorder(
            new LineBorder(new Color(220, 255, 241), 2, true),
            new EmptyBorder(10, 15, 10, 10)
        ));

        DrawPanel itemimg = new DrawPanel(itemProduct.getUrl());
        itemimg.setPreferredSize(new Dimension(80, 80));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setBackground(Color.WHITE);

        JLabel itemName = new JLabel("Name: " + itemProduct.getName());
        itemName.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JLabel price = new JLabel("Price " + cartItems.getSubTotal() + "");
        price.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JLabel quantity = new JLabel("Quantity: " + cartItems.getQuantity() + "");
        quantity.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JButton removeBtn = new JButton("Remove Item");
        removeBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        removeBtn.setBackground(new Color(36, 130, 119));
        removeBtn.setForeground(Color.WHITE);
        removeBtn.setFocusPainted(false);
        removeBtn.setBorder(BorderFactory.createCompoundBorder(
            new RoundBorder(20),
            new EmptyBorder(10, 24, 10, 24)));
        removeBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        removeBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        removeBtn.addActionListener(new removeListener(cartItems));

        textPanel.add(itemName);
        textPanel.add(Box.createVerticalStrut(5));
        textPanel.add(price);
        textPanel.add(Box.createVerticalStrut(3));
        textPanel.add(quantity);

        itemPanel.add(itemimg);
        itemPanel.add(Box.createHorizontalStrut(15));
        itemPanel.add(textPanel);
        itemPanel.add(Box.createHorizontalStrut(15));
        itemPanel.add(removeBtn);
        itemPanel.add(Box.createHorizontalGlue());

        return itemPanel;
    }

    private JPanel createBottomPanel(){
        JPanel bottomPanel = new JPanel();
         bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.setBackground(new Color(245, 250, 255));
        
        // Total amount
        total = new JLabel("Total: Ksh " + App.cart.calculateTotal());
        total.setFont(new Font("Segoe UI", Font.BOLD, 20));
        total.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Checkout button
        checkoutBtn = new JButton("Proceed to Checkout");
        checkoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        checkoutBtn.setBackground(new Color(36, 130, 119));
        checkoutBtn.setForeground(Color.WHITE);
        checkoutBtn.setFocusPainted(false);
        checkoutBtn.setBorder(BorderFactory.createCompoundBorder(
            new RoundBorder(20),
            new EmptyBorder(10, 24, 10, 24)
        ));
        checkoutBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        checkoutBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        checkoutBtn.addActionListener(new checkoutListener());

        bottomPanel.add(total);
        bottomPanel.add(Box.createVerticalStrut(15));
        bottomPanel.add(checkoutBtn);

        return bottomPanel;
    }

    static class RoundBorder extends AbstractBorder {
        private int radius;
        RoundBorder(int radius) { this.radius = radius; }
        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            g.setColor(new Color(36, 130, 119));
            g.drawRoundRect(x, y, width-1, height-1, radius, radius);
        }
    }

    class checkoutListener implements ActionListener{
        public void actionPerformed(ActionEvent event){
            int urTotal = App.cart.calculateTotal();
            int amount = Integer.parseInt(JOptionPane.showInputDialog("Enter Your Cash Amount:"));
            int balance;

            if(amount >= urTotal){
                balance = amount - urTotal;
                JOptionPane.showMessageDialog(myFrame, "Here is Your Change: Ksh " + balance);
                App.cart.clearCart();
                updateCartDisplay();
                myFrame.dispose();
            } else {
                balance = urTotal-amount;
                JOptionPane.showMessageDialog(myFrame, "Your amount is " + balance + " less.\n Security!!");
            }
        }
    }

    class removeListener implements ActionListener{
        cartItem item;

        public removeListener(cartItem item){
            this.item = item;
        }

        public void actionPerformed(ActionEvent event){
            if(item.getQuantity() > 1){
                item.setQuantity(item.getQuantity() - 1);
            } else {
                App.cart.cartItems.remove(item);
            }
            updateCartDisplay();
        }
    }
}
