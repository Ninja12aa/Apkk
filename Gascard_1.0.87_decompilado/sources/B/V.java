package B;

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class V implements H {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f205H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f206L;

    public /* synthetic */ V(int i6, Object obj) {
        this.f205H = i6;
        this.f206L = obj;
    }

    @Override // B.H
    public final void a(I i6) {
        H h6;
        switch (this.f205H) {
            case 0:
                X x6 = (X) ((WeakReference) ((W) this.f206L).f208X).get();
                if (x6 != null) {
                    x6.f209o0.execute(new A.d(2, x6));
                    return;
                }
                return;
            default:
                w0 w0Var = (w0) this.f206L;
                synchronized (w0Var.f327M) {
                    try {
                        int i7 = w0Var.f325H - 1;
                        w0Var.f325H = i7;
                        if (w0Var.f326L && i7 == 0) {
                            w0Var.close();
                        }
                        h6 = (H) w0Var.f330Y;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (h6 != null) {
                    h6.a(i6);
                    return;
                }
                return;
        }
    }
}
