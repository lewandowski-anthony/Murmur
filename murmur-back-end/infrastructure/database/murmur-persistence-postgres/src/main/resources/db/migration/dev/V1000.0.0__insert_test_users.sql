-- =============================================
-- MURMUR - DEVELOPMENT TEST DATA
-- =============================================

-- Users
INSERT INTO users (id, username, email, created_at)
VALUES ('11111111-1111-1111-1111-111111111111', 'alice', 'alice@murmur.local', CURRENT_TIMESTAMP),
       ('22222222-2222-2222-2222-222222222222', 'bob', 'bob@murmur.local', CURRENT_TIMESTAMP),
       ('33333333-3333-3333-3333-333333333333', 'charlie', 'charlie@murmur.local', CURRENT_TIMESTAMP);

-- Conversation
INSERT INTO conversations (id, created_by, created_at)
VALUES ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', '11111111-1111-1111-1111-111111111111', CURRENT_TIMESTAMP);

-- Conversation participants
INSERT INTO conversation_participants (conversation_id, participant_id)
VALUES ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', '11111111-1111-1111-1111-111111111111'),
       ('aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', '22222222-2222-2222-2222-222222222222');

-- Messages
INSERT INTO messages (id, sender_id, conversation_id, content, timestamp)
VALUES ('bbbbbbbb-bbbb-bbbb-bbbb-bbbbbbbbbbbb', '11111111-1111-1111-1111-111111111111', 'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', 'Salut Bob !', 1760000000000),
       ('cccccccc-cccc-cccc-cccc-cccccccccccc', '22222222-2222-2222-2222-222222222222', 'aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa', 'Salut Alice !', 1760000001000);

-- Blocked words
INSERT INTO blocked_words (id, word, reason)
VALUES ('dddddddd-dddd-dddd-dddd-dddddddddddd', 'badword', 'Inappropriate language'),
       ('eeeeeeee-eeee-eeee-eeee-eeeeeeeeeeee', 'spamword', 'Spam content');
