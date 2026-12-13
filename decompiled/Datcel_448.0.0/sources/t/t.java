package t;

import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class t extends AbstractC1253d {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f16098a;

    public t(v vVar) {
        this.f16098a = new WeakReference(vVar);
    }

    @Override // t.AbstractC1253d
    public final void a(int i9, CharSequence charSequence) {
        WeakReference weakReference = this.f16098a;
        if (weakReference.get() == null || ((v) weakReference.get()).m || !((v) weakReference.get()).l) {
            return;
        }
        ((v) weakReference.get()).d(new C1254e(i9, charSequence));
    }

    @Override // t.AbstractC1253d
    public final void b(r rVar) {
        WeakReference weakReference = this.f16098a;
        if (weakReference.get() == null || !((v) weakReference.get()).l) {
            return;
        }
        int i9 = -1;
        if (rVar.f16097b == -1) {
            int c3 = ((v) weakReference.get()).c();
            if ((c3 & 32767) != 0 && !D2.e.p(c3)) {
                i9 = 2;
            }
            rVar = new r(rVar.f16096a, i9);
        }
        v vVar = (v) weakReference.get();
        if (vVar.f16113p == null) {
            vVar.f16113p = new androidx.lifecycle.B();
        }
        v.h(vVar.f16113p, rVar);
    }
}
