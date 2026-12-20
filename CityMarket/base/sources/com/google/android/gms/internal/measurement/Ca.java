package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Ca {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f17321a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Ba f17322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Ba f17323c;

    public static void a(boolean z10, String str, Object... objArr) {
        if (!z10) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }
}
