package g;

import Y2.AbstractC0518r0;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.AbstractC0691p;
import androidx.lifecycle.C0697w;
import androidx.lifecycle.EnumC0689n;
import androidx.lifecycle.EnumC0690o;
import androidx.lifecycle.InterfaceC0693s;
import androidx.lifecycle.InterfaceC0695u;
import h.AbstractC1423b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.l;

/* renamed from: g.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1337h {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f8926a = new LinkedHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f8927b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f8928c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f8929d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final transient LinkedHashMap f8930e = new LinkedHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f8931f = new LinkedHashMap();

    /* renamed from: g, reason: collision with root package name */
    public final Bundle f8932g = new Bundle();

    public final boolean a(int i5, int i6, Intent intent) {
        String str = (String) this.f8926a.get(Integer.valueOf(i5));
        if (str == null) {
            return false;
        }
        C1334e c1334e = (C1334e) this.f8930e.get(str);
        if ((c1334e != null ? c1334e.f8918a : null) != null) {
            ArrayList arrayList = this.f8929d;
            if (arrayList.contains(str)) {
                c1334e.f8918a.a(c1334e.f8919b.c(i6, intent));
                arrayList.remove(str);
                return true;
            }
        }
        this.f8931f.remove(str);
        this.f8932g.putParcelable(str, new C1330a(i6, intent));
        return true;
    }

    public abstract void b(int i5, AbstractC1423b abstractC1423b, Object obj);

    public final C1336g c(final String key, InterfaceC0695u lifecycleOwner, final AbstractC1423b contract, final InterfaceC1331b callback) {
        l.f(key, "key");
        l.f(lifecycleOwner, "lifecycleOwner");
        l.f(contract, "contract");
        l.f(callback, "callback");
        AbstractC0691p lifecycle = lifecycleOwner.getLifecycle();
        C0697w c0697w = (C0697w) lifecycle;
        if (c0697w.f6195c.compareTo(EnumC0690o.f6187V) >= 0) {
            throw new IllegalStateException(("LifecycleOwner " + lifecycleOwner + " is attempting to register while current state is " + c0697w.f6195c + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        e(key);
        LinkedHashMap linkedHashMap = this.f8928c;
        C1335f c1335f = (C1335f) linkedHashMap.get(key);
        if (c1335f == null) {
            c1335f = new C1335f(lifecycle);
        }
        InterfaceC0693s interfaceC0693s = new InterfaceC0693s() { // from class: g.d
            @Override // androidx.lifecycle.InterfaceC0693s
            public final void c(InterfaceC0695u interfaceC0695u, EnumC0689n enumC0689n) {
                EnumC0689n enumC0689n2 = EnumC0689n.ON_START;
                AbstractC1337h abstractC1337h = AbstractC1337h.this;
                String str = key;
                if (enumC0689n2 != enumC0689n) {
                    if (EnumC0689n.ON_STOP == enumC0689n) {
                        abstractC1337h.f8930e.remove(str);
                        return;
                    } else {
                        if (EnumC0689n.ON_DESTROY == enumC0689n) {
                            abstractC1337h.f(str);
                            return;
                        }
                        return;
                    }
                }
                LinkedHashMap linkedHashMap2 = abstractC1337h.f8930e;
                InterfaceC1331b interfaceC1331b = callback;
                AbstractC1423b abstractC1423b = contract;
                linkedHashMap2.put(str, new C1334e(abstractC1423b, interfaceC1331b));
                LinkedHashMap linkedHashMap3 = abstractC1337h.f8931f;
                if (linkedHashMap3.containsKey(str)) {
                    Object obj = linkedHashMap3.get(str);
                    linkedHashMap3.remove(str);
                    interfaceC1331b.a(obj);
                }
                Bundle bundle = abstractC1337h.f8932g;
                C1330a c1330a = (C1330a) AbstractC0518r0.a(bundle, str);
                if (c1330a != null) {
                    bundle.remove(str);
                    interfaceC1331b.a(abstractC1423b.c(c1330a.f8912S, c1330a.f8913T));
                }
            }
        };
        c1335f.f8920a.a(interfaceC0693s);
        c1335f.f8921b.add(interfaceC0693s);
        linkedHashMap.put(key, c1335f);
        return new C1336g(this, key, contract, 0);
    }

    public final C1336g d(String key, AbstractC1423b abstractC1423b, InterfaceC1331b interfaceC1331b) {
        l.f(key, "key");
        e(key);
        this.f8930e.put(key, new C1334e(abstractC1423b, interfaceC1331b));
        LinkedHashMap linkedHashMap = this.f8931f;
        if (linkedHashMap.containsKey(key)) {
            Object obj = linkedHashMap.get(key);
            linkedHashMap.remove(key);
            interfaceC1331b.a(obj);
        }
        Bundle bundle = this.f8932g;
        C1330a c1330a = (C1330a) AbstractC0518r0.a(bundle, key);
        if (c1330a != null) {
            bundle.remove(key);
            interfaceC1331b.a(abstractC1423b.c(c1330a.f8912S, c1330a.f8913T));
        }
        return new C1336g(this, key, abstractC1423b, 1);
    }

    public final void e(String str) {
        LinkedHashMap linkedHashMap = this.f8927b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        com.google.firebase.crashlytics.internal.concurrency.b bVar = new com.google.firebase.crashlytics.internal.concurrency.b(4);
        Iterator it = new Z4.a(new Z4.c(bVar, new G4.a(1, bVar), 1)).iterator();
        while (it.hasNext()) {
            Number number = (Number) it.next();
            int intValue = number.intValue();
            LinkedHashMap linkedHashMap2 = this.f8926a;
            if (!linkedHashMap2.containsKey(Integer.valueOf(intValue))) {
                int intValue2 = number.intValue();
                linkedHashMap2.put(Integer.valueOf(intValue2), str);
                linkedHashMap.put(str, Integer.valueOf(intValue2));
                return;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public final void f(String key) {
        Integer num;
        l.f(key, "key");
        if (!this.f8929d.contains(key) && (num = (Integer) this.f8927b.remove(key)) != null) {
            this.f8926a.remove(num);
        }
        this.f8930e.remove(key);
        LinkedHashMap linkedHashMap = this.f8931f;
        if (linkedHashMap.containsKey(key)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + key + ": " + linkedHashMap.get(key));
            linkedHashMap.remove(key);
        }
        Bundle bundle = this.f8932g;
        if (bundle.containsKey(key)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + key + ": " + ((C1330a) AbstractC0518r0.a(bundle, key)));
            bundle.remove(key);
        }
        LinkedHashMap linkedHashMap2 = this.f8928c;
        C1335f c1335f = (C1335f) linkedHashMap2.get(key);
        if (c1335f != null) {
            ArrayList arrayList = c1335f.f8921b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c1335f.f8920a.b((InterfaceC0693s) it.next());
            }
            arrayList.clear();
            linkedHashMap2.remove(key);
        }
    }
}
