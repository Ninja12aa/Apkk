package r1;

import android.os.Bundle;
import com.google.android.gms.common.api.internal.LifecycleCallback;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class z implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ LifecycleCallback f14516b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f14517e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ a0 f14518f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public z(a0 a0Var, LifecycleCallback lifecycleCallback, String str) {
        this.f14518f = a0Var;
        this.f14516b = lifecycleCallback;
        this.f14517e = str;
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
        a0 a0Var = this.f14518f;
        i6 = a0Var.f14479e;
        if (i6 > 0) {
            LifecycleCallback lifecycleCallback = this.f14516b;
            bundle = a0Var.f14480f;
            if (bundle != null) {
                String str = this.f14517e;
                bundle3 = a0Var.f14480f;
                bundle2 = bundle3.getBundle(str);
            } else {
                bundle2 = null;
            }
            lifecycleCallback.f(bundle2);
        }
        i7 = this.f14518f.f14479e;
        if (i7 >= 2) {
            this.f14516b.j();
        }
        i8 = this.f14518f.f14479e;
        if (i8 >= 3) {
            this.f14516b.h();
        }
        i9 = this.f14518f.f14479e;
        if (i9 >= 4) {
            this.f14516b.k();
        }
        i10 = this.f14518f.f14479e;
        if (i10 >= 5) {
            this.f14516b.g();
        }
    }
}
