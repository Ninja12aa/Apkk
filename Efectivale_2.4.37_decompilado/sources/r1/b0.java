package r1;

import android.os.Bundle;
import com.google.android.gms.common.api.internal.LifecycleCallback;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class b0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ LifecycleCallback f14488b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f14489e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ c0 f14490f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b0(c0 c0Var, LifecycleCallback lifecycleCallback, String str) {
        this.f14490f = c0Var;
        this.f14488b = lifecycleCallback;
        this.f14489e = str;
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
        c0 c0Var = this.f14490f;
        i6 = c0Var.f14494e;
        if (i6 > 0) {
            LifecycleCallback lifecycleCallback = this.f14488b;
            bundle = c0Var.f14495f;
            if (bundle != null) {
                String str = this.f14489e;
                bundle3 = c0Var.f14495f;
                bundle2 = bundle3.getBundle(str);
            } else {
                bundle2 = null;
            }
            lifecycleCallback.f(bundle2);
        }
        i7 = this.f14490f.f14494e;
        if (i7 >= 2) {
            this.f14488b.j();
        }
        i8 = this.f14490f.f14494e;
        if (i8 >= 3) {
            this.f14488b.h();
        }
        i9 = this.f14490f.f14494e;
        if (i9 >= 4) {
            this.f14488b.k();
        }
        i10 = this.f14490f.f14494e;
        if (i10 >= 5) {
            this.f14488b.g();
        }
    }
}
