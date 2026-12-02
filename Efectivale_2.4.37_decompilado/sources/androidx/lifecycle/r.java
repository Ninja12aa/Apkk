package androidx.lifecycle;

import android.os.Bundle;
import androidx.savedstate.SavedStateRegistry;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class r implements SavedStateRegistry.SavedStateProvider {

    /* renamed from: a, reason: collision with root package name */
    private final SavedStateRegistry f3829a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f3830b;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f3831c;

    /* renamed from: d, reason: collision with root package name */
    private final Lazy f3832d;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static final class a extends s5.i implements Function0 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewModelStoreOwner f3833b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ViewModelStoreOwner viewModelStoreOwner) {
            super(0);
            this.f3833b = viewModelStoreOwner;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final s invoke() {
            return q.e(this.f3833b);
        }
    }

    public r(SavedStateRegistry savedStateRegistry, ViewModelStoreOwner viewModelStoreOwner) {
        s5.h.f(savedStateRegistry, "savedStateRegistry");
        s5.h.f(viewModelStoreOwner, "viewModelStoreOwner");
        this.f3829a = savedStateRegistry;
        this.f3832d = g5.h.a(new a(viewModelStoreOwner));
    }

    private final s c() {
        return (s) this.f3832d.getValue();
    }

    @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
    public Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f3831c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : c().d().entrySet()) {
            String str = (String) entry.getKey();
            Bundle a7 = ((p) entry.getValue()).c().a();
            if (!s5.h.a(a7, Bundle.EMPTY)) {
                bundle.putBundle(str, a7);
            }
        }
        this.f3830b = false;
        return bundle;
    }

    public final Bundle b(String str) {
        Bundle bundle;
        s5.h.f(str, "key");
        d();
        Bundle bundle2 = this.f3831c;
        if (bundle2 != null) {
            bundle = bundle2.getBundle(str);
        } else {
            bundle = null;
        }
        Bundle bundle3 = this.f3831c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f3831c;
        if (bundle4 != null && bundle4.isEmpty()) {
            this.f3831c = null;
        }
        return bundle;
    }

    public final void d() {
        if (!this.f3830b) {
            this.f3831c = this.f3829a.b("androidx.lifecycle.internal.SavedStateHandlesProvider");
            this.f3830b = true;
            c();
        }
    }
}
