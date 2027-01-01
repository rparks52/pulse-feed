package com.goodgrandpa.pulse_feed.feed;

import java.time.Instant;

public record FeedItem(String id,
                       String source,
                       String author,
                       String title,
                       String url,
                       Instant publishedAt,
                       Integer scoreCount,
                       Integer commentCount) {
}
