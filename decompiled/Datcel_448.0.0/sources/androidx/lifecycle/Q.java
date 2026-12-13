package androidx.lifecycle;

import android.os.Bundle;
import java.util.Map;
import o4.AbstractC1032b;
import x7.C1499h;

/* loaded from: classes.dex */
public final class Q implements O1.d {

    /* renamed from: a, reason: collision with root package name */
    public final O1.e f9074a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f9075b;

    /* renamed from: c, reason: collision with root package name */
    public Bundle f9076c;

    /* renamed from: d, reason: collision with root package name */
    public final C1499h f9077d;

    public Q(O1.e savedStateRegistry, a0 a0Var) {
        kotlin.jvm.internal.k.f(savedStateRegistry, "savedStateRegistry");
        this.f9074a = savedStateRegistry;
        this.f9077d = AbstractC1032b.D(new Y1.g(a0Var, 1));
    }

    @Override // O1.d
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f9076c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((S) this.f9077d.getValue()).f9078b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle a2 = ((M) entry.getValue()).f9067e.a();
            if (!kotlin.jvm.internal.k.a(a2, Bundle.EMPTY)) {
                bundle.putBundle(str, a2);
            }
        }
        this.f9075b = false;
        return bundle;
    }

    public final void b() {
        if (this.f9075b) {
            return;
        }
        Bundle c3 = this.f9074a.c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f9076c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (c3 != null) {
            bundle.putAll(c3);
        }
        this.f9076c = bundle;
        this.f9075b = true;
    }
}
