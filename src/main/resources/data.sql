INSERT INTO categories (name, description) VALUES ('Electronics', 'Phones, laptops, and accessories') ON CONFLICT DO NOTHING;
INSERT INTO categories (name, description) VALUES ('Books', 'Fiction and non-fiction titles') ON CONFLICT DO NOTHING;
