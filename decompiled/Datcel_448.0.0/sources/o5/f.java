package o5;

import d5.AbstractC0656c;
import d5.C0655b;
import g5.C0764g;
import j5.AbstractC0876n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.utils.StringUtils;
import r2.AbstractC1198l;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public class f implements s {

    /* renamed from: d, reason: collision with root package name */
    public static final B.g f14668d = new B.g(6);

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0656c f14669a;

    /* renamed from: b, reason: collision with root package name */
    public final s f14670b;

    /* renamed from: c, reason: collision with root package name */
    public String f14671c;

    public f() {
        this.f14671c = null;
        this.f14669a = new C0655b(f14668d);
        this.f14670b = k.f14683e;
    }

    @Override // o5.s
    public c e(c cVar) {
        return (c) this.f14669a.y(cVar);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (!g().equals(fVar.g())) {
            return false;
        }
        AbstractC0656c abstractC0656c = this.f14669a;
        int size = abstractC0656c.size();
        AbstractC0656c abstractC0656c2 = fVar.f14669a;
        if (size != abstractC0656c2.size()) {
            return false;
        }
        Iterator it = abstractC0656c.iterator();
        Iterator it2 = abstractC0656c2.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Map.Entry entry2 = (Map.Entry) it2.next();
            if (!((c) entry.getKey()).equals(entry2.getKey()) || !((s) entry.getValue()).equals(entry2.getValue())) {
                return false;
            }
        }
        if (it.hasNext() || it2.hasNext()) {
            throw new IllegalStateException("Something went wrong internally.");
        }
        return true;
    }

    @Override // o5.s
    public s f(C0764g c0764g, s sVar) {
        c z8 = c0764g.z();
        if (z8 == null) {
            return sVar;
        }
        if (!z8.equals(c.f14662d)) {
            return l(z8, r(z8).f(c0764g.C(), sVar));
        }
        AbstractC0876n.c(AbstractC1198l.l(sVar));
        return j(sVar);
    }

    @Override // o5.s
    public s g() {
        return this.f14670b;
    }

    @Override // o5.s
    public Object getValue() {
        return s(false);
    }

    @Override // o5.s
    public boolean h(c cVar) {
        return !r(cVar).isEmpty();
    }

    public int hashCode() {
        Iterator it = iterator();
        int i9 = 0;
        while (it.hasNext()) {
            q qVar = (q) it.next();
            i9 = AbstractC1330t.a(i9 * 31, 17, qVar.f14694a.f14664a) + qVar.f14695b.hashCode();
        }
        return i9;
    }

    @Override // java.lang.Comparable
    /* renamed from: i */
    public int compareTo(s sVar) {
        if (isEmpty()) {
            return sVar.isEmpty() ? 0 : -1;
        }
        if (sVar.o() || sVar.isEmpty()) {
            return 1;
        }
        return sVar == s.f14696p ? -1 : 0;
    }

    @Override // o5.s
    public boolean isEmpty() {
        return this.f14669a.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new d5.e(this.f14669a.iterator(), 1);
    }

    @Override // o5.s
    public s j(s sVar) {
        AbstractC0656c abstractC0656c = this.f14669a;
        return abstractC0656c.isEmpty() ? k.f14683e : new f(abstractC0656c, sVar);
    }

    public final void k(e eVar, boolean z8) {
        AbstractC0656c abstractC0656c = this.f14669a;
        if (!z8 || g().isEmpty()) {
            abstractC0656c.z(eVar);
        } else {
            abstractC0656c.z(new d(this, eVar));
        }
    }

    @Override // o5.s
    public s l(c cVar, s sVar) {
        if (cVar.equals(c.f14662d)) {
            return j(sVar);
        }
        AbstractC0656c abstractC0656c = this.f14669a;
        if (abstractC0656c.i(cVar)) {
            abstractC0656c = abstractC0656c.B(cVar);
        }
        if (!sVar.isEmpty()) {
            abstractC0656c = abstractC0656c.A(sVar, cVar);
        }
        return abstractC0656c.isEmpty() ? k.f14683e : new f(abstractC0656c, this.f14670b);
    }

    @Override // o5.s
    public s m(C0764g c0764g) {
        c z8 = c0764g.z();
        return z8 == null ? this : r(z8).m(c0764g.C());
    }

    @Override // o5.s
    public String n(int i9) {
        boolean z8;
        if (i9 != 1) {
            throw new IllegalArgumentException("Hashes on children nodes only supported for V1");
        }
        StringBuilder sb = new StringBuilder();
        s sVar = this.f14670b;
        if (!sVar.isEmpty()) {
            sb.append("priority:");
            sb.append(sVar.n(1));
            sb.append(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = iterator();
        loop0: while (true) {
            z8 = false;
            while (it.hasNext()) {
                q qVar = (q) it.next();
                arrayList.add(qVar);
                if (z8 || !qVar.f14695b.g().isEmpty()) {
                    z8 = true;
                }
            }
        }
        if (z8) {
            Collections.sort(arrayList, u.f14698a);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            q qVar2 = (q) it2.next();
            String u6 = qVar2.f14695b.u();
            if (!u6.equals(StringUtils.EMPTY)) {
                sb.append(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
                sb.append(qVar2.f14694a.f14664a);
                sb.append(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
                sb.append(u6);
            }
        }
        return sb.toString();
    }

    @Override // o5.s
    public boolean o() {
        return false;
    }

    @Override // o5.s
    public int q() {
        return this.f14669a.size();
    }

    @Override // o5.s
    public s r(c cVar) {
        if (cVar.equals(c.f14662d)) {
            s sVar = this.f14670b;
            if (!sVar.isEmpty()) {
                return sVar;
            }
        }
        AbstractC0656c abstractC0656c = this.f14669a;
        return abstractC0656c.i(cVar) ? (s) abstractC0656c.k(cVar) : k.f14683e;
    }

    @Override // o5.s
    public Object s(boolean z8) {
        Integer g2;
        if (isEmpty()) {
            return null;
        }
        HashMap hashMap = new HashMap();
        boolean z9 = true;
        int i9 = 0;
        int i10 = 0;
        for (Map.Entry entry : this.f14669a) {
            String str = ((c) entry.getKey()).f14664a;
            hashMap.put(str, ((s) entry.getValue()).s(z8));
            i9++;
            if (z9) {
                if ((str.length() > 1 && str.charAt(0) == '0') || (g2 = AbstractC0876n.g(str)) == null || g2.intValue() < 0) {
                    z9 = false;
                } else if (g2.intValue() > i10) {
                    i10 = g2.intValue();
                }
            }
        }
        if (z8 || !z9 || i10 >= i9 * 2) {
            if (z8) {
                s sVar = this.f14670b;
                if (!sVar.isEmpty()) {
                    hashMap.put(".priority", sVar.getValue());
                }
            }
            return hashMap;
        }
        ArrayList arrayList = new ArrayList(i10 + 1);
        for (int i11 = 0; i11 <= i10; i11++) {
            arrayList.add(hashMap.get(StringUtils.EMPTY + i11));
        }
        return arrayList;
    }

    @Override // o5.s
    public Iterator t() {
        return new d5.e(this.f14669a.t(), 1);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        v(0, sb);
        return sb.toString();
    }

    @Override // o5.s
    public String u() {
        if (this.f14671c == null) {
            String n2 = n(1);
            this.f14671c = n2.isEmpty() ? StringUtils.EMPTY : AbstractC0876n.e(n2);
        }
        return this.f14671c;
    }

    public final void v(int i9, StringBuilder sb) {
        int i10;
        AbstractC0656c abstractC0656c = this.f14669a;
        boolean isEmpty = abstractC0656c.isEmpty();
        s sVar = this.f14670b;
        if (isEmpty && sVar.isEmpty()) {
            sb.append("{ }");
            return;
        }
        sb.append("{\n");
        Iterator it = abstractC0656c.iterator();
        while (true) {
            i10 = 0;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            int i11 = i9 + 2;
            while (i10 < i11) {
                sb.append(StringUtils.SPACE);
                i10++;
            }
            sb.append(((c) entry.getKey()).f14664a);
            sb.append("=");
            if (entry.getValue() instanceof f) {
                ((f) entry.getValue()).v(i11, sb);
            } else {
                sb.append(((s) entry.getValue()).toString());
            }
            sb.append("\n");
        }
        if (!sVar.isEmpty()) {
            int i12 = i9 + 2;
            for (int i13 = 0; i13 < i12; i13++) {
                sb.append(StringUtils.SPACE);
            }
            sb.append(".priority=");
            sb.append(sVar.toString());
            sb.append("\n");
        }
        while (i10 < i9) {
            sb.append(StringUtils.SPACE);
            i10++;
        }
        sb.append("}");
    }

    public f(AbstractC0656c abstractC0656c, s sVar) {
        this.f14671c = null;
        if (abstractC0656c.isEmpty() && !sVar.isEmpty()) {
            throw new IllegalArgumentException("Can't create empty ChildrenNode with priority!");
        }
        this.f14670b = sVar;
        this.f14669a = abstractC0656c;
    }
}
