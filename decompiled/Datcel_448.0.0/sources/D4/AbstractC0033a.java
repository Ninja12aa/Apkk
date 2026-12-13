package D4;

import N4.C0172h;
import N4.C0187x;
import N4.J;
import N4.m0;
import N4.p0;
import N4.s0;
import N4.u0;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* renamed from: D4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0033a {
    static {
        g[] gVarArr = {new g(0, C4.a.class)};
        HashMap hashMap = new HashMap();
        for (int i9 = 0; i9 < 1; i9++) {
            g gVar = gVarArr[i9];
            boolean containsKey = hashMap.containsKey(gVar.f1445a);
            Class cls = gVar.f1445a;
            if (containsKey) {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls.getCanonicalName());
            }
            hashMap.put(cls, gVar);
        }
        Class cls2 = gVarArr[0].f1445a;
        Collections.unmodifiableMap(hashMap);
        g[] gVarArr2 = {new g(3, C4.a.class)};
        HashMap hashMap2 = new HashMap();
        g gVar2 = gVarArr2[0];
        boolean containsKey2 = hashMap2.containsKey(gVar2.f1445a);
        Class cls3 = gVar2.f1445a;
        if (containsKey2) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls3.getCanonicalName());
        }
        hashMap2.put(cls3, gVar2);
        Class cls4 = gVarArr2[0].f1445a;
        Collections.unmodifiableMap(hashMap2);
        g[] gVarArr3 = {new g(4, C4.a.class)};
        HashMap hashMap3 = new HashMap();
        g gVar3 = gVarArr3[0];
        boolean containsKey3 = hashMap3.containsKey(gVar3.f1445a);
        Class cls5 = gVar3.f1445a;
        if (containsKey3) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls5.getCanonicalName());
        }
        hashMap3.put(cls5, gVar3);
        Class cls6 = gVarArr3[0].f1445a;
        Collections.unmodifiableMap(hashMap3);
        g[] gVarArr4 = {new g(2, C4.a.class)};
        HashMap hashMap4 = new HashMap();
        g gVar4 = gVarArr4[0];
        boolean containsKey4 = hashMap4.containsKey(gVar4.f1445a);
        Class cls7 = gVar4.f1445a;
        if (containsKey4) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls7.getCanonicalName());
        }
        hashMap4.put(cls7, gVar4);
        Class cls8 = gVarArr4[0].f1445a;
        Collections.unmodifiableMap(hashMap4);
        g[] gVarArr5 = {new g(6, C4.a.class)};
        HashMap hashMap5 = new HashMap();
        g gVar5 = gVarArr5[0];
        boolean containsKey5 = hashMap5.containsKey(gVar5.f1445a);
        Class cls9 = gVar5.f1445a;
        if (containsKey5) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls9.getCanonicalName());
        }
        hashMap5.put(cls9, gVar5);
        Class cls10 = gVarArr5[0].f1445a;
        Collections.unmodifiableMap(hashMap5);
        g[] gVarArr6 = {new g(7, C4.a.class)};
        HashMap hashMap6 = new HashMap();
        g gVar6 = gVarArr6[0];
        boolean containsKey6 = hashMap6.containsKey(gVar6.f1445a);
        Class cls11 = gVar6.f1445a;
        if (containsKey6) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls11.getCanonicalName());
        }
        hashMap6.put(cls11, gVar6);
        Class cls12 = gVarArr6[0].f1445a;
        Collections.unmodifiableMap(hashMap6);
        g[] gVarArr7 = {new g(5, C4.a.class)};
        HashMap hashMap7 = new HashMap();
        g gVar7 = gVarArr7[0];
        boolean containsKey7 = hashMap7.containsKey(gVar7.f1445a);
        Class cls13 = gVar7.f1445a;
        if (containsKey7) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls13.getCanonicalName());
        }
        hashMap7.put(cls13, gVar7);
        Class cls14 = gVarArr7[0].f1445a;
        Collections.unmodifiableMap(hashMap7);
        g[] gVarArr8 = {new g(8, C4.a.class)};
        HashMap hashMap8 = new HashMap();
        g gVar8 = gVarArr8[0];
        boolean containsKey8 = hashMap8.containsKey(gVar8.f1445a);
        Class cls15 = gVar8.f1445a;
        if (containsKey8) {
            throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + cls15.getCanonicalName());
        }
        hashMap8.put(cls15, gVar8);
        Class cls16 = gVarArr8[0].f1445a;
        Collections.unmodifiableMap(hashMap8);
        int i10 = s0.CONFIG_NAME_FIELD_NUMBER;
        try {
            a();
        } catch (GeneralSecurityException e9) {
            throw new ExceptionInInitializerError(e9);
        }
    }

    public static void a() {
        int i9 = 7;
        int i10 = 6;
        int i11 = 5;
        int i12 = 4;
        int i13 = 3;
        int i14 = 1;
        C4.o.h(e.f1444b);
        J4.m.a();
        Class<C0172h> cls = C0172h.class;
        C4.o.f(new i(cls, new g[]{new g(0, C4.a.class)}, 0), true);
        com.google.crypto.tink.internal.n nVar = l.f1478a;
        com.google.crypto.tink.internal.l lVar = com.google.crypto.tink.internal.l.f10766b;
        lVar.e(l.f1478a);
        lVar.d(l.f1479b);
        lVar.c(l.f1480c);
        lVar.b(l.f1481d);
        Class<C0187x> cls2 = C0187x.class;
        C4.o.f(new i(cls2, new g[]{new g(3, C4.a.class)}, 2), true);
        lVar.e(r.f1494a);
        lVar.d(r.f1495b);
        lVar.c(r.f1496c);
        lVar.b(r.f1497d);
        if (G4.a.a()) {
            return;
        }
        C4.o.f(new i(N4.r.class, new g[]{new g(2, C4.a.class)}, i14), true);
        lVar.e(o.f1486a);
        lVar.d(o.f1487b);
        lVar.c(o.f1488c);
        lVar.b(o.f1489d);
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            C4.o.f(new i(N4.B.class, new g[]{new g(4, C4.a.class)}, i13), true);
            lVar.e(u.f1500a);
            lVar.d(u.f1501b);
            lVar.c(u.f1502c);
            lVar.b(u.f1503d);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
        }
        C4.o.f(new i(J.class, new g[]{new g(5, C4.a.class)}, i12), true);
        com.google.crypto.tink.internal.n nVar2 = x.f1504a;
        com.google.crypto.tink.internal.l lVar2 = com.google.crypto.tink.internal.l.f10766b;
        lVar2.e(x.f1504a);
        lVar2.d(x.f1505b);
        lVar2.c(x.f1506c);
        lVar2.b(x.f1507d);
        C4.o.f(new i(m0.class, new g[]{new g(6, C4.a.class)}, i11), true);
        C4.o.f(new i(p0.class, new g[]{new g(7, C4.a.class)}, i10), true);
        C4.o.f(new i(u0.class, new g[]{new g(8, C4.a.class)}, i9), true);
        lVar2.e(C.f1436a);
        lVar2.d(C.f1437b);
        lVar2.c(C.f1438c);
        lVar2.b(C.f1439d);
    }
}
