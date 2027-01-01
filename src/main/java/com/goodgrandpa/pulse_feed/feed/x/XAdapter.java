package com.goodgrandpa.pulse_feed.feed.x;

import com.goodgrandpa.pulse_feed.feed.FeedAdapter;
import com.goodgrandpa.pulse_feed.feed.FeedItem;
import com.goodgrandpa.pulse_feed.user.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class XAdapter implements FeedAdapter {
    private final RestClient client;
    private final List<String> DEFAULT_TWEET_FIELDS = List.of("author_id", "created_at", "public_metrics");
    private final List<String> DEFAULT_USER_FIELDS = List.of("name", "username", "profile_image_url", "verified");
    private final String BASE_URL = "https://x.com";

    public XAdapter(RestClient.Builder clientBuilder,
                    @Value("${x.api.base-url}") String baseUrl,
                    @Value("${x.api.bearer-token}") String bearerToken,
                    @Value("${x.api.auth.header}") String authHeader) {
        this.client = clientBuilder
                .baseUrl(baseUrl)
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + bearerToken)
                .defaultHeader("X-Auth-Method",  authHeader )
                .build();
    }

    @Override
    public String sourceName() {
        return "x";
    }

    @Override
    public List<FeedItem> fetchLatest(int limit) {
        List<FeedItem> feedItems = new ArrayList<>();
        User user = new User(1, "Randall", "Parks", 0);
        XWrapper response = client.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/users/{userId}/timelines/reverse_chronological")
                        .queryParam("tweet.fields", String.join(",", DEFAULT_TWEET_FIELDS))
                        .queryParam("user.fields", String.join(",", DEFAULT_USER_FIELDS))
                        .queryParam("expansions", "author_id")
                        .build(user.xId()))
                .retrieve()
                .body(XWrapper.class);


        if(response == null) {
            return List.of();
        }

        Map<String, XUser> userById = response.includes().users().stream().collect(Collectors.toMap(XUser::id, Function.identity()));

        return response.data().stream()
                .map(story -> new FeedItem(
                        story.id(),
                        sourceName(),
                        authorName(story, userById),
                        story.text(),
                        postUrl(story, userById),
                        story.created_at(),
                        Optional.ofNullable(story.public_metrics()).map(XMetric::likeCount).orElse(null),
                        Optional.ofNullable(story.public_metrics()).map(XMetric::replyCount).orElse(null)
                )).toList();

    }

    private String authorName(XStory story, Map<String, XUser> userById) {
        return Optional.ofNullable(userById.get(story.author_id())).map(XUser::username).orElse(story.author_id());
    }

    private String postUrl(XStory story, Map<String, XUser> userById) {
        return BASE_URL + "/%s/status/%s".formatted(authorName(story, userById), story.id());
    }
}
