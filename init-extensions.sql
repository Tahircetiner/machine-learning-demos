CREATE EXTENSION IF NOT EXISTS vector;
CREATE EXTENSION IF NOT EXISTS pgml;
CREATE TABLE documents (
                           id UUID PRIMARY KEY,
                           content TEXT NOT NULL,
                           embedding VECTOR(384)
);