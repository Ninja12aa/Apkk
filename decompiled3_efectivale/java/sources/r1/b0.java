package r1;

import android.os.Bundle;
import com.google.android.gms.common.api.internal.LifecycleCallback;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class b0 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ LifecycleCallback f14485b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f14486e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ c0 f14487f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b0(c0 c0Var, LifecycleCallback lifecycleCallback, String str) {
        this.f14487f = c0Var;
        this.f14485b = lifecycleCallback;
        this.f14486e = str;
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
        c0 c0Var = this.f14487f;
        i6 = c0Var.f14491e;
        if (i6 > 0) {
            LifecycleCallback lifecycleCallback = this.f14485b;
            bundle = c0Var.f14492f;
            if (bundle != null) {
                String str = this.f14486e;
                bundle3 = c0Var.f14492f;
                bundle2 = bundle3.getBundle(str);
            } else {
                bundle2 = null;
            }
            lifecycleCallback.f(bundle2);
        }
        i7 = this.f14487f.f14491e;
        if (i7 >= 2) {
            this.f14485b.j();
        }
        i8 = this.f14487f.f14491e;
        if (i8 >= 3) {
            this.f14485b.h();
        }
        i9 = this.f14487f.f14491e;
        if (i9 >= 4) {
            this.f14485b.k();
        }
        i10 = this.f14487f.f14491e;
        if (i10 >= 5) {
            this.f14485b.g();
        }
    }
}
