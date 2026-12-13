package o5;

import com.google.android.gms.common.internal.D;
import d5.AbstractC0656c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class m implements Iterable {

    /* renamed from: d, reason: collision with root package name */
    public static final d5.f f14684d = new d5.f(null, Collections.EMPTY_LIST);

    /* renamed from: a, reason: collision with root package name */
    public final s f14685a;

    /* renamed from: b, reason: collision with root package name */
    public d5.f f14686b;

    /* renamed from: c, reason: collision with root package name */
    public final l f14687c;

    public m(s sVar, l lVar) {
        this.f14687c = lVar;
        this.f14685a = sVar;
        this.f14686b = null;
    }

    public static m k(s sVar) {
        return new m(sVar, u.f14698a);
    }

    public final void i() {
        if (this.f14686b == null) {
            n nVar = n.f14688a;
            l lVar = this.f14687c;
            boolean equals = lVar.equals(nVar);
            d5.f fVar = f14684d;
            if (equals) {
                this.f14686b = fVar;
                return;
            }
            ArrayList arrayList = new ArrayList();
            boolean z8 = false;
            for (q qVar : this.f14685a) {
                z8 = z8 || lVar.b(qVar.f14695b);
                arrayList.add(new q(qVar.f14694a, qVar.f14695b));
            }
            if (z8) {
                this.f14686b = new d5.f(lVar, arrayList);
            } else {
                this.f14686b = fVar;
            }
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        i();
        return D.j(this.f14686b, f14684d) ? this.f14685a.iterator() : this.f14686b.iterator();
    }

    public final m v(c cVar, s sVar) {
        s sVar2 = this.f14685a;
        s l = sVar2.l(cVar, sVar);
        d5.f fVar = this.f14686b;
        d5.f fVar2 = f14684d;
        boolean j9 = D.j(fVar, fVar2);
        l lVar = this.f14687c;
        if (j9 && !lVar.b(sVar)) {
            return new m(l, lVar, fVar2);
        }
        d5.f fVar3 = this.f14686b;
        if (fVar3 == null || D.j(fVar3, fVar2)) {
            return new m(l, lVar, null);
        }
        s r9 = sVar2.r(cVar);
        d5.f fVar4 = this.f14686b;
        q qVar = new q(cVar, r9);
        AbstractC0656c abstractC0656c = fVar4.f11450a;
        AbstractC0656c B8 = abstractC0656c.B(qVar);
        if (B8 != abstractC0656c) {
            fVar4 = new d5.f(B8);
        }
        if (!sVar.isEmpty()) {
            fVar4 = new d5.f(fVar4.f11450a.A(null, new q(cVar, sVar)));
        }
        return new m(l, lVar, fVar4);
    }

    public m(s sVar, l lVar, d5.f fVar) {
        this.f14687c = lVar;
        this.f14685a = sVar;
        this.f14686b = fVar;
    }
}
