package N;

import android.view.Surface;
import androidx.camera.core.y0;

/* JADX INFO: renamed from: N.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0909o implements D0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4807b;

    public /* synthetic */ C0909o(Object obj, int i10) {
        this.f4806a = i10;
        this.f4807b = obj;
    }

    @Override // D0.a
    public final void accept(Object obj) {
        Object obj2 = this.f4807b;
        switch (this.f4806a) {
            case 0:
                I i10 = (I) obj;
                C0912s c0912s = (C0912s) obj2;
                c0912s.c(i10);
                D d10 = c0912s.f4819g;
                D0.f.g("Pending request should be null", d10.f4713b == null);
                d10.f4713b = i10;
                break;
            case 1:
                p238p0.m mVar = (p238p0.m) obj;
                androidx.fragment.app.t tVar = (androidx.fragment.app.t) obj2;
                if (tVar.M()) {
                    tVar.n(mVar.f34257a, false);
                }
                break;
            default:
                oc.m.c cVar = p234oc.m.f34041z;
                ((Surface) obj2).release();
                ((y0.f) obj).getClass();
                break;
        }
    }
}
