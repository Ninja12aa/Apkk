package com.google.android.gms.internal.measurement;

import java.util.concurrent.Executor;
import java.util.logging.Level;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Ka {
    public static final void a(final Level level, Executor executor, final Exception exc, final String str, final Object... objArr) {
        Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.measurement.Ja
            @Override // java.lang.Runnable
            public final void run() {
                tg tgVar = Ha.f17465a;
                F f10 = tgVar.f18108a;
                Level level2 = level;
                boolean zB = f10.b(level2);
                C1584c0.f17928a.c().a(f10.a(), level2, zB);
                ((qg) ((qg) (!zB ? tg.f18395b : new rg(tgVar, level2, false)).b(exc)).f()).a(str, objArr);
            }
        };
        int i10 = dg.f17970a;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Uf ufB = Cf.b();
        Vf vfB = ufB.f17749b;
        if (vfB == null || vfB == Kf.f17535g) {
            vfB = Hf.b(ufB);
        }
        executor.execute(new cg(new p174kotlin.jvm.internal.I(), vfB, runnable));
    }
}
