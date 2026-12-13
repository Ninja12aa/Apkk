package g5;

import j5.AbstractC0876n;
import j5.C0869g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import l5.C0978a;
import l5.C0980c;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class v implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0763f f12260a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f12261b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ E f12262c;

    public v(E e9, AbstractC0763f abstractC0763f, boolean z8) {
        this.f12262c = e9;
        this.f12260a = abstractC0763f;
        this.f12261b = z8;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01b0 A[LOOP:2: B:47:0x01aa->B:49:0x01b0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0227  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        boolean z8;
        C0978a i9;
        boolean z9;
        o5.s c3;
        boolean z10;
        l5.h hVar;
        HashMap hashMap;
        boolean z11;
        F m;
        AbstractC0763f abstractC0763f = this.f12260a;
        l5.i e9 = abstractC0763f.e();
        C0764g c0764g = e9.f14189a;
        E e10 = this.f12262c;
        C0869g c0869g = e10.f12137a;
        C0764g c0764g2 = c0764g;
        o5.s sVar = null;
        boolean z12 = false;
        while (true) {
            z8 = true;
            if (c0869g.isEmpty()) {
                break;
            }
            t tVar = (t) c0869g.f13393a;
            if (tVar != null) {
                if (sVar == null) {
                    sVar = tVar.c(c0764g2);
                }
                z12 = z12 || tVar.g();
            }
            c0869g = c0869g.x(c0764g2.isEmpty() ? o5.c.b(StringUtils.EMPTY) : c0764g2.z());
            c0764g2 = c0764g2.C();
        }
        t tVar2 = (t) e10.f12137a.w(c0764g);
        i5.b bVar = e10.f12143g;
        if (tVar2 == null) {
            tVar2 = new t(bVar);
            e10.f12137a = e10.f12137a.B(c0764g, tVar2);
        } else {
            z12 = z12 || tVar2.g();
            if (sVar == null) {
                sVar = tVar2.c(C0764g.f12192d);
            }
        }
        bVar.d(e9);
        l5.h hVar2 = e9.f14190b;
        if (sVar != null) {
            i9 = new C0978a(new o5.m(sVar, hVar2.f14187g), true, false);
        } else {
            i9 = bVar.i(e9);
            if (!i9.f14162b) {
                o5.s sVar2 = o5.k.f14683e;
                for (Map.Entry entry : e10.f12137a.D(c0764g).f13394b) {
                    t tVar3 = (t) ((C0869g) entry.getValue()).f13393a;
                    boolean z13 = z8;
                    if (tVar3 != null && (c3 = tVar3.c(C0764g.f12192d)) != null) {
                        sVar2 = sVar2.l((o5.c) entry.getKey(), c3);
                    }
                    z8 = z13;
                }
                z9 = z8;
                for (o5.q qVar : i9.f14161a.f14685a) {
                    if (!sVar2.h(qVar.f14694a)) {
                        sVar2 = sVar2.l(qVar.f14694a, qVar.f14695b);
                    }
                }
                i9 = new C0978a(new o5.m(sVar2, hVar2.f14187g), false, false);
                z10 = tVar2.h(e9) != null ? z9 : false;
                if (!z10 && !hVar2.h()) {
                    HashMap hashMap2 = e10.f12140d;
                    AbstractC0876n.b("View does not exist but we have a tag", !hashMap2.containsKey(e9));
                    long j9 = e10.f12145i;
                    e10.f12145i = 1 + j9;
                    F f9 = new F(j9);
                    hashMap2.put(e9, f9);
                    e10.f12139c.put(f9, e9);
                }
                M m2 = e10.f12138b;
                m2.getClass();
                b5.m mVar = new b5.m(18, (Object) c0764g, (Object) m2, false);
                l5.i e11 = abstractC0763f.e();
                l5.j f10 = tVar2.f(e11, mVar, i9);
                hVar = e11.f14190b;
                if (!hVar.h()) {
                    HashSet hashSet = new HashSet();
                    Iterator it = ((C0978a) f10.f14193c.f14178b).f14161a.f14685a.iterator();
                    while (it.hasNext()) {
                        hashSet.add(((o5.q) it.next()).f14694a);
                    }
                    tVar2.f12254b.f(e11, hashSet);
                }
                hashMap = tVar2.f12253a;
                if (!hashMap.containsKey(hVar)) {
                    hashMap.put(hVar, f10);
                }
                hashMap.put(hVar, f10);
                f10.f14194d.add(abstractC0763f);
                C0978a c0978a = (C0978a) f10.f14193c.f14178b;
                ArrayList arrayList = new ArrayList();
                for (o5.q qVar2 : c0978a.f14161a.f14685a) {
                    arrayList.add(new C0980c(2, o5.m.k(qVar2.f14695b), qVar2.f14694a, null, null));
                }
                z11 = c0978a.f14162b;
                o5.m mVar2 = c0978a.f14161a;
                if (z11) {
                    arrayList.add(new C0980c(5, mVar2, null, null, null));
                }
                ArrayList a2 = f10.a(arrayList, mVar2, abstractC0763f);
                if (!z10 && !z12 && !this.f12261b) {
                    l5.j h9 = tVar2.h(e9);
                    m = e10.m(e9);
                    M m8 = new M(e10, h9);
                    e10.f12142f.d(E.k(e9), m, m8, m8);
                    C0869g D8 = e10.f12137a.D(e9.f14189a);
                    if (m == null) {
                        AbstractC0876n.b("If we're adding a query, it shouldn't be shadowed", !((t) D8.f13393a).g());
                        return a2;
                    }
                    androidx.lifecycle.G g2 = new androidx.lifecycle.G(e10, 11);
                    D8.getClass();
                    D8.v(C0764g.f12192d, g2, null);
                }
                return a2;
            }
        }
        z9 = true;
        if (tVar2.h(e9) != null) {
        }
        if (!z10) {
            HashMap hashMap22 = e10.f12140d;
            AbstractC0876n.b("View does not exist but we have a tag", !hashMap22.containsKey(e9));
            long j92 = e10.f12145i;
            e10.f12145i = 1 + j92;
            F f92 = new F(j92);
            hashMap22.put(e9, f92);
            e10.f12139c.put(f92, e9);
        }
        M m22 = e10.f12138b;
        m22.getClass();
        b5.m mVar3 = new b5.m(18, (Object) c0764g, (Object) m22, false);
        l5.i e112 = abstractC0763f.e();
        l5.j f102 = tVar2.f(e112, mVar3, i9);
        hVar = e112.f14190b;
        if (!hVar.h()) {
        }
        hashMap = tVar2.f12253a;
        if (!hashMap.containsKey(hVar)) {
        }
        hashMap.put(hVar, f102);
        f102.f14194d.add(abstractC0763f);
        C0978a c0978a2 = (C0978a) f102.f14193c.f14178b;
        ArrayList arrayList2 = new ArrayList();
        while (r11.hasNext()) {
        }
        z11 = c0978a2.f14162b;
        o5.m mVar22 = c0978a2.f14161a;
        if (z11) {
        }
        ArrayList a22 = f102.a(arrayList2, mVar22, abstractC0763f);
        if (!z10) {
            l5.j h92 = tVar2.h(e9);
            m = e10.m(e9);
            M m82 = new M(e10, h92);
            e10.f12142f.d(E.k(e9), m, m82, m82);
            C0869g D82 = e10.f12137a.D(e9.f14189a);
            if (m == null) {
            }
        }
        return a22;
    }
}
