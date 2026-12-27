
package org.anthony.murmur.messaging.domain.model;

import org.apache.commons.lang3.StringUtils;

public record ModerationResult(
    boolean approved,
    String reason
) {

    public ModerationResult {
        if (!approved && StringUtils.isBlank(reason)) {
            throw new IllegalArgumentException(
                "Reason is required when moderation is rejected"
            );
        }

        if (approved && reason != null) {
            throw new IllegalArgumentException(
                "Approved moderation cannot have a rejection reason"
            );
        }
    }
}
