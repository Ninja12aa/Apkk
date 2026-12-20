package com.google.android.gms.internal.measurement;

import android.annotation.SuppressLint;
import java.util.HashMap;
import java.util.Random;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"TikTok.UnpropagatedTraceOnStartActivity"})
public final class dg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f17970a = 0;

    static {
        Math.abs(new Random().nextInt());
        new HashMap();
    }

    @NotNull
    public static final Zf a(@NotNull com.google.common.util.concurrent.i asyncCallable) {
        Intrinsics.checkNotNullParameter(asyncCallable, "asyncCallable");
        Uf ufB = Cf.b();
        Vf vfB = ufB.f17749b;
        if (vfB == null || vfB == Kf.f17535g) {
            vfB = Hf.b(ufB);
        }
        return new Zf(vfB, asyncCallable);
    }

    @NotNull
    public static final bg b(@NotNull com.google.common.util.concurrent.j asyncFunction) {
        Intrinsics.checkNotNullParameter(asyncFunction, "asyncFunction");
        Uf ufB = Cf.b();
        Vf vfB = ufB.f17749b;
        if (vfB == null || vfB == Kf.f17535g) {
            vfB = Hf.b(ufB);
        }
        return new bg(vfB, asyncFunction);
    }
}
