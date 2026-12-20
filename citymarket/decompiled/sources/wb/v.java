package wb;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

/* loaded from: classes3.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    Hashtable f35790a = new Hashtable();

    /* renamed from: b, reason: collision with root package name */
    e f35791b = null;

    public e a(String str) {
        return str == null ? this.f35791b : (e) this.f35790a.get(str);
    }

    public e[] b() {
        int i10 = 0;
        int size = this.f35790a.size() + (this.f35791b == null ? 0 : 1);
        e[] eVarArr = new e[size];
        Enumeration elements = this.f35790a.elements();
        while (elements.hasMoreElements()) {
            eVarArr[i10] = (e) elements.nextElement();
            i10++;
        }
        e eVar = this.f35791b;
        if (eVar != null) {
            eVarArr[size - 1] = eVar;
        }
        return eVarArr;
    }

    public void c(e eVar) {
        if (eVar.P() == null) {
            this.f35791b = eVar;
        } else {
            this.f35790a.put(eVar.P(), eVar);
        }
    }

    public boolean d(e eVar, boolean z10) {
        e a10 = a(eVar.f35517a);
        if (a10 != null) {
            return a10 == eVar;
        }
        if (!z10) {
            c(eVar);
            return true;
        }
        Vector K = eVar.K();
        if (K == null) {
            c(eVar);
            return true;
        }
        Vector vector = (Vector) K.clone();
        for (int i10 = 0; i10 < vector.size(); i10++) {
            e eVar2 = (e) vector.elementAt(i10);
            e a11 = a(eVar2.f35517a);
            if (a11 == null) {
                Vector K2 = eVar2.K();
                if (K2 != null) {
                    for (int size = K2.size() - 1; size >= 0; size--) {
                        e eVar3 = (e) K2.elementAt(size);
                        if (!vector.contains(eVar3)) {
                            vector.addElement(eVar3);
                        }
                    }
                }
            } else if (a11 != eVar2) {
                return false;
            }
        }
        c(eVar);
        for (int size2 = vector.size() - 1; size2 >= 0; size2--) {
            c((e) vector.elementAt(size2));
        }
        return true;
    }

    public boolean e(e eVar, boolean z10, boolean z11) {
        Vector K;
        if (!z11) {
            return d(eVar, z10);
        }
        if (a(eVar.f35517a) == null) {
            c(eVar);
        }
        if (!z10 || (K = eVar.K()) == null) {
            return true;
        }
        Vector vector = (Vector) K.clone();
        for (int i10 = 0; i10 < vector.size(); i10++) {
            e eVar2 = (e) vector.elementAt(i10);
            if (a(eVar2.f35517a) == null) {
                Vector K2 = eVar2.K();
                if (K2 != null) {
                    for (int size = K2.size() - 1; size >= 0; size--) {
                        e eVar3 = (e) K2.elementAt(size);
                        if (!vector.contains(eVar3)) {
                            vector.addElement(eVar3);
                        }
                    }
                }
            } else {
                vector.remove(eVar2);
            }
        }
        for (int size2 = vector.size() - 1; size2 >= 0; size2--) {
            c((e) vector.elementAt(size2));
        }
        return true;
    }

    public void f() {
        this.f35791b = null;
        this.f35790a.clear();
    }
}
