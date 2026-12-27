package org.anthony.murmur.messaging.application.port.out;

import java.util.Locale;

public interface BlockedWordOutputPort {

    boolean isBlockedWord(String word);

    boolean containsBlockedWord(String content);
}
