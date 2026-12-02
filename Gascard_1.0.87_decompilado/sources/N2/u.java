package N2;

import O2.AbstractC0384x0;
import O3.A;
import android.util.Base64;
import b3.InterfaceC0734a;
import com.google.firebase.components.ComponentRegistrar;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.security.Provider;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import javax.crypto.KeyAgreement;
import m4.C1402a;
import n4.C1487b;
import t1.C1699e;
import w3.C1870a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class u implements E4.c, InterfaceC0734a, w3.d, U3.p, w3.c, r3.k {

    /* renamed from: H, reason: collision with root package name */
    public static u f2244H;

    /* renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ u f2245L = new Object();

    @Override // w3.d
    public List a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (C1870a c1870a : componentRegistrar.getComponents()) {
            String str = c1870a.f13944a;
            if (str != null) {
                c1870a = new C1870a(str, c1870a.f13945b, c1870a.f13946c, c1870a.f13947d, c1870a.f13948e, new A.h(str, 12, c1870a), c1870a.f13950g);
            }
            arrayList.add(c1870a);
        }
        return arrayList;
    }

    public String b(List list) {
        G5.i.f("list", list);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(list);
        objectOutputStream.flush();
        String encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        G5.i.e("encodeToString(...)", encodeToString);
        return encodeToString;
    }

    @Override // r3.k
    public Object c(String str, Provider provider) {
        if (provider == null) {
            return KeyAgreement.getInstance(str);
        }
        return KeyAgreement.getInstance(str, provider);
    }

    public C1699e d() {
        C1699e c1699e;
        C1699e c1699e2 = C1699e.f12941g;
        if (c1699e2 == null) {
            synchronized (this) {
                c1699e = C1699e.f12941g;
                if (c1699e == null) {
                    G0.c a6 = G0.c.a(t1.s.a());
                    G5.i.e("getInstance(applicationContext)", a6);
                    C1699e c1699e3 = new C1699e(a6, new A(1));
                    C1699e.f12941g = c1699e3;
                    c1699e = c1699e3;
                }
            }
            return c1699e;
        }
        return c1699e2;
    }

    @Override // b3.InterfaceC0734a
    public /* synthetic */ Object i(b3.i iVar) {
        return null;
    }

    @Override // w3.c
    public Object j(l3.q qVar) {
        return new C1487b(qVar.d(C1402a.class));
    }

    @Override // E4.c
    public void l(E4.d dVar) {
        int i6;
        String str = dVar.f907a;
        int i7 = dVar.f910d;
        int length = str.length();
        if (i7 < length) {
            char charAt = str.charAt(i7);
            i6 = 0;
            while (AbstractC0384x0.c(charAt) && i7 < length) {
                i6++;
                i7++;
                if (i7 < length) {
                    charAt = str.charAt(i7);
                }
            }
        } else {
            i6 = 0;
        }
        if (i6 >= 2) {
            char charAt2 = str.charAt(dVar.f910d);
            char charAt3 = str.charAt(dVar.f910d + 1);
            if (AbstractC0384x0.c(charAt2) && AbstractC0384x0.c(charAt3)) {
                dVar.d((char) ((charAt3 - '0') + ((charAt2 - '0') * 10) + 130));
                dVar.f910d += 2;
                return;
            } else {
                throw new IllegalArgumentException("not digits: " + charAt2 + charAt3);
            }
        }
        char a6 = dVar.a();
        int f2 = AbstractC0384x0.f(str, dVar.f910d, 0);
        if (f2 != 0) {
            if (f2 != 1) {
                if (f2 != 2) {
                    if (f2 != 3) {
                        if (f2 != 4) {
                            if (f2 == 5) {
                                dVar.d((char) 231);
                                dVar.f911e = 5;
                                return;
                            }
                            throw new IllegalStateException("Illegal mode: ".concat(String.valueOf(f2)));
                        }
                        dVar.d((char) 240);
                        dVar.f911e = 4;
                        return;
                    }
                    dVar.d((char) 238);
                    dVar.f911e = 3;
                    return;
                }
                dVar.d((char) 239);
                dVar.f911e = 2;
                return;
            }
            dVar.d((char) 230);
            dVar.f911e = 1;
            return;
        }
        if (AbstractC0384x0.d(a6)) {
            dVar.d((char) 235);
            dVar.d((char) (a6 - 127));
            dVar.f910d++;
        } else {
            dVar.d((char) (a6 + 1));
            dVar.f910d++;
        }
    }

    @Override // U3.p
    public Object n() {
        return new LinkedHashMap();
    }
}
