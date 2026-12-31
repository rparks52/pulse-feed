package com.goodgrandpa.pulse_feed.feed.x;

import java.util.ArrayList;
import java.util.List;

public record XIncludes(List<XUser> users) {
    public XIncludes {
        if (users == null) {
            users = List.of();
        }
    }
}
