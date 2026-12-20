package Ae;

import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import p395ye.C3393f;
import p395ye.D;

/* JADX INFO: compiled from: Tasks.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final String f194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final d f199f;

    static {
        String property;
        int i10 = D.f38070a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f194a = property;
        f195b = C3393f.b("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i11 = D.f38070a;
        if (i11 < 2) {
            i11 = 2;
        }
        f196c = C3393f.c("kotlinx.coroutines.scheduler.core.pool.size", i11, 1, 0, 8);
        f197d = C3393f.c("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        f198e = TimeUnit.SECONDS.toNanos(C3393f.b("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f199f = d.f189a;
    }
}
