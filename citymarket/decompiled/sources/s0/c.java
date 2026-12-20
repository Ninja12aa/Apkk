package s0;

import aa.g;
import aa.k;
import android.os.Bundle;
import androidx.lifecycle.i;
import androidx.lifecycle.m;
import androidx.lifecycle.o;
import androidx.savedstate.Recreator;
import com.google.firebase.messaging.Constants;
import java.util.Iterator;
import java.util.Map;
import l.b;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: g, reason: collision with root package name */
    private static final b f33604g = new b(null);

    /* renamed from: b, reason: collision with root package name */
    private boolean f33606b;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f33607c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f33608d;

    /* renamed from: e, reason: collision with root package name */
    private Recreator.b f33609e;

    /* renamed from: a, reason: collision with root package name */
    private final l.b f33605a = new l.b();

    /* renamed from: f, reason: collision with root package name */
    private boolean f33610f = true;

    public interface a {
        void a(e eVar);
    }

    private static final class b {
        private b() {
        }

        public /* synthetic */ b(g gVar) {
            this();
        }
    }

    /* renamed from: s0.c$c, reason: collision with other inner class name */
    public interface InterfaceC0285c {
        Bundle a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(c cVar, o oVar, i.a aVar) {
        boolean z10;
        k.f(cVar, "this$0");
        k.f(oVar, "<anonymous parameter 0>");
        k.f(aVar, Constants.FirelogAnalytics.PARAM_EVENT);
        if (aVar == i.a.ON_START) {
            z10 = true;
        } else if (aVar != i.a.ON_STOP) {
            return;
        } else {
            z10 = false;
        }
        cVar.f33610f = z10;
    }

    public final Bundle b(String str) {
        k.f(str, "key");
        if (!this.f33608d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
        }
        Bundle bundle = this.f33607c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.f33607c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f33607c;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.f33607c = null;
        }
        return bundle2;
    }

    public final InterfaceC0285c c(String str) {
        k.f(str, "key");
        Iterator it = this.f33605a.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            k.e(entry, "components");
            String str2 = (String) entry.getKey();
            InterfaceC0285c interfaceC0285c = (InterfaceC0285c) entry.getValue();
            if (k.a(str2, str)) {
                return interfaceC0285c;
            }
        }
        return null;
    }

    public final void e(i iVar) {
        k.f(iVar, "lifecycle");
        if (!(!this.f33606b)) {
            throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
        }
        iVar.a(new m() { // from class: s0.b
            @Override // androidx.lifecycle.m
            public final void c(o oVar, i.a aVar) {
                c.d(c.this, oVar, aVar);
            }
        });
        this.f33606b = true;
    }

    public final void f(Bundle bundle) {
        if (!this.f33606b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        }
        if (!(!this.f33608d)) {
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
        this.f33607c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        this.f33608d = true;
    }

    public final void g(Bundle bundle) {
        k.f(bundle, "outBundle");
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.f33607c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        b.d o10 = this.f33605a.o();
        k.e(o10, "this.components.iteratorWithAdditions()");
        while (o10.hasNext()) {
            Map.Entry entry = (Map.Entry) o10.next();
            bundle2.putBundle((String) entry.getKey(), ((InterfaceC0285c) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public final void h(String str, InterfaceC0285c interfaceC0285c) {
        k.f(str, "key");
        k.f(interfaceC0285c, "provider");
        if (((InterfaceC0285c) this.f33605a.t(str, interfaceC0285c)) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
        }
    }

    public final void i(Class cls) {
        k.f(cls, "clazz");
        if (!this.f33610f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
        }
        Recreator.b bVar = this.f33609e;
        if (bVar == null) {
            bVar = new Recreator.b(this);
        }
        this.f33609e = bVar;
        try {
            cls.getDeclaredConstructor(new Class[0]);
            Recreator.b bVar2 = this.f33609e;
            if (bVar2 != null) {
                String name = cls.getName();
                k.e(name, "clazz.name");
                bVar2.b(name);
            }
        } catch (NoSuchMethodException e10) {
            throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
        }
    }
}
