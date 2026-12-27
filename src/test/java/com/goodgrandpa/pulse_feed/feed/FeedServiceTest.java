package com.goodgrandpa.pulse_feed.feed;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FeedServiceTest {
    private final FeedService feedService = new FeedService();

    @Test
    void returnsAllItemsWhenSourceIsNullOrBlank() {
        List<FeedItem> nullResult =  feedService.getFeedItems(null);
        List<FeedItem> blankResult = feedService.getFeedItems(" ");

        assertEquals(3, nullResult.size());
        assertEquals(3, blankResult.size());
    }

    @Test
    void filtersBySourceCaseInsensitively() {
        List<FeedItem> filteredList = feedService.getFeedItems("HN");

        assertEquals(1, filteredList.size());
        assertEquals("hn", filteredList.getFirst().source());
    }

    @Test
    void returnsEmptyListForUnknownSource() {
        List<FeedItem> unknown = feedService.getFeedItems("reddit");

        assertTrue(unknown.isEmpty());
    }
}
