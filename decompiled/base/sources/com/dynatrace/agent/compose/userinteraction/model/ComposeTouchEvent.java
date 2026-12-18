package com.dynatrace.agent.compose.userinteraction.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ComposeTouchEvent.kt */
/* loaded from: classes.dex */
public final class ComposeTouchEvent {
    private final ComposeElementInfo hitElementInfo;
    private final List overlappedElementsInfo;

    public final ComposeElementInfo component1() {
        return this.hitElementInfo;
    }

    public final List<ComposeElementInfo> component2() {
        return this.overlappedElementsInfo;
    }

    public final ComposeTouchEvent copy(ComposeElementInfo hitElementInfo, List<ComposeElementInfo> overlappedElementsInfo) {
        Intrinsics.checkNotNullParameter(hitElementInfo, "hitElementInfo");
        Intrinsics.checkNotNullParameter(overlappedElementsInfo, "overlappedElementsInfo");
        return new ComposeTouchEvent(hitElementInfo, overlappedElementsInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComposeTouchEvent)) {
            return false;
        }
        ComposeTouchEvent composeTouchEvent = (ComposeTouchEvent) obj;
        return Intrinsics.areEqual(this.hitElementInfo, composeTouchEvent.hitElementInfo) && Intrinsics.areEqual(this.overlappedElementsInfo, composeTouchEvent.overlappedElementsInfo);
    }

    public int hashCode() {
        return (this.hitElementInfo.hashCode() * 31) + this.overlappedElementsInfo.hashCode();
    }

    public String toString() {
        return "ComposeTouchEvent(hitElementInfo=" + this.hitElementInfo + ", overlappedElementsInfo=" + this.overlappedElementsInfo + ')';
    }

    public ComposeTouchEvent(ComposeElementInfo hitElementInfo, List<ComposeElementInfo> overlappedElementsInfo) {
        Intrinsics.checkNotNullParameter(hitElementInfo, "hitElementInfo");
        Intrinsics.checkNotNullParameter(overlappedElementsInfo, "overlappedElementsInfo");
        this.hitElementInfo = hitElementInfo;
        this.overlappedElementsInfo = overlappedElementsInfo;
    }

    public final ComposeElementInfo getHitElementInfo() {
        return this.hitElementInfo;
    }

    public final List<ComposeElementInfo> getOverlappedElementsInfo() {
        return this.overlappedElementsInfo;
    }
}
