package W;

import O.K;
import android.view.Surface;
import androidx.camera.core.C1422i;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements R.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f8675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s.a f8676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1422i f8678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1422i f8679e;

    public /* synthetic */ r(s sVar, s.a aVar, int i10, C1422i c1422i, C1422i c1422i2) {
        this.f8675a = sVar;
        this.f8676b = aVar;
        this.f8677c = i10;
        this.f8678d = c1422i;
        this.f8679e = c1422i2;
    }

    @Override // R.a, p301t.a
    public final ListenableFuture apply(Object obj) {
        s.a aVar = this.f8676b;
        Surface surface = (Surface) obj;
        s sVar = this.f8675a;
        sVar.getClass();
        surface.getClass();
        try {
            aVar.d();
            t tVar = new t(surface, sVar.f8685f, this.f8677c, sVar.f8686g.f(), this.f8678d, this.f8679e, sVar.f8681b);
            tVar.f8709k.f28629b.c(new o(aVar, 1), androidx.camera.core.impl.utils.executor.a.a());
            D0.f.g("Consumer can only be linked once.", aVar.f8698r == null);
            aVar.f8698r = tVar;
            return R.g.c(tVar);
        } catch (K.a e10) {
            R.g.a aVar2 = R.g.f6424a;
            return new R.j.a(e10);
        }
    }
}
