package d4;

import e3.r;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import l3.n;
import l3.o;
import l3.p;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f7146a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f7147b;

    public d(p pVar) {
        this.f7146a = new HashMap(pVar.f11522a);
        this.f7147b = new HashMap(pVar.f11523b);
    }

    public void a(n nVar) {
        o oVar = new o(nVar.f11518a, m3.g.class);
        HashMap hashMap = this.f7146a;
        if (hashMap.containsKey(oVar)) {
            n nVar2 = (n) hashMap.get(oVar);
            if (nVar2.equals(nVar) && nVar.equals(nVar2)) {
                return;
            }
            throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: " + oVar);
        }
        hashMap.put(oVar, nVar);
    }

    public void b(r rVar) {
        if (rVar != null) {
            Class c6 = rVar.c();
            HashMap hashMap = this.f7147b;
            if (hashMap.containsKey(c6)) {
                r rVar2 = (r) hashMap.get(c6);
                if (rVar2.equals(rVar) && rVar.equals(rVar2)) {
                    return;
                }
                throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type" + c6);
            }
            hashMap.put(c6, rVar);
            return;
        }
        throw new NullPointerException("wrapper must be non-null");
    }

    public void c(W2.n nVar) {
        HashMap hashMap = this.f7147b;
        Object obj = hashMap.get(nVar);
        hashMap.remove(nVar);
        this.f7146a.remove(obj);
    }

    public d(int i6) {
        switch (i6) {
            case 1:
                this.f7146a = new HashMap();
                this.f7147b = new HashMap();
                return;
            default:
                this.f7146a = new HashMap();
                this.f7147b = new HashMap();
                return;
        }
    }
}
