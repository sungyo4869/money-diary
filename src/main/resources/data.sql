INSERT INTO categories (id, name, category_type) VALUES (1, '食費', 0);
INSERT INTO categories (id, name, category_type) VALUES (2, '日用品', 0);
INSERT INTO categories (id, name, category_type) VALUES (3, '給与', 1);
INSERT INTO categories (id, name, category_type) VALUES (4, '趣味', 0);

-- 取引のサンプルデータ
INSERT INTO transactions (amount, category_id, transaction_date, description)
VALUES (2700, 1, '2026-04-19', '謎の肉野菜炒めセット');

INSERT INTO transactions (amount, category_id, transaction_date, description)
VALUES (15000, 4, '2026-04-10', 'King Gnu ライブグッズ');