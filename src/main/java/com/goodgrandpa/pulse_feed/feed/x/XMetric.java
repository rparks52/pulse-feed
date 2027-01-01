package com.goodgrandpa.pulse_feed.feed.x;

import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public record XMetric(Integer likeCount,
                      Integer retweetCount,
                      Integer replyCount,
                      Integer quoteCount,
                      Integer bookmarkCount,
                      Integer impressionCount) {
}
