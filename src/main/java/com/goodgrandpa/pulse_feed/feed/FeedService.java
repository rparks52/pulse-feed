package com.goodgrandpa.pulse_feed.feed;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class FeedService {
    private final List<FeedItem> feedItems = List.of(
            new FeedItem(UUID.randomUUID().toString(), "bluesky", "randall", "Test1", "https://bluesky.com", Instant.now().minusSeconds(100)),
            new FeedItem(UUID.randomUUID().toString(), "bluesky", "joe", "Test2", "https://bluesky.com", Instant.now().minusSeconds(500)),
            new FeedItem(UUID.randomUUID().toString(), "hn", "mama", "Test3", "https://hn.com", Instant.now().minusSeconds(1000))
    );

    public List<FeedItem> getFeedItems(String source) {
        if(source == null || source.isBlank())
            return feedItems;

        return feedItems.stream().filter(item -> item.source().equalsIgnoreCase(source)).collect(Collectors.toList());
    }

}
