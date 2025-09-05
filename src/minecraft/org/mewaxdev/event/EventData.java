package org.mewaxdev.event;

import java.lang.reflect.Method;

public class EventData {
	public final Object source;
	public final Method target;
	public final byte priority;
	
	public EventData(Object sources, Method targets, byte prioritys) {
		this.source = sources;
		this.target = targets;
		this.priority = prioritys;
	}
}
