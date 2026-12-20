package androidx.camera.camera2.impl;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f11910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f11911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f11912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f11913d;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f11910a = timeUnit.toNanos(1L);
        f11911b = timeUnit.toNanos(1L);
        f11912c = timeUnit.toNanos(5L);
        f11913d = timeUnit.toNanos(2L);
    }
}
