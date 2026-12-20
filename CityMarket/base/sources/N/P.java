package N;

import androidx.camera.core.U;
import androidx.camera.core.V;

/* JADX INFO: compiled from: TakePictureManagerImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class P implements R.c<Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0907m f4764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q f4765b;

    public P(Q q10, C0907m c0907m) {
        this.f4765b = q10;
        this.f4764a = c0907m;
    }

    @Override // R.c
    public final void onFailure(Throwable th) {
        C0907m c0907m = this.f4764a;
        if (((J) c0907m.f4803b).f4751g) {
            return;
        }
        Object obj = c0907m.f4802a.get(0).f13741g.f5405a.get("CAPTURE_CONFIG_ID_KEY");
        int iIntValue = obj == null ? -1 : ((Integer) obj).intValue();
        boolean z10 = th instanceof V;
        Q q10 = this.f4765b;
        if (z10) {
            y yVar = q10.f4768c;
            C0903i c0903i = new C0903i(iIntValue, (V) th);
            yVar.getClass();
            Q.q.a();
            yVar.f4835e.f4783m.accept(c0903i);
        } else {
            y yVar2 = q10.f4768c;
            C0903i c0903i2 = new C0903i(iIntValue, new V(2, "Failed to submit capture request", th));
            yVar2.getClass();
            Q.q.a();
            yVar2.f4835e.f4783m.accept(c0903i2);
        }
        ((U.a) q10.f4767b).a();
    }

    @Override // R.c
    public final void onSuccess(Void r10) {
        ((U.a) this.f4765b.f4767b).a();
    }
}
