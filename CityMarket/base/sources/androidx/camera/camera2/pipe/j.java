package androidx.camera.camera2.pipe;

import F.F;
import G.C0628f;
import android.os.Trace;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraPipe.kt */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final p300se.c f13288a = p300se.b.b(0);

    @NotNull
    public static final i a(@NotNull h.e config) {
        Intrinsics.checkNotNullParameter(config, "config");
        h.f13134a.getClass();
        Intrinsics.checkNotNullParameter(config, "config");
        C0628f c0628f = C0628f.f2334a;
        try {
            Trace.beginSection("CameraPipe");
            F.o oVar = new F.o();
            oVar.f1854a = new F.i(config);
            oVar.f1855b = new F(config.f13145b);
            dagger.internal.c.a(oVar.f1854a, F.i.class);
            dagger.internal.c.a(oVar.f1855b, F.class);
            return new i(new F.t(oVar.f1854a, oVar.f1855b));
        } finally {
            Trace.endSection();
        }
    }
}
