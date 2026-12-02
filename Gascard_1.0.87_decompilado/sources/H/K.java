package H;

import B.C0034w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import u.C1753m;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class K implements InterfaceC0082j0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f1184a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1185b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f1186c = new HashSet();

    /* renamed from: d, reason: collision with root package name */
    public a0.m f1187d;

    /* renamed from: e, reason: collision with root package name */
    public a0.i f1188e;

    /* renamed from: f, reason: collision with root package name */
    public C1753m f1189f;

    @Override // H.InterfaceC0082j0
    public final void a(List list) {
        HashSet hashSet;
        HashMap hashMap = new HashMap();
        synchronized (this.f1184a) {
            hashSet = new HashSet(list);
            hashSet.removeAll(this.f1185b.keySet());
        }
        try {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                hashMap.put(str, this.f1189f.c(str));
            }
            synchronized (this.f1184a) {
                try {
                    HashSet hashSet2 = new HashSet(this.f1185b.keySet());
                    hashSet2.removeAll(list);
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = hashSet2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add((E) this.f1185b.get((String) it2.next()));
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it3 = ((ArrayList) list).iterator();
                    while (it3.hasNext()) {
                        String str2 = (String) it3.next();
                        if (this.f1185b.containsKey(str2)) {
                            linkedHashMap.put(str2, (E) this.f1185b.get(str2));
                        } else {
                            linkedHashMap.put(str2, (E) hashMap.get(str2));
                        }
                    }
                    this.f1185b.clear();
                    this.f1185b.putAll(linkedHashMap);
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        E e5 = (E) it4.next();
                        if (e5 != null) {
                            e5.j();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (C0034w e6) {
            throw new Exception("Failed to create CameraInternal", e6);
        }
    }

    public final E b(String str) {
        E e5;
        synchronized (this.f1184a) {
            try {
                e5 = (E) this.f1185b.get(str);
                if (e5 == null) {
                    throw new IllegalArgumentException("Invalid camera: " + str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return e5;
    }

    public final LinkedHashSet c() {
        LinkedHashSet linkedHashSet;
        synchronized (this.f1184a) {
            linkedHashSet = new LinkedHashSet(this.f1185b.values());
        }
        return linkedHashSet;
    }

    public final void d(C1753m c1753m) {
        this.f1189f = c1753m;
        synchronized (this.f1184a) {
            try {
                for (String str : c1753m.a()) {
                    E1.x.a("CameraRepository", "Added camera: " + str);
                    E e5 = (E) this.f1185b.put(str, c1753m.c(str));
                    if (e5 != null) {
                        e5.release();
                    }
                }
            } catch (C0034w e6) {
                throw new Exception(e6);
            }
        }
    }
}
