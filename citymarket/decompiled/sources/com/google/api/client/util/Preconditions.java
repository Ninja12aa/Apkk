package com.google.api.client.util;

/* loaded from: classes2.dex */
public final class Preconditions {
    private Preconditions() {
    }

    public static void checkArgument(boolean z10) {
        com.google.common.base.Preconditions.checkArgument(z10);
    }

    public static <T> T checkNotNull(T t10) {
        return (T) com.google.common.base.Preconditions.checkNotNull(t10);
    }

    public static void checkState(boolean z10) {
        com.google.common.base.Preconditions.checkState(z10);
    }

    public static void checkArgument(boolean z10, Object obj) {
        com.google.common.base.Preconditions.checkArgument(z10, obj);
    }

    public static <T> T checkNotNull(T t10, Object obj) {
        return (T) com.google.common.base.Preconditions.checkNotNull(t10, obj);
    }

    public static void checkState(boolean z10, Object obj) {
        com.google.common.base.Preconditions.checkState(z10, obj);
    }

    public static void checkArgument(boolean z10, String str, Object... objArr) {
        com.google.common.base.Preconditions.checkArgument(z10, str, objArr);
    }

    public static <T> T checkNotNull(T t10, String str, Object... objArr) {
        return (T) com.google.common.base.Preconditions.checkNotNull((Object) t10, str, objArr);
    }

    public static void checkState(boolean z10, String str, Object... objArr) {
        com.google.common.base.Preconditions.checkState(z10, str, objArr);
    }
}
