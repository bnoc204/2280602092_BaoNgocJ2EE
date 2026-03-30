kết nối mysql j2ee_kiemtra
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL
);

-- =========================
-- 2. CATEGORIES
-- =========================
CREATE TABLE categories (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

-- =========================
-- 3. PRODUCTS
-- =========================
CREATE TABLE products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    price DOUBLE NOT NULL,
    image VARCHAR(500),
    description TEXT,
    category_id INT,

    FOREIGN KEY (category_id) REFERENCES categories(id)
);

-- =========================
-- 4. ORDERS
-- =========================
CREATE TABLE orders (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    total_price DOUBLE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (user_id) REFERENCES users(id)
);

-- =========================
-- 5. ORDER ITEMS
-- =========================
CREATE TABLE order_items (
    id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT,
    product_id INT,

    name VARCHAR(255),
    price DOUBLE,
    quantity INT,

    FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(id)
);

Thực hiện các yêu cầu
xây dựng các chức năng mới như sau:
Câu 1 (1 điểm)
Thực hiện tìm kiếm sản phẩm theo tên (keyword):
 Nhập keyword từ form
 Hiển thị kết quả đúng
�� Câu 2 (1 điểm)
Thực hiện phân trang (pagination):
 Mỗi trang hiển thị 5 sản phẩm
 Có nút Next / Previous
�� Câu 3 (1 điểm)
Thực hiện sắp xếp (sort):
 Theo giá tăng dần
 Theo giá giảm dần
�� Câu 4 (1 điểm)
Thực hiện lọc theo category:
 Dropdown chọn category
 Hiển thị sản phẩm theo category

thiết kế giao diện với html và css