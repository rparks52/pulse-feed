package com.goodgrandpa.pulse_feed.feed;

import java.util.List;

public interface FeedAdapter {
    String sourceName();
    List<FeedItem> fetchLatest(int limit);
}
