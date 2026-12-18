package com.squareup.wire.internal;

import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class Internal {
    public static final List immutableCopyOf(String str, List list) {
        return Internal__InternalKt.immutableCopyOf(str, list);
    }

    public static final Map immutableCopyOf(String str, Map map) {
        return Internal__InternalKt.immutableCopyOf(str, map);
    }

    public static final String sanitize(String str) {
        return Internal__InternalKt.sanitize(str);
    }

    public static final String sanitize(List list) {
        return Internal__InternalKt.sanitize(list);
    }
}
