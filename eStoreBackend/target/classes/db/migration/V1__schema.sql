CREATE TABLE users (
 id BIGSERIAL PRIMARY KEY,
 username VARCHAR(255) NOT NULL,
 email VARCHAR(255) UNIQUE NOT NULL,
 password VARCHAR(255) NOT NULL,
 reward_points INTEGER DEFAULT 0,
 role VARCHAR(50)
);

CREATE TABLE category (
 id BIGSERIAL PRIMARY KEY,
 name VARCHAR(255) NOT NULL
);

CREATE TABLE publisher (
 id BIGSERIAL PRIMARY KEY,
 name VARCHAR(255) NOT NULL
);

CREATE TABLE book (
 id BIGSERIAL PRIMARY KEY,
 title VARCHAR(255) NOT NULL,
 author VARCHAR(255),
 description TEXT,
 price NUMERIC(10,2),
 stock INTEGER,
 image_url TEXT,
 category_id BIGINT,
 publisher_id BIGINT
);

CREATE TABLE cart_item (
 id BIGSERIAL PRIMARY KEY,
 user_id BIGINT NOT NULL,
 book_id BIGINT NOT NULL,
 quantity INTEGER NOT NULL
);

CREATE TABLE orders (
 id BIGSERIAL PRIMARY KEY,
 user_id BIGINT NOT NULL,
 order_date TIMESTAMP,
 total_amount NUMERIC(10,2),
 status VARCHAR(50)
);

CREATE TABLE order_item (
 id BIGSERIAL PRIMARY KEY,
 order_id BIGINT,
 book_id BIGINT,
 quantity INTEGER,
 price NUMERIC(10,2)
);

CREATE TABLE address (
 id BIGSERIAL PRIMARY KEY,
 user_id BIGINT NOT NULL,
 address_line1 VARCHAR(255),
 address_line2 VARCHAR(255),
 city VARCHAR(100),
 state VARCHAR(100),
 country VARCHAR(100),
 postal_code VARCHAR(30),
 default_address BOOLEAN
);

CREATE TABLE payment (
 id BIGSERIAL PRIMARY KEY,
 order_id BIGINT,
 payment_type VARCHAR(50),
 payment_status VARCHAR(50),
 transaction_id VARCHAR(255),
 payment_date TIMESTAMP
);

ALTER TABLE book
ADD CONSTRAINT fk_book_category
FOREIGN KEY(category_id)
REFERENCES category(id);

ALTER TABLE book
ADD CONSTRAINT fk_book_publisher
FOREIGN KEY(publisher_id)
REFERENCES publisher(id);

ALTER TABLE cart_item
ADD CONSTRAINT fk_cart_user
FOREIGN KEY(user_id)
REFERENCES users(id);

ALTER TABLE cart_item
ADD CONSTRAINT fk_cart_book
FOREIGN KEY(book_id)
REFERENCES book(id);

ALTER TABLE orders
ADD CONSTRAINT fk_order_user
FOREIGN KEY(user_id)
REFERENCES users(id);

ALTER TABLE order_item
ADD CONSTRAINT fk_order_item_order
FOREIGN KEY(order_id)
REFERENCES orders(id);

ALTER TABLE order_item
ADD CONSTRAINT fk_order_item_book
FOREIGN KEY(book_id)
REFERENCES book(id);

ALTER TABLE address
ADD CONSTRAINT fk_address_user
FOREIGN KEY(user_id)
REFERENCES users(id);

ALTER TABLE payment
ADD CONSTRAINT fk_payment_order
FOREIGN KEY(order_id)
REFERENCES orders(id);