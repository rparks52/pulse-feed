package com.goodgrandpa.pulse_feed.feed.hn;

public record HnStory(long id,
                      String by,
                      String title,
                      String url,
                      long time,
                      Integer score,
                      Integer descendants) {
}
