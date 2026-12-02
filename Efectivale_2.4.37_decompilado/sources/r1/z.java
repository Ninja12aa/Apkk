package r1;

import android.os.Bundle;
import com.google.android.gms.common.api.internal.LifecycleCallback;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class z implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ LifecycleCallback f14519b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f14520e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ a0 f14521f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public z(a0 a0Var, LifecycleCallback lifecycleCallback, String str) {
        this.f14521f = a0Var;
        this.f14519b = lifecycleCallback;
        this.f14520e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3;
        a0 a0Var = this.f14521f;
        i6 = a0Var.f14482e;
        if (i6 > 0) {
            LifecycleCallback lifecycleCallback = this.f14519b;
            bundle = a0Var.f14483f;
            if (bundle != null) {
                String str = this.f14520e;
                bundle3 = a0Var.f14483f;
                bundle2 = bundle3.getBundle(str);
            } else {
                bundle2 = null;
            }
            lifecycleCallback.f(bundle2);
        }
        i7 = this.f14521f.f14482e;
        if (i7 >= 2) {
            this.f14519b.j();
        }
        i8 = this.f14521f.f14482e;
        if (i8 >= 3) {
            this.f14519b.h();
        }
        i9 = this.f14521f.f14482e;
        if (i9 >= 4) {
            this.f14519b.k();
        }
        i10 = this.f14521f.f14482e;
        if (i10 >= 5) {
            this.f14519b.g();
        }
    }
}
