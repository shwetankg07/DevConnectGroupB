INSERT INTO skills (name, category) VALUES
    ('Java', 'Language'),
    ('Spring Boot', 'Framework'),
    ('PostgreSQL', 'Database'),
    ('React', 'Frontend'),
    ('Docker', 'DevOps')
ON CONFLICT DO NOTHING;
