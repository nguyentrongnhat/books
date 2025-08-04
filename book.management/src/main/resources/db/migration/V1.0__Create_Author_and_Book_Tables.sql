CREATE TABLE Author (
    id BIGINT PRIMARY KEY IDENTITY(1,1),
    name NVARCHAR(255) NOT NULL,
    email NVARCHAR(255) UNIQUE
);

GO

CREATE TABLE Book (
    id BIGINT PRIMARY KEY IDENTITY(1,1),
    title NVARCHAR(255) NOT NULL,
    published_date DATE,
    author_id BIGINT NOT NULL,
    CONSTRAINT fk_book_author FOREIGN KEY (author_id) REFERENCES Author(id)
);

GO

INSERT INTO Author (name, email) VALUES
('Nguyễn Nhật Ánh', 'nhatanh@example.com'),
('Tô Hoài', 'tohoai@example.com'),
('Haruki Murakami', 'murakami@example.com'),
('J.K. Rowling', 'jkrowling@example.com'),
('Stephen King', 'stephenking@example.com');

GO

INSERT INTO Book (title, published_date, author_id) VALUES
('Mắt Biếc', '2017-01-01', 1),
('Tôi Thấy Hoa Vàng Trên Cỏ Xanh', '2015-01-01', 1),
('Cho Tôi Xin Một Vé Đi Tuổi Thơ', '2008-01-01', 1),
('Kính Vạn Hoa', '1995-01-01', 1),
('Cô Gái Đến Từ Hôm Qua', '1989-01-01', 1),
('Quán Ghi Ta Của Đỗ', '2004-01-01', 1),
('Thằng Quỷ Nhỏ', '1990-01-01', 1),
('Bong Bóng Lên Trời', '2000-01-01', 1),
('Trước Vòng Chung Kết', '1998-01-01', 1),
('Trại Hoa Vàng', '1994-01-01', 1);

GO

INSERT INTO Book (title, published_date, author_id) VALUES
('Lá Nằm Trong Lá', '2019-01-01', 1);

GO

INSERT INTO Book (title, published_date, author_id) VALUES
('Dế Mèn Phiêu Lưu Ký', '1941-01-01', 2),
('Vợ Chồng A Phủ', '1952-01-01', 2);

GO

INSERT INTO Book (title, published_date, author_id) VALUES
('Rừng Na Uy', '1987-01-01', 3),
('Kafka Bên Bờ Biển', '2002-01-01', 3);

GO

INSERT INTO Book (title, published_date, author_id) VALUES
('Harry Potter và Hòn Đá Phù Thủy', '1997-01-01', 4),
('Harry Potter và Phòng Chứa Bí Mật', '1998-01-01', 4);

GO

INSERT INTO Book (title, published_date, author_id) VALUES
('IT', '1986-01-01', 5),
('The Shining', '1977-01-01', 5);