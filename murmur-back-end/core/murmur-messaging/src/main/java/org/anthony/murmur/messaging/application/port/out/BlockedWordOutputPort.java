package org.anthony.murmur.messaging.application.port.out;

public interface BlockedWordOutputPort {

    boolean isBlockedWord(String word);

    boolean containsBlockedWord(String content);
}
