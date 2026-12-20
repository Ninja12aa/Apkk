package wb;

import java.util.Hashtable;
import java.util.Vector;

/* loaded from: classes3.dex */
public class h {

    /* renamed from: d, reason: collision with root package name */
    private static final t[] f35602d = new t[0];

    /* renamed from: e, reason: collision with root package name */
    private static final a[] f35603e = new a[0];

    /* renamed from: a, reason: collision with root package name */
    private final u f35604a;

    /* renamed from: b, reason: collision with root package name */
    Hashtable f35605b = new Hashtable();

    /* renamed from: c, reason: collision with root package name */
    Hashtable f35606c = new Hashtable();

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        t f35607a;

        /* renamed from: b, reason: collision with root package name */
        short f35608b;

        /* renamed from: c, reason: collision with root package name */
        short f35609c;

        a() {
        }

        a(t tVar, short s10, short s11) {
            this.f35607a = tVar;
            this.f35608b = s10;
            this.f35609c = s11;
        }
    }

    public h(u uVar) {
        this.f35604a = uVar;
    }

    private boolean b(lc.u uVar, lc.u uVar2, a aVar) {
        short s10 = 0;
        short s11 = 0;
        while (uVar != uVar2) {
            p pVar = e.L;
            if (uVar == pVar) {
                break;
            }
            s10 = (short) (uVar.g() == 15 ? s10 | ((p) uVar).f35756d : s10 | 2);
            uVar = uVar.e();
            if (uVar == null) {
                uVar = pVar;
            }
            if (uVar.g() == 15) {
                s11 = (short) (s11 | ((p) uVar).f35758f);
            }
        }
        if (uVar != uVar2 || (s10 & s11) != 0) {
            return false;
        }
        aVar.f35608b = s10;
        aVar.f35609c = s11;
        return true;
    }

    private a[] d(t tVar, a aVar) {
        Object obj = this.f35605b.get(tVar);
        if (obj == null) {
            Hashtable hashtable = this.f35605b;
            a[] aVarArr = f35603e;
            hashtable.put(tVar, aVarArr);
            return aVarArr;
        }
        if (obj instanceof a[]) {
            return (a[]) obj;
        }
        Vector vector = (Vector) obj;
        Vector vector2 = new Vector();
        for (int size = vector.size() - 1; size >= 0; size--) {
            t tVar2 = (t) vector.elementAt(size);
            if (b(tVar2.f35776c, tVar.f35776c, aVar)) {
                short s10 = aVar.f35608b;
                short s11 = aVar.f35609c;
                vector2.addElement(new a(tVar2, s10, s11));
                a[] d10 = d(tVar2, aVar);
                for (int length = d10.length - 1; length >= 0; length--) {
                    a aVar2 = d10[length];
                    short s12 = (short) (aVar2.f35608b | s10);
                    short s13 = (short) (aVar2.f35609c | s11);
                    if ((s12 & s13) == 0) {
                        vector2.addElement(new a(aVar2.f35607a, s12, s13));
                    }
                }
            }
        }
        a[] aVarArr2 = new a[vector2.size()];
        for (int size2 = vector2.size() - 1; size2 >= 0; size2--) {
            aVarArr2[size2] = (a) vector2.elementAt(size2);
        }
        this.f35605b.put(tVar, aVarArr2);
        return aVarArr2;
    }

    private boolean h(lc.u uVar, lc.u uVar2, short s10) {
        short s11 = 0;
        while (uVar != uVar2) {
            p pVar = e.L;
            if (uVar == pVar) {
                break;
            }
            s11 = (short) (uVar.g() == 15 ? s11 | ((p) uVar).f35756d : s11 | 2);
            uVar = uVar.e();
            if (uVar == null) {
                uVar = pVar;
            }
            if (uVar.g() == 15) {
                s10 = (short) (s10 | ((p) uVar).f35758f);
            }
        }
        if (uVar == uVar2) {
            return (s11 & s10) == 0;
        }
        if (uVar2.g() != 16) {
            return false;
        }
        android.support.v4.media.session.b.a(uVar2);
        throw null;
    }

    public void a(t[] tVarArr) {
        for (int length = tVarArr.length - 1; length >= 0; length--) {
            t tVar = tVarArr[length];
            t tVar2 = tVar.f35785l;
            Vector vector = (Vector) this.f35605b.get(tVar2);
            if (vector == null) {
                vector = new Vector();
                this.f35605b.put(tVar2, vector);
            }
            vector.addElement(tVar);
        }
    }

    public t c(ic.c cVar, t tVar) {
        t s10;
        if (cVar.f29469b == tVar.f35774a && cVar.f29471d == tVar.f35775b) {
            return tVar;
        }
        if (tVar.f35779f == 1 && (tVar.f35781h & 4) == 0 && (s10 = this.f35604a.s(cVar)) != null && g(s10, tVar, tVar.f35781h)) {
            return s10;
        }
        return null;
    }

    public t[] e(t tVar) {
        Object obj = this.f35606c.get(tVar);
        if (obj != null) {
            return (t[]) obj;
        }
        if ((tVar.f35781h & 4) != 0) {
            Hashtable hashtable = this.f35606c;
            t[] tVarArr = f35602d;
            hashtable.put(tVar, tVarArr);
            return tVarArr;
        }
        a[] d10 = d(tVar, new a());
        int length = d10.length;
        t[] tVarArr2 = new t[length];
        int i10 = 0;
        for (a aVar : d10) {
            if ((tVar.f35781h & aVar.f35608b) == 0) {
                tVarArr2[i10] = aVar.f35607a;
                i10++;
            }
        }
        if (i10 < length) {
            t[] tVarArr3 = new t[i10];
            System.arraycopy(tVarArr2, 0, tVarArr3, 0, i10);
            tVarArr2 = tVarArr3;
        }
        this.f35606c.put(tVar, tVarArr2);
        return tVarArr2;
    }

    public void f() {
        this.f35605b.clear();
        this.f35606c.clear();
    }

    protected boolean g(t tVar, t tVar2, short s10) {
        if (tVar == tVar2) {
            return true;
        }
        if ((s10 & 4) != 0) {
            return false;
        }
        t tVar3 = tVar.f35785l;
        while (tVar3 != null && tVar3 != tVar2) {
            tVar3 = tVar3.f35785l;
        }
        if (tVar3 == null) {
            return false;
        }
        return h(tVar.f35776c, tVar2.f35776c, s10);
    }
}
