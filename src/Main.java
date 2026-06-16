import javax.swing.SwingUtilities;

public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
        StoreFrame frame = new StoreFrame();
        frame.setVisible(true);
    });
}
