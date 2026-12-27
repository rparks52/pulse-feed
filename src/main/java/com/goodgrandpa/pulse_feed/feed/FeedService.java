package com.goodgrandpa.pulse_feed.feed;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class FeedService {
    private final List<FeedAdapter> feedAdapters;
    private static final int DEFAULT_FEED_LIMIT = 10;

    public FeedService(List<FeedAdapter> feedAdapters) {
        this.feedAdapters = feedAdapters;
    }

    public List<FeedItem> getFeedItems(String source) {
        List<FeedItem> feedItems = new ArrayList<>();
        if(source == null || source.isBlank()) {
            for (FeedAdapter feedAdapter : feedAdapters) {
                feedItems.addAll(feedAdapter.fetchLatest(DEFAULT_FEED_LIMIT));
            }
        } else {
            FeedAdapter fd = feedAdapters.stream().filter(f -> f.sourceName().equalsIgnoreCase(source.trim())).findFirst().orElse(null);
            if (fd != null) {
                feedItems.addAll(fd.fetchLatest(DEFAULT_FEED_LIMIT));
            }
        }
        if (!feedItems.isEmpty()) {
            feedItems.sort(Comparator.comparing(FeedItem::publishedAt).reversed());
        }
        return feedItems;

    }

}
