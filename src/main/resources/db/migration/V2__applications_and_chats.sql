CREATE TABLE caregiver_applications (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL REFERENCES users(id),
    name VARCHAR(255) NOT NULL,
    phone VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL,
    address VARCHAR(255) NOT NULL,
    experience VARCHAR(2000) NOT NULL,
    pets_accepted TEXT NOT NULL,
    sizes_accepted TEXT NOT NULL,
    availability VARCHAR(1000) NOT NULL,
    emergency BOOLEAN NOT NULL,
    observations VARCHAR(2000),
    photos TEXT,
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE vet_applications (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL REFERENCES users(id),
    name VARCHAR(255) NOT NULL,
    photo_url VARCHAR(1000),
    specialties TEXT,
    description VARCHAR(2000),
    phone VARCHAR(100),
    show_phone BOOLEAN NOT NULL,
    hours VARCHAR(1000),
    accepts_emergency BOOLEAN NOT NULL,
    neighborhood VARCHAR(255),
    crmv VARCHAR(100) NOT NULL,
    location VARCHAR(255),
    document_url VARCHAR(1000),
    privacy_consent BOOLEAN NOT NULL,
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE clinic_applications (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL REFERENCES users(id),
    name VARCHAR(255) NOT NULL,
    logo_url VARCHAR(1000),
    cnpj VARCHAR(100) NOT NULL,
    technical_manager VARCHAR(255) NOT NULL,
    crmv VARCHAR(100) NOT NULL,
    specialties TEXT,
    description VARCHAR(2000),
    phone VARCHAR(100),
    show_phone BOOLEAN NOT NULL,
    hours VARCHAR(1000),
    emergency24h BOOLEAN NOT NULL,
    accepts_emergency BOOLEAN NOT NULL,
    neighborhood VARCHAR(255),
    location VARCHAR(255),
    photos TEXT,
    privacy_consent BOOLEAN NOT NULL,
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

ALTER TABLE partners ADD COLUMN email VARCHAR(255);
ALTER TABLE partners ADD COLUMN cnpj VARCHAR(100);
ALTER TABLE partners ADD COLUMN location_text VARCHAR(255);
ALTER TABLE partners ADD COLUMN privacy_consent BOOLEAN NOT NULL DEFAULT false;
ALTER TABLE partners ADD COLUMN status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE';

ALTER TABLE products ADD COLUMN availability_text VARCHAR(50);

CREATE TABLE private_chats (
    id UUID PRIMARY KEY,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE private_chat_participants (
    chat_id UUID NOT NULL REFERENCES private_chats(id),
    user_id UUID NOT NULL REFERENCES users(id)
);

CREATE TABLE private_chat_messages (
    id UUID PRIMARY KEY,
    chat_id UUID NOT NULL REFERENCES private_chats(id),
    user_id UUID NOT NULL REFERENCES users(id),
    type VARCHAR(20) NOT NULL,
    content VARCHAR(4000) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);
