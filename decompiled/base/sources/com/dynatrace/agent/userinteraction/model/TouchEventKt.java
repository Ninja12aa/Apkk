package com.dynatrace.agent.userinteraction.model;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TouchEvent.kt */
/* loaded from: classes.dex */
public final class TouchEventKt {
    public static /* synthetic */ List filterDistantTouches$default(List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 100;
        }
        return filterDistantTouches(list, i);
    }

    public static final List filterDistantTouches(List list, int i) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        Object first = CollectionsKt.first(list);
        int i2 = 0;
        for (Object obj : CollectionsKt.drop(list, 1)) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TouchEvent touchEvent = (TouchEvent) obj;
            TouchEvent touchEvent2 = (TouchEvent) first;
            if (Math.hypot(touchEvent2.getX() - touchEvent.getX(), touchEvent2.getY() - touchEvent.getY()) >= i) {
                first = touchEvent;
            } else {
                mutableList.remove(touchEvent);
            }
            i2 = i3;
        }
        return mutableList;
    }
}
