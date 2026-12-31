package com.goodgrandpa.pulse_feed.feed.x;

import java.time.Instant;
import java.util.List;

public record XStory(String id,
                     String author_id,
                     List<String> editedTweetIds,
                     XMetric public_metrics,
                     String text,
                     Instant created_at
                     ) {
}


