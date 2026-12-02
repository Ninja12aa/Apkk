package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.e;
import androidx.savedstate.Recreator;
import androidx.savedstate.SavedStateRegistry;
import h.b;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import s5.f;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class SavedStateRegistry {

    /* renamed from: g, reason: collision with root package name */
    private static final a f4445g = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private boolean f4447b;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f4448c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f4449d;

    /* renamed from: e, reason: collision with root package name */
    private Recreator.b f4450e;

    /* renamed from: a, reason: collision with root package name */
    private final b f4446a = new b();

    /* renamed from: f, reason: collision with root package name */
    private boolean f4451f = true;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public interface AutoRecreated {
        void a(SavedStateRegistryOwner savedStateRegistryOwner);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public interface SavedStateProvider {
        Bundle a();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(SavedStateRegistry savedStateRegistry, LifecycleOwner lifecycleOwner, e.a aVar) {
        h.f(savedStateRegistry, "this$0");
        h.f(lifecycleOwner, "<anonymous parameter 0>");
        h.f(aVar, "event");
        if (aVar == e.a.ON_START) {
            savedStateRegistry.f4451f = true;
        } else if (aVar == e.a.ON_STOP) {
            savedStateRegistry.f4451f = false;
        }
    }

    public final Bundle b(String str) {
        Bundle bundle;
        h.f(str, "key");
        if (this.f4449d) {
            Bundle bundle2 = this.f4448c;
            if (bundle2 == null) {
                return null;
            }
            if (bundle2 != null) {
                bundle = bundle2.getBundle(str);
            } else {
                bundle = null;
            }
            Bundle bundle3 = this.f4448c;
            if (bundle3 != null) {
                bundle3.remove(str);
            }
            Bundle bundle4 = this.f4448c;
            if (bundle4 != null && !bundle4.isEmpty()) {
                return bundle;
            }
            this.f4448c = null;
            return bundle;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
    }

    public final SavedStateProvider c(String str) {
        h.f(str, "key");
        Iterator it = this.f4446a.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            h.e(entry, "components");
            String str2 = (String) entry.getKey();
            SavedStateProvider savedStateProvider = (SavedStateProvider) entry.getValue();
            if (h.a(str2, str)) {
                return savedStateProvider;
            }
        }
        return null;
    }

    public final void e(e eVar) {
        h.f(eVar, "lifecycle");
        if (!this.f4447b) {
            eVar.a(new LifecycleEventObserver() { // from class: e0.b
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void c(LifecycleOwner lifecycleOwner, e.a aVar) {
                    SavedStateRegistry.d(SavedStateRegistry.this, lifecycleOwner, aVar);
                }
            });
            this.f4447b = true;
            return;
        }
        throw new IllegalStateException("SavedStateRegistry was already attached.");
    }

    public final void f(Bundle bundle) {
        Bundle bundle2;
        if (this.f4447b) {
            if (!this.f4449d) {
                if (bundle != null) {
                    bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                } else {
                    bundle2 = null;
                }
                this.f4448c = bundle2;
                this.f4449d = true;
                return;
            }
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
    }

    public final void g(Bundle bundle) {
        h.f(bundle, "outBundle");
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.f4448c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        b.d c7 = this.f4446a.c();
        h.e(c7, "this.components.iteratorWithAdditions()");
        while (c7.hasNext()) {
            Map.Entry entry = (Map.Entry) c7.next();
            bundle2.putBundle((String) entry.getKey(), ((SavedStateProvider) entry.getValue()).a());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    public final void h(String str, SavedStateProvider savedStateProvider) {
        h.f(str, "key");
        h.f(savedStateProvider, "provider");
        if (((SavedStateProvider) this.f4446a.f(str, savedStateProvider)) == null) {
        } else {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public final void i(Class cls) {
        h.f(cls, "clazz");
        if (this.f4451f) {
            Recreator.b bVar = this.f4450e;
            if (bVar == null) {
                bVar = new Recreator.b(this);
            }
            this.f4450e = bVar;
            try {
                cls.getDeclaredConstructor(null);
                Recreator.b bVar2 = this.f4450e;
                if (bVar2 != null) {
                    String name = cls.getName();
                    h.e(name, "clazz.name");
                    bVar2.b(name);
                    return;
                }
                return;
            } catch (NoSuchMethodException e6) {
                throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e6);
            }
        }
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
    }
}
