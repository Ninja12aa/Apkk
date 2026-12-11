package androidx.lifecycle;

import X2.AbstractC0317s;
import android.os.Bundle;
import java.util.Map;

/* loaded from: classes.dex */
public final class U implements b1.d {

    /* renamed from: a, reason: collision with root package name */
    public final b1.e f6149a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6150b;

    /* renamed from: c, reason: collision with root package name */
    public Bundle f6151c;

    /* renamed from: d, reason: collision with root package name */
    public final F4.l f6152d;

    public U(b1.e savedStateRegistry, e0 e0Var) {
        kotlin.jvm.internal.l.f(savedStateRegistry, "savedStateRegistry");
        this.f6149a = savedStateRegistry;
        this.f6152d = AbstractC0317s.b(new C0.X(3, e0Var));
    }

    @Override // b1.d
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f6151c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((V) this.f6152d.getValue()).f6153d.entrySet()) {
            String str = (String) entry.getKey();
            Bundle a3 = ((P) entry.getValue()).f6142e.a();
            if (!kotlin.jvm.internal.l.a(a3, Bundle.EMPTY)) {
                bundle.putBundle(str, a3);
            }
        }
        this.f6150b = false;
        return bundle;
    }

    public final void b() {
        if (this.f6150b) {
            return;
        }
        Bundle a3 = this.f6149a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f6151c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (a3 != null) {
            bundle.putAll(a3);
        }
        this.f6151c = bundle;
        this.f6150b = true;
    }
}
