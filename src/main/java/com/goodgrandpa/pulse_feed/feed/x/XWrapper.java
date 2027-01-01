package com.goodgrandpa.pulse_feed.feed.x;

import java.util.List;

public record XWrapper(List<XStory> data, XIncludes includes) {
    public XWrapper {
        if (data == null) {
            data = List.of();
        }
        if (includes == null) {
            includes = new XIncludes(null);
        }
    }
}

