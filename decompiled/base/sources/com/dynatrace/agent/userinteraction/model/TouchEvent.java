package com.dynatrace.agent.userinteraction.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: TouchEvent.kt */
/* loaded from: classes.dex */
public final class TouchEvent {
    private final TouchAction action;
    private final float x;
    private final float y;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TouchEvent)) {
            return false;
        }
        TouchEvent touchEvent = (TouchEvent) obj;
        return this.action == touchEvent.action && Float.compare(this.x, touchEvent.x) == 0 && Float.compare(this.y, touchEvent.y) == 0;
    }

    public int hashCode() {
        return (((this.action.hashCode() * 31) + Float.hashCode(this.x)) * 31) + Float.hashCode(this.y);
    }

    public String toString() {
        return "TouchEvent(action=" + this.action + ", x=" + this.x + ", y=" + this.y + ')';
    }

    public TouchEvent(TouchAction action, float f, float f2) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.action = action;
        this.x = f;
        this.y = f2;
    }

    public final TouchAction getAction() {
        return this.action;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }
}
