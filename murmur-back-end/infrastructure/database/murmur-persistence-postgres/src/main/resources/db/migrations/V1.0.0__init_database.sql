
-- =========================================
-- USERS
-- =========================================

CREATE TABLE users
(
    id UUID PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    email VARCHAR(255) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uq_users_username UNIQUE (username),
    CONSTRAINT uq_users_email UNIQUE (email),
    CONSTRAINT chk_users_username CHECK (LENGTH(BTRIM(username)) > 0),
    CONSTRAINT chk_users_email CHECK (LENGTH(BTRIM(email)) > 0)
);

-- =========================================
-- CONVERSATIONS
-- =========================================

CREATE TABLE conversations
(
    id UUID PRIMARY KEY,
    created_by UUID NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_conversation_creator FOREIGN KEY(created_by) REFERENCES users(id)
);

-- =========================================
-- CONVERSATION PARTICIPANTS
-- =========================================

CREATE TABLE conversation_participants
(
    conversation_id UUID NOT NULL,
    participant_id UUID NOT NULL,
    PRIMARY KEY(conversation_id, participant_id),
    CONSTRAINT fk_participant_conversation FOREIGN KEY(conversation_id) REFERENCES conversations(id) ON DELETE CASCADE,
    CONSTRAINT fk_participant_user FOREIGN KEY(participant_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE INDEX idx_conversation_participants_user ON conversation_participants(participant_id);

-- =========================================
-- MESSAGES
-- =========================================

CREATE TABLE messages
(
    id UUID PRIMARY KEY,
    sender_id UUID NOT NULL,
    conversation_id UUID NOT NULL,
    content TEXT NOT NULL,
    timestamp BIGINT NOT NULL,
    CONSTRAINT fk_message_conversation FOREIGN KEY(conversation_id) REFERENCES conversations(id) ON DELETE CASCADE,
    CONSTRAINT fk_message_sender FOREIGN KEY(sender_id) REFERENCES users(id),
    CONSTRAINT fk_message_sender_participant FOREIGN KEY(conversation_id, sender_id) REFERENCES conversation_participants(conversation_id, participant_id),
    CONSTRAINT chk_message_content CHECK (LENGTH(BTRIM(content)) > 0),
    CONSTRAINT chk_message_timestamp CHECK (timestamp >= 0)
);

CREATE INDEX idx_messages_conversation_timestamp ON messages(conversation_id, timestamp DESC, id DESC);

CREATE INDEX idx_messages_sender ON messages(sender_id);

-- =========================================
-- BLOCKED WORDS
-- =========================================
CREATE TABLE blocked_words
(
    id UUID PRIMARY KEY,
    word VARCHAR(100) NOT NULL,
    reason VARCHAR(255) NOT NULL,
    CONSTRAINT chk_blocked_word_not_empty CHECK (LENGTH(BTRIM(word)) > 0),
    CONSTRAINT chk_blocked_word_reason CHECK (LENGTH(BTRIM(reason)) > 0),
    CONSTRAINT uq_blocked_word UNIQUE (word)
);
