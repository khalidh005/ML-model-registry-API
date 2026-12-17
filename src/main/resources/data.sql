-- Users
INSERT INTO users (id, title, first_name, last_name, email, organization, date_of_birth, register_date, phone, picture, street, city, state, country, timezone) VALUES
                                                                                                                                                                    ('u1', 'mr',   'Youssef', 'Amrani',   'youssef.amrani@example.com',  'INPT',       '2001-03-14', '2026-09-10T09:00:00Z', '+212600000001', 'https://example.com/pictures/u1.jpg', '1 Avenue Exemple', 'Rabat',      'Rabat-Salé-Kénitra', 'Morocco', '+01:00'),
                                                                                                                                                                    ('u2', 'miss', 'Salma',   'Bennani',  'salma.bennani@example.com',   'AI Lab',     '2000-07-22', '2026-09-15T10:30:00Z', '+212600000002', 'https://example.com/pictures/u2.jpg', '2 Rue Exemple',    'Fes',        'Fès-Meknès',         'Morocco', '+01:00'),
                                                                                                                                                                    ('u3', 'dr',   'Karim',   'Tazi',     'karim.tazi@example.com',      'Data Group', '1985-11-05', '2026-10-01T14:00:00Z', '+212600000003', 'https://example.com/pictures/u3.jpg', '3 Rue Exemple',    'Casablanca', 'Casablanca-Settat',  'Morocco', '+01:00'),
                                                                                                                                                                    ('u4', '',     'Nadia',   'El Idrissi','nadia.elidrissi@example.com', 'OpenML Club','1998-01-30', '2026-10-20T08:15:00Z', '+212600000004', 'https://example.com/pictures/u4.jpg', '4 Rue Exemple',    'Tanger',     'Tanger-Tétouan-Al Hoceïma', 'Morocco', '+01:00');

-- Models
INSERT INTO model (id, name, description, framework, version, artifact_url, downloads, publish_date, owner_id) VALUES
                                                                                                                   ('m1', 'spam-detector',      'Détection de spam dans les emails',            'scikit-learn', '1.0.0', 'https://example.com/models/spam.pkl',      120, '2026-10-05T11:00:00Z', 'u1'),
                                                                                                                   ('m2', 'sentiment-fr',       'Analyse de sentiment sur des avis en français', 'PyTorch',     '2.1.0', 'https://example.com/models/sentiment.pt',  340, '2026-10-18T16:20:00Z', 'u2'),
                                                                                                                   ('m3', 'digit-classifier',   'Classification de chiffres manuscrits',         'TensorFlow',  '1.2.0', 'https://example.com/models/digits.h5',      85, '2026-11-02T09:45:00Z', 'u3'),
                                                                                                                   ('m4', 'price-regressor',    'Prédiction du prix des logements',              'XGBoost',     '0.9.1', 'https://example.com/models/price.json',     57, '2026-11-15T13:10:00Z', 'u1'),
                                                                                                                   ('m5', 'intrusion-detector', 'Détection d''attaques dans le trafic réseau',   'scikit-learn', '1.1.0', 'https://example.com/models/intrusion.pkl', 210, '2026-12-01T10:00:00Z', 'u4');

-- Tags
INSERT INTO model_tags (model_id, tags) VALUES
                                            ('m1', 'nlp'), ('m1', 'classification'),
                                            ('m2', 'nlp'), ('m2', 'sentiment'),
                                            ('m3', 'vision'), ('m3', 'classification'),
                                            ('m4', 'regression'), ('m4', 'tabular'),
                                            ('m5', 'security'), ('m5', 'classification');

-- Evaluations
INSERT INTO evaluation (id, metric, metric_value, dataset_name, comment, author_id, model, publish_date) VALUES
                                                                                                             ('e1', 'accuracy', 0.96,    'SpamAssassin',  'Très bons résultats',             'u2', 'm1', '2026-10-08T09:00:00Z'),
                                                                                                             ('e2', 'f1-score', 0.89,    'Allocine',      'Quelques erreurs sur l''ironie',  'u3', 'm2', '2026-10-25T12:00:00Z'),
                                                                                                             ('e3', 'accuracy', 0.98,    'MNIST',         'Modèle stable',                   'u1', 'm3', '2026-11-05T15:30:00Z'),
                                                                                                             ('e4', 'rmse',     24500.0, 'Housing sample','Erreur élevée sur les villas',    'u4', 'm4', '2026-11-20T10:45:00Z'),
                                                                                                             ('e5', 'recall',   0.93,    'NSL-KDD',       'Bonne détection des attaques',    'u1', 'm5', '2026-12-03T08:00:00Z'),
                                                                                                             ('e6', 'precision',0.91,    'NSL-KDD',       'Quelques faux positifs',          'u2', 'm5', '2026-12-10T17:25:00Z');