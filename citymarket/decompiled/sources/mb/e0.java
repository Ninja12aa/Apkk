package mb;

import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

/* loaded from: classes3.dex */
public class e0 extends i {
    protected transient List A;
    protected transient ReferenceQueue B;
    protected transient List C;
    protected transient ReferenceQueue D;
    protected Hashtable E;
    protected boolean F;
    a G;

    class a implements Serializable {

        /* renamed from: a, reason: collision with root package name */
        mb.a f31304a;

        /* renamed from: b, reason: collision with root package name */
        String f31305b;

        a() {
        }
    }

    public e0() {
        this.F = false;
    }

    private void e2(n0 n0Var, n0 n0Var2, boolean z10) {
        if (l0.a("DOMNodeInserted").f31379c > 0) {
            nb.b bVar = new nb.b();
            bVar.a("DOMNodeInserted", true, false, n0Var, null, null, null, (short) 0);
            x1(n0Var2, bVar);
        }
        if (l0.a("DOMNodeInsertedIntoDocument").f31379c > 0) {
            a aVar = this.G;
            n0 n0Var3 = aVar != null ? (n0) aVar.f31304a.I() : n0Var;
            if (n0Var3 != null) {
                n0 n0Var4 = n0Var3;
                while (n0Var3 != null) {
                    n0Var4 = n0Var3;
                    n0Var3 = n0Var3.t0() == 2 ? (n0) ((mb.a) n0Var3).I() : n0Var3.X0();
                }
                if (n0Var4.t0() == 9) {
                    nb.b bVar2 = new nb.b();
                    bVar2.a("DOMNodeInsertedIntoDocument", false, false, null, null, null, null, (short) 0);
                    b2(n0Var2, bVar2);
                }
            }
        }
        if (z10) {
            return;
        }
        a2(n0Var, this.G);
    }

    private void f2(n0 n0Var, String str, String str2, boolean z10) {
        if (z10) {
            return;
        }
        if (l0.a("DOMCharacterDataModified").f31379c > 0) {
            nb.b bVar = new nb.b();
            bVar.a("DOMCharacterDataModified", true, false, null, str, str2, null, (short) 0);
            x1(n0Var, bVar);
        }
        a2(n0Var, this.G);
    }

    private void g2(n0 n0Var, n0 n0Var2, boolean z10) {
        n0 n0Var3;
        if (!z10) {
            o2(n0Var);
        }
        if (l0.a("DOMNodeRemoved").f31379c > 0) {
            nb.b bVar = new nb.b();
            bVar.a("DOMNodeRemoved", true, false, n0Var, null, null, null, (short) 0);
            x1(n0Var2, bVar);
        }
        if (l0.a("DOMNodeRemovedFromDocument").f31379c > 0) {
            a aVar = this.G;
            n0 n0Var4 = aVar != null ? (n0) aVar.f31304a.I() : this;
            if (n0Var4 != null) {
                do {
                    n0Var3 = n0Var4;
                    n0Var4 = n0Var4.X0();
                } while (n0Var4 != null);
                if (n0Var3.t0() == 9) {
                    nb.b bVar2 = new nb.b();
                    bVar2.a("DOMNodeRemovedFromDocument", false, false, null, null, null, null, (short) 0);
                    b2(n0Var2, bVar2);
                }
            }
        }
    }

    private void h2(n0 n0Var) {
        l2();
        Iterator it = this.A.iterator();
        while (it.hasNext()) {
            android.support.v4.media.session.b.a(((Reference) it.next()).get());
            it.remove();
        }
    }

    private void i2(n0 n0Var) {
        m2();
        Iterator it = this.C.iterator();
        while (it.hasNext()) {
            android.support.v4.media.session.b.a(((Reference) it.next()).get());
            it.remove();
        }
    }

    private void j2(n0 n0Var) {
        m2();
        Iterator it = this.C.iterator();
        while (it.hasNext()) {
            android.support.v4.media.session.b.a(((Reference) it.next()).get());
            it.remove();
        }
    }

    private void k2(e eVar) {
        m2();
        Iterator it = this.C.iterator();
        while (it.hasNext()) {
            android.support.v4.media.session.b.a(((Reference) it.next()).get());
            it.remove();
        }
    }

    private void l2() {
        n2(this.B, this.A);
    }

    private void m2() {
        n2(this.D, this.C);
    }

    private void n2(ReferenceQueue referenceQueue, List list) {
        Reference poll = referenceQueue.poll();
        int i10 = 0;
        while (poll != null) {
            i10++;
            poll = referenceQueue.poll();
        }
        if (i10 > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Reference) it.next()).get() == null) {
                    it.remove();
                    i10--;
                    if (i10 <= 0) {
                        return;
                    }
                }
            }
        }
    }

    @Override // mb.i
    boolean A1() {
        return this.F;
    }

    @Override // mb.i
    void F1(n0 n0Var, n0 n0Var2, boolean z10) {
        if (this.F) {
            e2(n0Var, n0Var2, z10);
        }
        if (this.C != null) {
            i2(n0Var2);
        }
    }

    @Override // mb.i
    void G1(n0 n0Var, boolean z10) {
        if (!this.F || z10) {
            return;
        }
        o2(n0Var);
    }

    @Override // mb.i
    void J1(mb.a aVar, String str) {
        if (this.F) {
            Z1(aVar, aVar, str, (short) 1);
        }
    }

    @Override // mb.i
    void K1(n0 n0Var, String str, String str2, boolean z10) {
        if (this.F) {
            f2(n0Var, str, str2, z10);
        }
    }

    @Override // mb.i
    void L1(n0 n0Var, boolean z10) {
        if (!this.F || z10) {
            return;
        }
        o2(n0Var);
    }

    @Override // mb.i
    void O1(n0 n0Var, boolean z10) {
        if (!this.F || z10) {
            return;
        }
        a2(n0Var, this.G);
    }

    @Override // mb.i
    void P1(n0 n0Var, n0 n0Var2, boolean z10) {
        if (this.A != null) {
            h2(n0Var2);
        }
        if (this.C != null) {
            j2(n0Var2);
        }
        if (this.F) {
            g2(n0Var, n0Var2, z10);
        }
    }

    @Override // mb.i
    void Q1(e eVar) {
        if (this.C != null) {
            k2(eVar);
        }
    }

    @Override // mb.i
    void R1(mb.a aVar, mb.a aVar2) {
        if (this.F) {
            if (aVar2 == null) {
                Z1(aVar.f31384a, aVar, null, (short) 2);
            } else {
                Z1(aVar.f31384a, aVar, aVar2.D(), (short) 1);
            }
        }
    }

    @Override // mb.i
    void U1(boolean z10) {
        this.F = z10;
    }

    protected void Z1(n0 n0Var, mb.a aVar, String str, short s10) {
        n0 n0Var2;
        if (aVar != null) {
            l0 a10 = l0.a("DOMAttrModified");
            n0Var2 = (n0) aVar.I();
            if (a10.f31379c > 0 && n0Var2 != null) {
                nb.b bVar = new nb.b();
                bVar.a("DOMAttrModified", true, false, aVar, str, aVar.D(), aVar.U(), s10);
                n0Var2.z0(bVar);
            }
        } else {
            n0Var2 = null;
        }
        if (l0.a("DOMSubtreeModified").f31379c > 0) {
            nb.b bVar2 = new nb.b();
            bVar2.a("DOMSubtreeModified", true, false, null, null, null, null, (short) 0);
            if (aVar == null) {
                x1(n0Var, bVar2);
                return;
            }
            x1(aVar, bVar2);
            if (n0Var2 != null) {
                x1(n0Var2, bVar2);
            }
        }
    }

    protected void a2(n0 n0Var, a aVar) {
        if (aVar != null) {
            Z1(n0Var, aVar.f31304a, aVar.f31305b, (short) 1);
        } else {
            Z1(n0Var, null, null, (short) 0);
        }
    }

    protected void b2(he.n nVar, ie.a aVar) {
        ((n0) nVar).z0(aVar);
        if (nVar.t0() == 1) {
            he.m e10 = nVar.e();
            for (int length = e10.getLength() - 1; length >= 0; length--) {
                c2(e10.d(length), aVar);
            }
        }
        c2(nVar.getFirstChild(), aVar);
    }

    protected void c2(he.n nVar, ie.a aVar) {
        if (nVar == null) {
            return;
        }
        ((n0) nVar).z0(aVar);
        if (nVar.t0() == 1) {
            he.m e10 = nVar.e();
            for (int length = e10.getLength() - 1; length >= 0; length--) {
                c2(e10.d(length), aVar);
            }
        }
        c2(nVar.getFirstChild(), aVar);
        c2(nVar.m(), aVar);
    }

    protected Vector d2(n0 n0Var) {
        Hashtable hashtable = this.E;
        if (hashtable == null) {
            return null;
        }
        return (Vector) hashtable.get(n0Var);
    }

    @Override // mb.v0, mb.f, mb.n0, he.n
    public he.n j(boolean z10) {
        e0 e0Var = new e0();
        k1(this, e0Var, (short) 1);
        p1(e0Var, z10);
        e0Var.F = this.F;
        return e0Var;
    }

    protected void o2(n0 n0Var) {
        this.G = null;
        if (l0.a("DOMAttrModified").f31379c > 0) {
            while (n0Var != null) {
                short t02 = n0Var.t0();
                if (t02 == 2) {
                    a aVar = new a();
                    mb.a aVar2 = (mb.a) n0Var;
                    aVar.f31304a = aVar2;
                    aVar.f31305b = aVar2.D();
                    this.G = aVar;
                    return;
                }
                if (t02 != 5 && t02 != 3) {
                    return;
                } else {
                    n0Var = n0Var.X0();
                }
            }
        }
    }

    @Override // mb.i
    protected boolean x1(n0 n0Var, ie.a aVar) {
        String str;
        if (aVar == null) {
            return false;
        }
        nb.a aVar2 = (nb.a) aVar;
        if (!aVar2.f31937e || (str = aVar2.f31933a) == null || str.length() == 0) {
            throw new ie.b((short) 0, l.a("http://www.w3.org/dom/DOMTR", "UNSPECIFIED_EVENT_TYPE_ERR", null));
        }
        l0 a10 = l0.a(aVar2.b());
        if (a10.f31379c == 0) {
            return aVar2.f31941i;
        }
        aVar2.f31934b = n0Var;
        aVar2.f31940h = false;
        aVar2.f31941i = false;
        ArrayList arrayList = new ArrayList(10);
        for (he.n z10 = n0Var.z(); z10 != null; z10 = z10.z()) {
            arrayList.add(z10);
        }
        if (a10.f31377a > 0) {
            aVar2.f31936d = (short) 1;
            for (int size = arrayList.size() - 1; size >= 0 && !aVar2.f31940h; size--) {
                n0 n0Var2 = (n0) arrayList.get(size);
                aVar2.f31935c = n0Var2;
                Vector d22 = d2(n0Var2);
                if (d22 != null) {
                    Vector vector = (Vector) d22.clone();
                    if (vector.size() > 0) {
                        android.support.v4.media.session.b.a(vector.elementAt(0));
                        throw null;
                    }
                }
            }
        }
        if (a10.f31378b > 0) {
            aVar2.f31936d = (short) 2;
            aVar2.f31935c = n0Var;
            Vector d23 = d2(n0Var);
            if (!aVar2.f31940h && d23 != null) {
                Vector vector2 = (Vector) d23.clone();
                if (vector2.size() > 0) {
                    android.support.v4.media.session.b.a(vector2.elementAt(0));
                    throw null;
                }
            }
            if (aVar2.f31938f) {
                aVar2.f31936d = (short) 3;
                int size2 = arrayList.size();
                for (int i10 = 0; i10 < size2 && !aVar2.f31940h; i10++) {
                    n0 n0Var3 = (n0) arrayList.get(i10);
                    aVar2.f31935c = n0Var3;
                    Vector d24 = d2(n0Var3);
                    if (d24 != null) {
                        Vector vector3 = (Vector) d24.clone();
                        if (vector3.size() > 0) {
                            android.support.v4.media.session.b.a(vector3.elementAt(0));
                            throw null;
                        }
                    }
                }
            }
        }
        return aVar2.f31941i;
    }

    @Override // he.g
    public he.f y() {
        return j.b();
    }

    public e0(boolean z10) {
        super(z10);
        this.F = false;
    }
}
