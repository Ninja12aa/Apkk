package B0;

import android.os.Bundle;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B0.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0059w extends B {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C f631a;

    public C0059w(C c6) {
        this.f631a = c6;
    }

    @Override // B0.B
    public final void a() {
        Bundle bundle;
        C c6 = this.f631a;
        c6.f359K0.h();
        androidx.lifecycle.P.d(c6);
        Bundle bundle2 = c6.f360L;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("registryState");
        } else {
            bundle = null;
        }
        c6.f359K0.i(bundle);
    }
}
