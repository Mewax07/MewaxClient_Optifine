package org.mewaxdev.event;

import java.util.ArrayList;

public class Event {
	public Event call() {
		
		final ArrayList<EventData> dataList = EventManager.get(this.getClass());
		
		if (dataList != null) {
			for(EventData data : dataList) {
				try {
					data.target.invoke(data.source, this);
				} catch(Exception e) {
					e.printStackTrace();
				}
			}
		}
		
		return this;
	}
	
	public boolean cancelled;
    public EventType type;
    public EventDirection direction;

    public boolean isCancelled() {
        return cancelled;
    }

    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    public EventType getType() {
        return type;
    }

    public void setType(EventType type) {
        this.type = type;
    }

    public EventDirection getDirection() {
        return direction;
    }

    public void setDirection(EventDirection direction) {
        this.direction = direction;
    }

    public boolean isPre() {
        if (type == null) {
            return false;
        }

        return type == EventType.PRE;
    }

    public boolean isPost() {
        if (type == null) {
            return false;
        }

        return type == EventType.POST;
    }

    public boolean isInComing() {
        if (type == null) {
            return false;
        }

        return direction == EventDirection.INCOMING;
    }

    public boolean isOutGoing() {
        if (type == null) {
            return false;
        }

        return direction == EventDirection.OUTGOING;
    }
}
