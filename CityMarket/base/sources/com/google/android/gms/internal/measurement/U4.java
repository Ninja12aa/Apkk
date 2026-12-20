package com.google.android.gms.internal.measurement;

import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class U4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile U4 f17733b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList f17734a = new CopyOnWriteArrayList();

    private U4() {
    }

    public static U4 a() {
        if (f17733b == null) {
            synchronized (U4.class) {
                try {
                    if (f17733b == null) {
                        f17733b = new U4();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17733b;
    }
}
