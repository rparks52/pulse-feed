package com.goodgrandpa.pulse_feed.feed;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FeedServiceTest {
    private FeedService feedService;
    private record FakeAdapter(String sourceName, List<FeedItem> feedItems) implements FeedAdapter {

        @Override
        public List<FeedItem> fetchLatest(int limit) {
            return feedItems;
        }
    }

    @BeforeEach
    public void setUp() {
        FeedItem olderHn = new FeedItem(
                "1",
                "hn",
                "alice",
                "Older HN Story",
                "\"https://news.ycombinator.com/item?id=1",
                Instant.parse("2026-12-27T10:00:00Z")
        );
        FeedItem newerReddit = new FeedItem(
                "2",
                "reddit",
                "bob",
                "Newer Reddit Post",
                "https://reddit.com/r/java/2",
                Instant.parse("2026-12-27T12:00:00Z")
        );

        FeedAdapter hnAdapter = new FakeAdapter("hn", List.of(olderHn));
        FeedAdapter redditAdapter = new FakeAdapter("reddit", List.of(newerReddit));

        feedService = new FeedService(List.of(hnAdapter, redditAdapter));
    }

    @Test
    void returnsAllItemsWhenSourceIsNullOrBlank() {
        List<FeedItem> feedItems = feedService.getFeedItems(null);

        assertEquals(2, feedItems.size());
        assertEquals("Newer Reddit Post", feedItems.get(0).title());
        assertEquals("Older HN Story", feedItems.get(1).title());
    }

    @Test
    void filtersBySourceCaseInsensitively() {
        List<FeedItem> filteredList = feedService.getFeedItems("HN");

        assertEquals(1, filteredList.size());
        assertEquals("hn", filteredList.getFirst().source());
    }

    @Test
    void returnsEmptyListForUnknownSource() {
        List<FeedItem> unknown = feedService.getFeedItems("unknown");

        assertTrue(unknown.isEmpty());
    }
}
