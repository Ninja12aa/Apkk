package B;

import android.util.Log;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.core.h0;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UseCaseCameraConfig_ProvideUseCaseGraphContextFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class u implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dagger.internal.d<p364x.l> f299b;

    private u(t tVar, dagger.internal.d<p364x.l> dVar) {
        this.f298a = tVar;
        this.f299b = dVar;
    }

    public static y a(t tVar, p364x.l cameraStateAdapter) {
        tVar.getClass();
        Intrinsics.checkNotNullParameter(cameraStateAdapter, "cameraStateAdapter");
        String str = C1306c.f12063a;
        if (h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "Prepared UseCaseGraphContext (Deferred)");
        }
        return new y(new q(tVar, 0), cameraStateAdapter, tVar.f294b, new r(tVar, 0), null, 16, null);
    }

    @Override // Yc.a
    public final Object get() {
        return a(this.f298a, this.f299b.get());
    }
}
