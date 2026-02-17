CREATE TABLE IF NOT EXISTS projects (
    id            BIGSERIAL PRIMARY KEY,
    title         VARCHAR(200) NOT NULL,
    deadline_days INT NOT NULL CHECK (deadline_days >= 1),
    revenue       NUMERIC(12, 2) NOT NULL CHECK (revenue > 0),
    created_at    TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

