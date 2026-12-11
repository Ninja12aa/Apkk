package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.EnumC0689n;

/* loaded from: classes.dex */
public final /* synthetic */ class I implements b1.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5864a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5865b;

    public /* synthetic */ I(int i5, Object obj) {
        this.f5864a = i5;
        this.f5865b = obj;
    }

    @Override // b1.d
    public final Bundle a() {
        switch (this.f5864a) {
            case 0:
                M m6 = (M) this.f5865b;
                m6.markFragmentsCreated();
                m6.mFragmentLifecycleRegistry.e(EnumC0689n.ON_STOP);
                return new Bundle();
            default:
                return ((j0) this.f5865b).U();
        }
    }
}
