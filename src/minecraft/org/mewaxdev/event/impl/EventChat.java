package org.mewaxdev.event.impl;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.mewaxdev.event.Event;

@Getter
@Setter
@AllArgsConstructor
public class EventChat extends Event {
    private String message;
}
