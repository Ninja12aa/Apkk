package androidx.lifecycle;

import android.os.Bundle;
import java.util.Map;
import s0.c;

/* loaded from: classes.dex */
public final class d0 implements c.InterfaceC0285c {

    /* renamed from: a, reason: collision with root package name */
    private final s0.c f3886a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f3887b;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f3888c;

    /* renamed from: d, reason: collision with root package name */
    private final n9.h f3889d;

    static final class a extends aa.l implements z9.a {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ n0 f3890b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(n0 n0Var) {
            super(0);
            this.f3890b = n0Var;
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e0 b() {
            return c0.e(this.f3890b);
        }
    }

    public d0(s0.c cVar, n0 n0Var) {
        n9.h a10;
        aa.k.f(cVar, "savedStateRegistry");
        aa.k.f(n0Var, "viewModelStoreOwner");
        this.f3886a = cVar;
        a10 = n9.j.a(new a(n0Var));
        this.f3889d = a10;
    }

    private final e0 c() {
        return (e0) this.f3889d.getValue();
    }

    @Override // s0.c.InterfaceC0285c
    public Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f3888c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : c().b().entrySet()) {
            String str = (String) entry.getKey();
            Bundle a10 = ((b0) entry.getValue()).c().a();
            if (!aa.k.a(a10, Bundle.EMPTY)) {
                bundle.putBundle(str, a10);
            }
        }
        this.f3887b = false;
        return bundle;
    }

    public final Bundle b(String str) {
        aa.k.f(str, "key");
        d();
        Bundle bundle = this.f3888c;
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.f3888c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f3888c;
        if (bundle4 != null && bundle4.isEmpty()) {
            this.f3888c = null;
        }
        return bundle2;
    }

    public final void d() {
        if (this.f3887b) {
            return;
        }
        this.f3888c = this.f3886a.b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        this.f3887b = true;
        c();
    }
}
