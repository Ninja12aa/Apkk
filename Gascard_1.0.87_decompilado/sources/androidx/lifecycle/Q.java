package androidx.lifecycle;

import O2.I7;
import android.os.Bundle;
import java.util.Map;
import s5.C1682j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Q implements M0.d {

    /* renamed from: a, reason: collision with root package name */
    public final M0.e f6017a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6018b;

    /* renamed from: c, reason: collision with root package name */
    public Bundle f6019c;

    /* renamed from: d, reason: collision with root package name */
    public final C1682j f6020d;

    public Q(M0.e eVar, b0 b0Var) {
        G5.i.f("savedStateRegistry", eVar);
        this.f6017a = eVar;
        this.f6020d = I7.b(new T0.j(1, b0Var));
    }

    @Override // M0.d
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f6019c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((S) this.f6020d.getValue()).f6021d.entrySet()) {
            String str = (String) entry.getKey();
            Bundle a6 = ((M) entry.getValue()).f6001e.a();
            if (!G5.i.a(a6, Bundle.EMPTY)) {
                bundle.putBundle(str, a6);
            }
        }
        this.f6018b = false;
        return bundle;
    }

    public final void b() {
        if (!this.f6018b) {
            Bundle a6 = this.f6017a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
            Bundle bundle = new Bundle();
            Bundle bundle2 = this.f6019c;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            if (a6 != null) {
                bundle.putAll(a6);
            }
            this.f6019c = bundle;
            this.f6018b = true;
        }
    }
}
