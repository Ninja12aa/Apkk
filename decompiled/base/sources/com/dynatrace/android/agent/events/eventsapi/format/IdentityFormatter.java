package com.dynatrace.android.agent.events.eventsapi.format;

/* loaded from: classes.dex */
public class IdentityFormatter<T> implements Formatter<T, T> {
    @Override // com.dynatrace.android.agent.events.eventsapi.format.Formatter
    public T format(T t) {
        return t;
    }
}
