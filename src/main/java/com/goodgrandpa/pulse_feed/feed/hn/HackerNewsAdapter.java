package com.goodgrandpa.pulse_feed.feed.hn;

import com.goodgrandpa.pulse_feed.feed.FeedAdapter;
import com.goodgrandpa.pulse_feed.feed.FeedItem;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Component
public class HackerNewsAdapter implements FeedAdapter {
    private final RestClient client;

    public HackerNewsAdapter(RestClient.Builder clientBuilder) {
        this.client = clientBuilder.baseUrl("https://hacker-news.firebaseio.com/v0").build();
    }

    @Override
    public String sourceName() {
        return "hn";
    }

    @Override
    public List<FeedItem> fetchLatest(int limit) {
        List<FeedItem> feedItems = new ArrayList<>();

        Long[] ids = client.get()
                .uri("/topstories.json")
                .retrieve()
                .body(Long[].class);
        if (ids != null) {
            for (int i = 0; i < Math.min(limit, ids.length); i++) {
                HnStory story = client.get()
                        .uri("/item/{id}.json", ids[i])
                        .retrieve()
                        .body(HnStory.class);
                if (story != null) {
                    feedItems.add(toFeedItem(story));
                }
            }
        }
        return  feedItems;
    }

    private FeedItem toFeedItem(HnStory story) {
        String url = (story.url() == null || story.url().isBlank())
                ? "https://news.ycombinator.com/item?id=" + story.id()
                : story.url();
        return new FeedItem(
                String.valueOf(story.id()),
                sourceName(),
                story.by(),
                story.title(),
                url,
                Instant.ofEpochSecond(story.time()),
                story.score(),
                story.descendants()
        );
    }

}
