package androidx.fragment.app;

import android.os.Bundle;

/* renamed from: androidx.fragment.app.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0675z extends F {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H f6108a;

    public C0675z(H h6) {
        this.f6108a = h6;
    }

    @Override // androidx.fragment.app.F
    public final void a() {
        H h6 = this.f6108a;
        h6.mSavedStateRegistryController.a();
        androidx.lifecycle.T.d(h6);
        Bundle bundle = h6.mSavedFragmentState;
        h6.mSavedStateRegistryController.b(bundle != null ? bundle.getBundle("registryState") : null);
    }
}
