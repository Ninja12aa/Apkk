package V5;

import R2.C;
import c6.C0540a;
import f6.C0724a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import p6.C1062a;

/* loaded from: classes.dex */
public final class h implements k {

    /* renamed from: a, reason: collision with root package name */
    public EnumMap f7078a;

    /* renamed from: b, reason: collision with root package name */
    public k[] f7079b;

    @Override // V5.k
    public final void a() {
        k[] kVarArr = this.f7079b;
        if (kVarArr != null) {
            for (k kVar : kVarArr) {
                kVar.a();
            }
        }
    }

    @Override // V5.k
    public final m b(C c3, EnumMap enumMap) {
        c(enumMap);
        k[] kVarArr = this.f7079b;
        if (kVarArr != null) {
            for (k kVar : kVarArr) {
                try {
                    return kVar.b(c3, this.f7078a);
                } catch (l unused) {
                }
            }
        }
        throw i.f7080c;
    }

    public final void c(EnumMap enumMap) {
        this.f7078a = enumMap;
        boolean z8 = enumMap != null && enumMap.containsKey(c.f7059c);
        Collection collection = enumMap == null ? null : (Collection) enumMap.get(c.f7058b);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            boolean z9 = collection.contains(a.f7039B) || collection.contains(a.f7040C) || collection.contains(a.f7050u) || collection.contains(a.f7049t) || collection.contains(a.f7044b) || collection.contains(a.f7045c) || collection.contains(a.f7046d) || collection.contains(a.f7047e) || collection.contains(a.f7051v) || collection.contains(a.f7055z) || collection.contains(a.f7038A);
            if (z9 && !z8) {
                arrayList.add(new h6.g(enumMap, 0));
            }
            if (collection.contains(a.f7054y)) {
                arrayList.add(new C1062a());
            }
            if (collection.contains(a.f7048f)) {
                arrayList.add(new C0540a());
            }
            if (collection.contains(a.f7043a)) {
                arrayList.add(new W5.a(0));
            }
            if (collection.contains(a.f7053x)) {
                arrayList.add(new W5.a(1));
            }
            if (collection.contains(a.f7052w)) {
                arrayList.add(new C0724a());
            }
            if (z9 && z8) {
                arrayList.add(new h6.g(enumMap, 0));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z8) {
                arrayList.add(new h6.g(enumMap, 0));
            }
            arrayList.add(new C1062a());
            arrayList.add(new C0540a());
            arrayList.add(new W5.a(0));
            arrayList.add(new W5.a(1));
            arrayList.add(new C0724a());
            if (z8) {
                arrayList.add(new h6.g(enumMap, 0));
            }
        }
        this.f7079b = (k[]) arrayList.toArray(new k[arrayList.size()]);
    }
}
