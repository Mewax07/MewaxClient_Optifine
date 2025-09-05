package org.mewaxdev.event.impl;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.network.Packet;
import org.mewaxdev.event.Event;

@Getter
@Setter
@AllArgsConstructor
public class EventPacket extends Event {
    private Packet<?> packet;
}
