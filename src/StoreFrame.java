import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.time.format.DateTimeFormatter;

public class StoreFrame extends JFrame {

    private Store store;

    // ========= PRODUCTS =========

    private JTable productsTable;
    private DefaultTableModel productsModel;

    private JTextField txtProductName;
    private JTextField txtPrice;
    private JTextField txtSearch;

    private JComboBox<Category> cbCategory;
    private JComboBox<Category> cbFilterCategory;

    private JButton btnAddProduct;
    private JButton btnEditProduct;
    private JButton btnDeleteProduct;
    private JButton btnSearch;
    private JButton btnShowAll;
    private JButton btnSortAsc;
    private JButton btnSortDesc;
    private ArrayList<Order> orders;

    // ========= CATEGORIES =========

    private JTable categoriesTable;
    private DefaultTableModel categoriesModel;

    private JTextField txtCategoryName;

    private JButton btnAddCategory;

    // ========= ORDERS =========

    private JTable orderProductsTable;
    private DefaultTableModel orderProductsModel;

    private JTextField txtCustomerName;

    private JButton btnCreateOrder;
    private JTable ordersTable;
    private DefaultTableModel ordersModel;

    private JButton btnRefreshOrders;

    // ========= STATISTICS =========

    private JTextArea statisticsArea;

    private JButton btnRefreshStatistics;

    public StoreFrame() {

        store = new Store();

        initializeFrame();

        createComponents();

        createTabs();

        registerEvents();

        loadProductsTable();

        loadCategoriesTable();

        loadCategoryComboBoxes();

        showStatistics();
        loadOrdersTable();
    }

    private void initializeFrame() {

        setTitle("Магазин електроніки");

        setSize(1200, 750);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());
    }

    private void createComponents() {

        // Products

        txtProductName = new JTextField();

        txtPrice = new JTextField();

        txtSearch = new JTextField();

        cbCategory = new JComboBox<>();

        cbFilterCategory = new JComboBox<>();

        btnAddProduct =
                new JButton("Додати");

        btnEditProduct =
                new JButton("Редагувати");

        btnDeleteProduct =
                new JButton("Видалити");

        btnSearch =
                new JButton("Пошук");

        btnShowAll =
                new JButton("Показати всі");

        btnSortAsc =
                new JButton("Ціна ↑");

        btnSortDesc =
                new JButton("Ціна ↓");

        // Categories

        txtCategoryName =
                new JTextField();

        btnAddCategory =
                new JButton("Додати категорію");

        // Orders

        txtCustomerName =
                new JTextField();

        btnCreateOrder =
                new JButton("Створити замовлення");

        // Statistics

        statisticsArea =
                new JTextArea();

        statisticsArea.setEditable(false);

        btnRefreshStatistics =
                new JButton("Оновити статистику");
    }

    private void createTabs() {

        JTabbedPane tabbedPane =
                new JTabbedPane();

        tabbedPane.addTab(
                "Товари",
                createProductsPanel()
        );

        tabbedPane.addTab(
                "Категорії",
                createCategoriesPanel()
        );

        tabbedPane.addTab(
                "Замовлення",
                createOrdersPanel()
        );
        tabbedPane.addTab(
                "Історія замовлень",
                createOrdersHistoryPanel()
        );

        tabbedPane.addTab(
                "Статистика",
                createStatisticsPanel()
        );

        add(tabbedPane);
    }

    private JPanel createProductsPanel() {

        JPanel panel =
                new JPanel(new BorderLayout());

        JPanel topPanel =
                new JPanel(new GridLayout(4, 4, 5, 5));

        topPanel.add(new JLabel("Назва"));

        topPanel.add(new JLabel("Ціна"));

        topPanel.add(new JLabel("Категорія"));

        topPanel.add(new JLabel(""));

        topPanel.add(txtProductName);

        topPanel.add(txtPrice);

        topPanel.add(cbCategory);

        topPanel.add(btnAddProduct);

        topPanel.add(new JLabel("Пошук"));

        topPanel.add(txtSearch);

        topPanel.add(btnSearch);

        topPanel.add(btnShowAll);

        topPanel.add(new JLabel("Фільтр"));

        topPanel.add(cbFilterCategory);

        topPanel.add(btnSortAsc);

        topPanel.add(btnSortDesc);

        panel.add(topPanel, BorderLayout.NORTH);

        productsModel =
                new DefaultTableModel();

        productsModel.addColumn("ID");
        productsModel.addColumn("Назва");
        productsModel.addColumn("Ціна");
        productsModel.addColumn("Категорія");

        productsTable =
                new JTable(productsModel);

        JScrollPane scrollPane =
                new JScrollPane(productsTable);

        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel =
                new JPanel();

        bottomPanel.add(btnEditProduct);

        bottomPanel.add(btnDeleteProduct);

        panel.add(bottomPanel,
                BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createCategoriesPanel() {

        JPanel panel =
                new JPanel(new BorderLayout());

        JPanel top =
                new JPanel(new BorderLayout());

        top.add(
                new JLabel("Назва категорії"),
                BorderLayout.WEST
        );

        top.add(
                txtCategoryName,
                BorderLayout.CENTER
        );

        top.add(
                btnAddCategory,
                BorderLayout.EAST
        );

        panel.add(top,
                BorderLayout.NORTH);

        categoriesModel =
                new DefaultTableModel();

        categoriesModel.addColumn("ID");
        categoriesModel.addColumn("Назва");

        categoriesTable =
                new JTable(categoriesModel);

        panel.add(
                new JScrollPane(categoriesTable),
                BorderLayout.CENTER
        );

        return panel;
    }

    private JPanel createOrdersPanel() {

        JPanel panel =
                new JPanel(new BorderLayout());

        JPanel top =
                new JPanel(new GridLayout(2, 2, 5, 5));

        top.add(
                new JLabel("Покупець")
        );

        top.add(txtCustomerName);

        top.add(new JLabel());

        top.add(btnCreateOrder);

        panel.add(top,
                BorderLayout.NORTH);

        orderProductsModel =
                new DefaultTableModel();

        orderProductsModel.addColumn("ID");
        orderProductsModel.addColumn("Назва");
        orderProductsModel.addColumn("Ціна");
        orderProductsModel.addColumn("Категорія");

        orderProductsTable =
                new JTable(orderProductsModel);

        panel.add(
                new JScrollPane(orderProductsTable),
                BorderLayout.CENTER
        );

        return panel;
    }
    private JPanel createOrdersHistoryPanel() {

        JPanel panel =
                new JPanel(new BorderLayout());

        ordersModel = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        ordersModel.addColumn("ID");
        ordersModel.addColumn("Покупець");
        ordersModel.addColumn("Дата");
        ordersModel.addColumn("Товарів");
        ordersModel.addColumn("Сума");

        ordersTable =
                new JTable(ordersModel);

        btnRefreshOrders =
                new JButton("Оновити");

        panel.add(
                new JScrollPane(ordersTable),
                BorderLayout.CENTER
        );

        panel.add(
                btnRefreshOrders,
                BorderLayout.SOUTH
        );

        return panel;
    }
    private void loadOrdersTable() {

        ordersModel.setRowCount(0);
        orders = store.getOrders();
        for (Order order : orders) {

            ordersModel.addRow(new Object[]{
                    order.getId(),
                    order.getCustomer().getFullName(),
                    order.getCreatedAt(),
                    order.getProductsCount(),
                    order.getTotalPrice()
            });
        }
    }

    private JPanel createStatisticsPanel() {

        JPanel panel =
                new JPanel(new BorderLayout());

        panel.add(
                new JScrollPane(statisticsArea),
                BorderLayout.CENTER
        );

        panel.add(
                btnRefreshStatistics,
                BorderLayout.SOUTH
        );

        return panel;
    }

    private void registerEvents() {

        btnAddProduct.addActionListener(
                e -> addProduct()
        );

        btnEditProduct.addActionListener(
                e -> editProduct()
        );

        btnDeleteProduct.addActionListener(
                e -> deleteProduct()
        );

        btnSearch.addActionListener(
                e -> searchProducts()
        );

        btnShowAll.addActionListener(
                e -> loadProductsTable()
        );

        btnSortAsc.addActionListener(
                e -> sortAsc()
        );

        btnSortDesc.addActionListener(
                e -> sortDesc()
        );

        btnAddCategory.addActionListener(
                e -> addCategory()
        );

        btnCreateOrder.addActionListener(
                e -> createOrder()
        );

        btnRefreshStatistics.addActionListener(
                e -> showStatistics()
        );

        cbFilterCategory.addActionListener(
                e -> filterProducts()
        );
        ordersTable.addMouseListener(
                new java.awt.event.MouseAdapter() {

                    @Override
                    public void mouseClicked(
                            java.awt.event.MouseEvent e) {

                        if (e.getClickCount() == 2) {

                            showOrderDetails();
                        }
                    }
                }
        );
        btnRefreshOrders.addActionListener(
                e -> loadOrdersTable()
        );
    }
    private void loadProductsTable() {

        store.loadProducts();

        productsModel.setRowCount(0);

        for (Product product : store.getProducts()) {

            productsModel.addRow(new Object[]{
                    product.getId(),
                    product.getName(),
                    product.getPrice(),
                    product.getCategory().getName()
            });
        }

        loadOrderProductsTable();
    }

    private void loadOrderProductsTable() {

        orderProductsModel.setRowCount(0);

        for (Product product : store.getProducts()) {

            orderProductsModel.addRow(new Object[]{
                    product.getId(),
                    product.getName(),
                    product.getPrice(),
                    product.getCategory().getName()
            });
        }
    }

    private void loadCategoriesTable() {

        store.loadCategories();

        categoriesModel.setRowCount(0);

        for (Category category : store.getCategories()) {

            categoriesModel.addRow(new Object[]{
                    category.getId(),
                    category.getName()
            });
        }
    }

    private void loadCategoryComboBoxes() {

        cbCategory.removeAllItems();

        cbFilterCategory.removeAllItems();

        cbFilterCategory.addItem(
                new Category(0, "Всі категорії")
        );

        for (Category category :
                store.getCategories()) {

            cbCategory.addItem(category);

            cbFilterCategory.addItem(category);
        }
    }

    private void addProduct() {

        try {

            String name =
                    txtProductName.getText().trim();

            double price =
                    Double.parseDouble(
                            txtPrice.getText()
                    );

            Category category =
                    (Category)
                            cbCategory.getSelectedItem();

            if (name.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Введіть назву!"
                );

                return;
            }

            Product product =
                    new Product(
                            name,
                            price,
                            category
                    );

            store.addProduct(product);

            loadProductsTable();

            txtProductName.setText("");
            txtPrice.setText("");

            JOptionPane.showMessageDialog(
                    this,
                    "Товар додано."
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Помилка введення."
            );
        }
    }

    private void editProduct() {

        int row =
                productsTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Оберіть товар."
            );

            return;
        }

        int id =
                Integer.parseInt(
                        productsModel
                                .getValueAt(row, 0)
                                .toString()
                );

        Product product =
                store.getProductById(id);

        if (product == null) {
            return;
        }

        String newName =
                JOptionPane.showInputDialog(
                        this,
                        "Нова назва",
                        product.getName()
                );

        if (newName == null) {
            return;
        }

        String priceText =
                JOptionPane.showInputDialog(
                        this,
                        "Нова ціна",
                        product.getPrice()
                );

        if (priceText == null) {
            return;
        }

        Category newCategory =
                (Category)
                        JOptionPane.showInputDialog(
                                this,
                                "Категорія",
                                "Редагування",
                                JOptionPane.PLAIN_MESSAGE,
                                null,
                                store.getCategories()
                                        .toArray(),
                                product.getCategory()
                        );

        if (newCategory == null) {
            return;
        }

        try {

            product.setName(newName);

            product.setPrice(
                    Double.parseDouble(
                            priceText
                    )
            );

            product.setCategory(
                    newCategory
            );

            store.updateProduct(product);

            loadProductsTable();

            JOptionPane.showMessageDialog(
                    this,
                    "Товар оновлено."
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Некоректні дані."
            );
        }
    }

    private void deleteProduct() {

        int row =
                productsTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Оберіть товар."
            );

            return;
        }

        int result =
                JOptionPane.showConfirmDialog(
                        this,
                        "Видалити товар?",
                        "Підтвердження",
                        JOptionPane.YES_NO_OPTION
                );

        if (result != JOptionPane.YES_OPTION) {
            return;
        }

        int id =
                Integer.parseInt(
                        productsModel
                                .getValueAt(row, 0)
                                .toString()
                );

        store.deleteProduct(id);

        loadProductsTable();

        JOptionPane.showMessageDialog(
                this,
                "Товар видалено."
        );
    }

    private void searchProducts() {

        String keyword =
                txtSearch.getText().trim();

        productsModel.setRowCount(0);

        for (Product product :
                store.searchProducts(keyword)) {

            productsModel.addRow(new Object[]{
                    product.getId(),
                    product.getName(),
                    product.getPrice(),
                    product.getCategory().getName()
            });
        }
    }

    private void filterProducts() {

        Category category =
                (Category)
                        cbFilterCategory
                                .getSelectedItem();

        if (category == null) {
            return;
        }

        if (category.getId() == 0) {

            loadProductsTable();

            return;
        }

        productsModel.setRowCount(0);

        for (Product product :
                store.filterByCategory(
                        category
                )) {

            productsModel.addRow(new Object[]{
                    product.getId(),
                    product.getName(),
                    product.getPrice(),
                    product.getCategory().getName()
            });
        }
    }

    private void sortAsc() {

        store.sortByPriceAsc();

        productsModel.setRowCount(0);

        for (Product product :
                store.getProducts()) {

            productsModel.addRow(new Object[]{
                    product.getId(),
                    product.getName(),
                    product.getPrice(),
                    product.getCategory().getName()
            });
        }
    }

    private void sortDesc() {

        store.sortByPriceDesc();

        productsModel.setRowCount(0);

        for (Product product :
                store.getProducts()) {

            productsModel.addRow(new Object[]{
                    product.getId(),
                    product.getName(),
                    product.getPrice(),
                    product.getCategory().getName()
            });
        }
    }

// =========================
// CATEGORIES
// =========================

    private void addCategory() {

        String name =
                txtCategoryName.getText()
                        .trim();

        if (name.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Введіть назву категорії."
            );

            return;
        }

        store.addCategory(name);

        txtCategoryName.setText("");

        loadCategoriesTable();

        loadCategoryComboBoxes();

        JOptionPane.showMessageDialog(
                this,
                "Категорію додано."
        );
    }

// =========================
// ORDERS
// =========================

    private void createOrder() {

        String customerName =
                txtCustomerName.getText()
                        .trim();

        if (customerName.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Введіть покупця."
            );

            return;
        }

        int[] rows =
                orderProductsTable
                        .getSelectedRows();

        if (rows.length == 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Оберіть товари."
            );

            return;
        }

        try {

            Customer customer =
                    new Customer(
                            customerName
                    );

            Order order =
                    new Order(customer);

            for (int row : rows) {

                int productId =
                        Integer.parseInt(
                                orderProductsModel
                                        .getValueAt(
                                                row,
                                                0
                                        )
                                        .toString()
                        );

                Product product =
                        store.getProductById(
                                productId
                        );

                if (product != null) {

                    order.addProduct(
                            product
                    );
                }
            }

            store.saveOrder(order);
            loadOrdersTable();
            showStatistics();

            JOptionPane.showMessageDialog(
                    this,
                    "Замовлення створено.\n" +
                            "Товарів: "
                            + order.getProductsCount()
                            + "\nСума: "
                            + order.getTotalPrice()
                            + " грн"
            );

            txtCustomerName.setText("");
            orderProductsTable.clearSelection();

        } catch (Exception ex) {

            ex.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Помилка створення замовлення."
            );
        }
    }
    private void showOrderDetails() {

        int row =
                ordersTable.getSelectedRow();

        if (row == -1) {
            return;
        }



        Order selectedOrder = orders.get(row);


        if (selectedOrder == null) {
            return;
        }

        StringBuilder sb =
                new StringBuilder();

        sb.append("Замовлення №")
                .append(selectedOrder.getId())
                .append("\n\n");

        sb.append("Покупець: ")
                .append(
                        selectedOrder
                                .getCustomer()
                                .getFullName()
                )
                .append("\n\n");
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(
                        "dd.MM.yyyy HH:mm:ss"
                );

        sb.append("Дата: ")
                .append(
                        selectedOrder
                                .getCreatedAt()
                                .format(formatter)
                )
                .append("\n\n");

        sb.append("Товари:\n");

        int i = 1;

        for (Product product : selectedOrder.getProducts()) {

            sb.append(i++)
                    .append(". ")
                    .append(product.getName())
                    .append(" - ")
                    .append(product.getPrice())
                    .append(" грн\n");
        }

        sb.append("\n");

        sb.append("Кількість товарів: ")
                .append(
                        selectedOrder.getProductsCount()
                );

        sb.append("\nЗагальна сума: ")
                .append(
                        selectedOrder.getTotalPrice()
                )
                .append(" грн");

        JOptionPane.showMessageDialog(
                this,
                sb.toString(),
                "Деталі замовлення",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

// =========================
// STATISTICS
// =========================

    private void showStatistics() {

        Product max =
                store.getMostExpensiveProduct();

        StringBuilder sb =
                new StringBuilder();

        sb.append("СТАТИСТИКА МАГАЗИНУ\n\n");

        sb.append("\nКількість замовлень: ")
                .append(store.getOrdersCount())
                .append("\n");
        sb.append("Кількість товарів: ")
                .append(
                        store.getProductsCount()
                )
                .append("\n");

        sb.append("Кількість категорій: ")
                .append(
                        store.getCategories().size()
                )
                .append("\n");

        sb.append("Загальна вартість товарів: ")
                .append(
                        store.getTotalProductsPrice()
                )
                .append(" грн\n");
        sb.append("Загальна сума замовлень: ")
                .append(store.getOrdersTotalSum())
                .append(" грн\n");

        if (max != null) {

            sb.append(
                    "\nНайдорожчий товар:\n"
            );

            sb.append(
                    max.getName()
            );

            sb.append(
                    " ("
            );

            sb.append(
                    max.getPrice()
            );

            sb.append(
                    " грн)"
            );
        }

        statisticsArea.setText(
                sb.toString()
        );
    }
}