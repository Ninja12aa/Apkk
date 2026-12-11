package b1;

import android.os.Bundle;
import androidx.lifecycle.C0686k;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.l;
import p.C1670b;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: b, reason: collision with root package name */
    public boolean f6332b;

    /* renamed from: c, reason: collision with root package name */
    public Bundle f6333c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6334d;

    /* renamed from: e, reason: collision with root package name */
    public C0702a f6335e;

    /* renamed from: a, reason: collision with root package name */
    public final p.f f6331a = new p.f();

    /* renamed from: f, reason: collision with root package name */
    public boolean f6336f = true;

    public final Bundle a(String str) {
        if (!this.f6334d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f6333c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = this.f6333c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f6333c;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.f6333c = null;
        return bundle2;
    }

    public final d b() {
        String str;
        d dVar;
        Iterator it = this.f6331a.iterator();
        do {
            C1670b c1670b = (C1670b) it;
            if (!c1670b.hasNext()) {
                return null;
            }
            Map.Entry components = (Map.Entry) c1670b.next();
            l.e(components, "components");
            str = (String) components.getKey();
            dVar = (d) components.getValue();
        } while (!l.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return dVar;
    }

    public final void c(String str, d provider) {
        l.f(provider, "provider");
        if (((d) this.f6331a.b(str, provider)) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public final void d() {
        if (!this.f6336f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        C0702a c0702a = this.f6335e;
        if (c0702a == null) {
            c0702a = new C0702a(this);
        }
        this.f6335e = c0702a;
        try {
            C0686k.class.getDeclaredConstructor(new Class[0]);
            C0702a c0702a2 = this.f6335e;
            if (c0702a2 != null) {
                c0702a2.f6328a.add(C0686k.class.getName());
            }
        } catch (NoSuchMethodException e6) {
            throw new IllegalArgumentException("Class " + C0686k.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e6);
        }
    }
}
