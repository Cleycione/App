CREATE EXTENSION IF NOT EXISTS postgis;

CREATE TABLE users (
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    address VARCHAR(255),
    cpf VARCHAR(20) NOT NULL UNIQUE,
    profession VARCHAR(255),
    phone VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE user_preferences (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL UNIQUE REFERENCES users(id),
    theme VARCHAR(20) NOT NULL,
    font_size VARCHAR(20) NOT NULL,
    high_contrast BOOLEAN NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE trusted_devices (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL REFERENCES users(id),
    device_id VARCHAR(255) NOT NULL,
    trusted BOOLEAN NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE refresh_tokens (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL REFERENCES users(id),
    token VARCHAR(512) NOT NULL UNIQUE,
    expires_at TIMESTAMPTZ NOT NULL,
    revoked BOOLEAN NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE posts (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL REFERENCES users(id),
    status VARCHAR(20) NOT NULL,
    location_neighborhood VARCHAR(255),
    location_city VARCHAR(255),
    location_state VARCHAR(255),
    location_address VARCHAR(255),
    location_latitude DOUBLE PRECISION,
    location_longitude DOUBLE PRECISION,
    point geography(Point,4326),
    occurred_at TIMESTAMPTZ NOT NULL,
    species VARCHAR(20),
    size VARCHAR(20),
    color VARCHAR(100),
    characteristics VARCHAR(1000),
    observations VARCHAR(2000),
    has_collar BOOLEAN NOT NULL,
    injured BOOLEAN NOT NULL,
    injury_details VARCHAR(1000),
    contact_address VARCHAR(255),
    contact_phone VARCHAR(100),
    occurrence_type VARCHAR(20) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE INDEX idx_posts_point ON posts USING GIST(point);

CREATE TABLE post_photos (
    id UUID PRIMARY KEY,
    post_id UUID NOT NULL REFERENCES posts(id),
    url VARCHAR(1000) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE post_updates (
    id UUID PRIMARY KEY,
    post_id UUID NOT NULL REFERENCES posts(id),
    message VARCHAR(1000) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE owner_claims (
    id UUID PRIMARY KEY,
    post_id UUID NOT NULL REFERENCES posts(id),
    user_id UUID NOT NULL REFERENCES users(id),
    animal_name VARCHAR(255) NOT NULL,
    specific_characteristics VARCHAR(2000) NOT NULL,
    last_seen_info VARCHAR(1000) NOT NULL,
    proof_photo_url VARCHAR(1000),
    additional_info VARCHAR(2000),
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE donations (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL REFERENCES users(id),
    pet_name VARCHAR(255) NOT NULL,
    species VARCHAR(20) NOT NULL,
    size VARCHAR(20) NOT NULL,
    age_range VARCHAR(20) NOT NULL,
    location_neighborhood VARCHAR(255),
    location_city VARCHAR(255),
    location_state VARCHAR(255),
    location_address VARCHAR(255),
    location_latitude DOUBLE PRECISION,
    location_longitude DOUBLE PRECISION,
    point geography(Point,4326),
    dewormed BOOLEAN NOT NULL,
    neutered BOOLEAN NOT NULL,
    vaccinated BOOLEAN NOT NULL,
    has_preexisting_condition BOOLEAN NOT NULL,
    condition_details VARCHAR(1000),
    observations VARCHAR(2000),
    temperament VARCHAR(1000),
    good_with_kids BOOLEAN NOT NULL,
    good_with_pets BOOLEAN NOT NULL,
    donor_name VARCHAR(255) NOT NULL,
    donor_phone VARCHAR(100),
    donor_email VARCHAR(255),
    show_phone BOOLEAN NOT NULL,
    member_since TIMESTAMPTZ NOT NULL,
    status VARCHAR(20) NOT NULL,
    published_date TIMESTAMPTZ NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE INDEX idx_donations_point ON donations USING GIST(point);

CREATE TABLE donation_photos (
    id UUID PRIMARY KEY,
    donation_id UUID NOT NULL REFERENCES donations(id),
    url VARCHAR(1000) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE pets (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL REFERENCES users(id),
    name VARCHAR(255) NOT NULL,
    species VARCHAR(20) NOT NULL,
    breed VARCHAR(255),
    color VARCHAR(100),
    size VARCHAR(20),
    sex VARCHAR(20),
    age INT,
    photo_url VARCHAR(1000),
    is_lost BOOLEAN NOT NULL,
    lost_date DATE,
    last_seen_location VARCHAR(255),
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE health_cards (
    id UUID PRIMARY KEY,
    pet_id UUID NOT NULL UNIQUE REFERENCES pets(id),
    birth_date DATE,
    is_estimated_date BOOLEAN NOT NULL,
    is_castrated BOOLEAN NOT NULL,
    has_microchip BOOLEAN NOT NULL,
    microchip_code VARCHAR(255),
    address VARCHAR(255),
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE vaccines (
    id UUID PRIMARY KEY,
    health_card_id UUID NOT NULL REFERENCES health_cards(id),
    name VARCHAR(255) NOT NULL,
    applied_date DATE,
    next_dose DATE,
    notes VARCHAR(1000),
    proof_uploaded BOOLEAN NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE conditions (
    id UUID PRIMARY KEY,
    health_card_id UUID NOT NULL REFERENCES health_cards(id),
    name VARCHAR(255) NOT NULL,
    in_treatment BOOLEAN NOT NULL,
    medication VARCHAR(255),
    start_date DATE,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE caregivers (
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    photo_url VARCHAR(1000),
    rating DOUBLE PRECISION NOT NULL,
    review_count INT NOT NULL,
    location_neighborhood VARCHAR(255),
    location_city VARCHAR(255),
    location_state VARCHAR(255),
    location_address VARCHAR(255),
    location_latitude DOUBLE PRECISION,
    location_longitude DOUBLE PRECISION,
    point geography(Point,4326),
    verified BOOLEAN NOT NULL,
    accepts_emergency BOOLEAN NOT NULL,
    available BOOLEAN NOT NULL,
    experience VARCHAR(1000),
    availability VARCHAR(1000),
    rules VARCHAR(1000),
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE INDEX idx_caregivers_point ON caregivers USING GIST(point);

CREATE TABLE caregiver_photos (
    id UUID PRIMARY KEY,
    caregiver_id UUID NOT NULL REFERENCES caregivers(id),
    url VARCHAR(1000) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE caregiver_reviews (
    id UUID PRIMARY KEY,
    caregiver_id UUID NOT NULL REFERENCES caregivers(id),
    user_name VARCHAR(255) NOT NULL,
    rating DOUBLE PRECISION NOT NULL,
    comment VARCHAR(2000),
    date TIMESTAMPTZ NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE caregiver_pets_accepted (
    caregiver_id UUID NOT NULL REFERENCES caregivers(id),
    pets_accepted VARCHAR(20) NOT NULL
);

CREATE TABLE caregiver_size_accepted (
    caregiver_id UUID NOT NULL REFERENCES caregivers(id),
    size_accepted VARCHAR(20) NOT NULL
);

CREATE TABLE vet_clinics (
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    type VARCHAR(100) NOT NULL,
    photo_url VARCHAR(1000),
    rating DOUBLE PRECISION NOT NULL,
    review_count INT NOT NULL,
    location_neighborhood VARCHAR(255),
    location_city VARCHAR(255),
    location_state VARCHAR(255),
    location_address VARCHAR(255),
    location_latitude DOUBLE PRECISION,
    location_longitude DOUBLE PRECISION,
    point geography(Point,4326),
    emergency24h BOOLEAN NOT NULL,
    accepts_emergency BOOLEAN NOT NULL,
    description VARCHAR(2000),
    phone VARCHAR(100),
    show_phone BOOLEAN NOT NULL,
    hours VARCHAR(1000),
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE INDEX idx_vet_clinics_point ON vet_clinics USING GIST(point);

CREATE TABLE vet_clinics_specialties (
    vet_clinic_id UUID NOT NULL REFERENCES vet_clinics(id),
    specialties VARCHAR(255) NOT NULL
);

CREATE TABLE vet_photos (
    id UUID PRIMARY KEY,
    vet_clinic_id UUID NOT NULL REFERENCES vet_clinics(id),
    url VARCHAR(1000) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE vet_reviews (
    id UUID PRIMARY KEY,
    vet_clinic_id UUID NOT NULL REFERENCES vet_clinics(id),
    user_name VARCHAR(255) NOT NULL,
    rating DOUBLE PRECISION NOT NULL,
    comment VARCHAR(2000),
    date TIMESTAMPTZ NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE partners (
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    category VARCHAR(100) NOT NULL,
    logo_url VARCHAR(1000),
    rating DOUBLE PRECISION NOT NULL,
    review_count INT NOT NULL,
    location_neighborhood VARCHAR(255),
    location_city VARCHAR(255),
    location_state VARCHAR(255),
    location_address VARCHAR(255),
    location_latitude DOUBLE PRECISION,
    location_longitude DOUBLE PRECISION,
    point geography(Point,4326),
    description VARCHAR(2000),
    phone VARCHAR(100),
    show_phone BOOLEAN NOT NULL,
    hours VARCHAR(1000),
    delivery BOOLEAN NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE INDEX idx_partners_point ON partners USING GIST(point);

CREATE TABLE products (
    id UUID PRIMARY KEY,
    partner_id UUID NOT NULL REFERENCES partners(id),
    name VARCHAR(255) NOT NULL,
    category VARCHAR(255) NOT NULL,
    price NUMERIC(12,2) NOT NULL,
    availability BOOLEAN NOT NULL,
    image_url VARCHAR(1000),
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE partner_reviews (
    id UUID PRIMARY KEY,
    partner_id UUID NOT NULL REFERENCES partners(id),
    user_name VARCHAR(255) NOT NULL,
    rating DOUBLE PRECISION NOT NULL,
    comment VARCHAR(2000),
    date TIMESTAMPTZ NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE wallets (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL UNIQUE REFERENCES users(id),
    balance INT NOT NULL,
    total_earned INT NOT NULL,
    total_redeemed INT NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE wallet_transactions (
    id UUID PRIMARY KEY,
    wallet_id UUID NOT NULL REFERENCES wallets(id),
    type VARCHAR(20) NOT NULL,
    description VARCHAR(255) NOT NULL,
    amount INT NOT NULL,
    date TIMESTAMPTZ NOT NULL,
    case_id UUID,
    partner_name VARCHAR(255),
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE coupons (
    id UUID PRIMARY KEY,
    wallet_id UUID NOT NULL REFERENCES wallets(id),
    code VARCHAR(255) NOT NULL UNIQUE,
    partner_name VARCHAR(255) NOT NULL,
    discount VARCHAR(50) NOT NULL,
    valid_until DATE NOT NULL,
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE chat_messages (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL REFERENCES users(id),
    user_name VARCHAR(255) NOT NULL,
    user_avatar VARCHAR(1000),
    message VARCHAR(4000) NOT NULL,
    timestamp TIMESTAMPTZ NOT NULL,
    image_url VARCHAR(1000),
    is_pinned BOOLEAN NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE chat_messages_mentions (
    chat_message_id UUID NOT NULL REFERENCES chat_messages(id),
    mentions VARCHAR(255) NOT NULL
);

CREATE TABLE user_mentions (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL REFERENCES users(id),
    message_id UUID NOT NULL REFERENCES chat_messages(id),
    read BOOLEAN NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE notifications (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL REFERENCES users(id),
    type VARCHAR(20) NOT NULL,
    title VARCHAR(255) NOT NULL,
    message VARCHAR(2000) NOT NULL,
    time TIMESTAMPTZ NOT NULL,
    read BOOLEAN NOT NULL,
    image_url VARCHAR(1000),
    priority VARCHAR(20) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);
