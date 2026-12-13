package h6;

import V5.l;
import V5.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;

/* loaded from: classes.dex */
public final class g extends h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12376a;

    /* renamed from: b, reason: collision with root package name */
    public final h[] f12377b;

    public g(EnumMap enumMap, int i9) {
        this.f12376a = i9;
        switch (i9) {
            case 1:
                Collection collection = enumMap == null ? null : (Collection) enumMap.get(V5.c.f7058b);
                ArrayList arrayList = new ArrayList();
                if (collection != null) {
                    if (collection.contains(V5.a.f7050u)) {
                        arrayList.add(new e(0));
                    } else if (collection.contains(V5.a.f7039B)) {
                        arrayList.add(new e(3));
                    }
                    if (collection.contains(V5.a.f7049t)) {
                        arrayList.add(new e(2));
                    }
                    if (collection.contains(V5.a.f7040C)) {
                        arrayList.add(new e(1));
                    }
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(new e(0));
                    arrayList.add(new e(2));
                    arrayList.add(new e(1));
                }
                this.f12377b = (k[]) arrayList.toArray(new k[arrayList.size()]);
                break;
            default:
                Collection collection2 = enumMap == null ? null : (Collection) enumMap.get(V5.c.f7058b);
                boolean z8 = (enumMap == null || enumMap.get(V5.c.f7062f) == null) ? false : true;
                ArrayList arrayList2 = new ArrayList();
                if (collection2 != null) {
                    if (collection2.contains(V5.a.f7050u) || collection2.contains(V5.a.f7039B) || collection2.contains(V5.a.f7049t) || collection2.contains(V5.a.f7040C)) {
                        arrayList2.add(new g(enumMap, 1));
                    }
                    if (collection2.contains(V5.a.f7045c)) {
                        arrayList2.add(new C0786c(z8));
                    }
                    if (collection2.contains(V5.a.f7046d)) {
                        arrayList2.add(new d());
                    }
                    if (collection2.contains(V5.a.f7047e)) {
                        arrayList2.add(new C0785b());
                    }
                    if (collection2.contains(V5.a.f7051v)) {
                        arrayList2.add(new f());
                    }
                    if (collection2.contains(V5.a.f7044b)) {
                        arrayList2.add(new C0784a());
                    }
                    if (collection2.contains(V5.a.f7055z)) {
                        arrayList2.add(new i6.e());
                    }
                    if (collection2.contains(V5.a.f7038A)) {
                        arrayList2.add(new j6.c());
                    }
                }
                if (arrayList2.isEmpty()) {
                    arrayList2.add(new g(enumMap, 1));
                    arrayList2.add(new C0786c(false));
                    arrayList2.add(new C0784a());
                    arrayList2.add(new d());
                    arrayList2.add(new C0785b());
                    arrayList2.add(new f());
                    arrayList2.add(new i6.e());
                    arrayList2.add(new j6.c());
                }
                this.f12377b = (h[]) arrayList2.toArray(new h[arrayList2.size()]);
                break;
        }
    }

    @Override // h6.h, V5.k
    public final void a() {
        switch (this.f12376a) {
            case 0:
                for (h hVar : this.f12377b) {
                    hVar.a();
                }
                break;
            default:
                for (k kVar : (k[]) this.f12377b) {
                    kVar.getClass();
                }
                break;
        }
    }

    @Override // h6.h
    public final m c(int i9, Z5.a aVar, EnumMap enumMap) {
        boolean z8;
        switch (this.f12376a) {
            case 0:
                for (h hVar : this.f12377b) {
                    try {
                        return hVar.c(i9, aVar, enumMap);
                    } catch (l unused) {
                    }
                }
                throw V5.i.f7080c;
            default:
                int[] o8 = k.o(aVar);
                for (k kVar : (k[]) this.f12377b) {
                    try {
                        m m = kVar.m(i9, aVar, o8, enumMap);
                        V5.a aVar2 = m.f7091d;
                        V5.a aVar3 = V5.a.f7050u;
                        String str = m.f7088a;
                        boolean z9 = aVar2 == aVar3 && str.charAt(0) == '0';
                        Collection collection = enumMap == null ? null : (Collection) enumMap.get(V5.c.f7058b);
                        V5.a aVar4 = V5.a.f7039B;
                        if (collection != null && !collection.contains(aVar4)) {
                            z8 = false;
                            if (!z9 && z8) {
                                m mVar = new m(str.substring(1), m.f7089b, m.f7090c, aVar4);
                                mVar.a(m.f7092e);
                                return mVar;
                            }
                        }
                        z8 = true;
                        return !z9 ? m : m;
                    } catch (l unused2) {
                    }
                }
                throw V5.i.f7080c;
        }
    }
}
