package M0;

import G5.i;
import android.os.Bundle;
import androidx.lifecycle.C0712j;
import java.util.Iterator;
import java.util.Map;
import p.C1530b;
import p.C1531c;
import p.C1534f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: b, reason: collision with root package name */
    public boolean f1960b;

    /* renamed from: c, reason: collision with root package name */
    public Bundle f1961c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1962d;

    /* renamed from: e, reason: collision with root package name */
    public a f1963e;

    /* renamed from: a, reason: collision with root package name */
    public final C1534f f1959a = new C1534f();

    /* renamed from: f, reason: collision with root package name */
    public boolean f1964f = true;

    public final Bundle a(String str) {
        if (this.f1962d) {
            Bundle bundle = this.f1961c;
            if (bundle == null) {
                return null;
            }
            Bundle bundle2 = bundle.getBundle(str);
            Bundle bundle3 = this.f1961c;
            if (bundle3 != null) {
                bundle3.remove(str);
            }
            Bundle bundle4 = this.f1961c;
            if (bundle4 != null && !bundle4.isEmpty()) {
                return bundle2;
            }
            this.f1961c = null;
            return bundle2;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
    }

    public final d b() {
        String str;
        d dVar;
        Iterator it = this.f1959a.iterator();
        do {
            C1530b c1530b = (C1530b) it;
            if (c1530b.hasNext()) {
                Map.Entry entry = (Map.Entry) c1530b.next();
                i.e("components", entry);
                str = (String) entry.getKey();
                dVar = (d) entry.getValue();
            } else {
                return null;
            }
        } while (!i.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return dVar;
    }

    public final void c(String str, d dVar) {
        Object obj;
        i.f("provider", dVar);
        C1534f c1534f = this.f1959a;
        C1531c d6 = c1534f.d(str);
        if (d6 != null) {
            obj = d6.f12328L;
        } else {
            C1531c c1531c = new C1531c(str, dVar);
            c1534f.f12337Q++;
            C1531c c1531c2 = c1534f.f12335L;
            if (c1531c2 == null) {
                c1534f.f12334H = c1531c;
                c1534f.f12335L = c1531c;
            } else {
                c1531c2.f12329M = c1531c;
                c1531c.f12330Q = c1531c2;
                c1534f.f12335L = c1531c;
            }
            obj = null;
        }
        if (((d) obj) == null) {
        } else {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public final void d() {
        if (this.f1964f) {
            a aVar = this.f1963e;
            if (aVar == null) {
                aVar = new a(this);
            }
            this.f1963e = aVar;
            try {
                C0712j.class.getDeclaredConstructor(null);
                a aVar2 = this.f1963e;
                if (aVar2 != null) {
                    aVar2.f1956a.add(C0712j.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e5) {
                throw new IllegalArgumentException("Class " + C0712j.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e5);
            }
        }
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
    }
}
