package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class K4 extends AbstractC1977z4 {
    public K4() {
        this.f18522a.add(zzbk.FOR_IN);
        this.f18522a.add(zzbk.FOR_IN_CONST);
        this.f18522a.add(zzbk.FOR_IN_LET);
        this.f18522a.add(zzbk.FOR_LET);
        this.f18522a.add(zzbk.FOR_OF);
        this.f18522a.add(zzbk.FOR_OF_CONST);
        this.f18522a.add(zzbk.FOR_OF_LET);
        this.f18522a.add(zzbk.WHILE);
    }

    public static InterfaceC1858s4 c(I4 i10, InterfaceC1858s4 interfaceC1858s4, InterfaceC1858s4 interfaceC1858s5) {
        if (interfaceC1858s4 instanceof Iterable) {
            return d(i10, ((Iterable) interfaceC1858s4).iterator(), interfaceC1858s5);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    public static InterfaceC1858s4 d(I4 i10, Iterator it, InterfaceC1858s4 interfaceC1858s4) {
        if (it != null) {
            while (it.hasNext()) {
                InterfaceC1858s4 interfaceC1858s4B = i10.a((InterfaceC1858s4) it.next()).b((X0) interfaceC1858s4);
                if (interfaceC1858s4B instanceof R1) {
                    R1 r10 = (R1) interfaceC1858s4B;
                    if ("break".equals(r10.f17662b)) {
                        return InterfaceC1858s4.f18327X2;
                    }
                    if ("return".equals(r10.f17662b)) {
                        return r10;
                    }
                }
            }
        }
        return InterfaceC1858s4.f18327X2;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:76:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:79:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:90:0x029d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x02c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x02ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x02ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.AbstractC1977z4
    public final InterfaceC1858s4 a(String str, P6 p10, ArrayList arrayList) {
        InterfaceC1858s4 interfaceC1858s4B;
        R1 r10;
        zzbk zzbkVar = zzbk.ADD;
        int iOrdinal = C1828q7.e(str).ordinal();
        if (iOrdinal == 65) {
            InterfaceC1858s4 interfaceC1858s4 = (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.WHILE, 4, arrayList, 0);
            InterfaceC1858s4 interfaceC1858s5 = (InterfaceC1858s4) arrayList.get(1);
            InterfaceC1858s4 interfaceC1858s6 = (InterfaceC1858s4) arrayList.get(2);
            InterfaceC1858s4 interfaceC1858s4B2 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(3));
            A4 a10 = p10.f17634b;
            if (!a10.b(p10, interfaceC1858s6).zze().booleanValue()) {
                while (a10.b(p10, interfaceC1858s4).zze().booleanValue()) {
                    interfaceC1858s4B = p10.b((X0) interfaceC1858s4B2);
                    if (interfaceC1858s4B instanceof R1) {
                        r10 = (R1) interfaceC1858s4B;
                        if ("break".equals(r10.f17662b)) {
                            return InterfaceC1858s4.f18327X2;
                        }
                        if ("return".equals(r10.f17662b)) {
                        }
                    }
                    p10.a(interfaceC1858s5);
                }
                return InterfaceC1858s4.f18327X2;
            }
            InterfaceC1858s4 interfaceC1858s4B3 = p10.b((X0) interfaceC1858s4B2);
            if (!(interfaceC1858s4B3 instanceof R1)) {
                while (a10.b(p10, interfaceC1858s4).zze().booleanValue()) {
                    interfaceC1858s4B = p10.b((X0) interfaceC1858s4B2);
                    if (interfaceC1858s4B instanceof R1) {
                        r10 = (R1) interfaceC1858s4B;
                        if ("break".equals(r10.f17662b)) {
                            return InterfaceC1858s4.f18327X2;
                        }
                        if ("return".equals(r10.f17662b)) {
                        }
                    }
                    p10.a(interfaceC1858s5);
                }
                return InterfaceC1858s4.f18327X2;
            }
            r10 = (R1) interfaceC1858s4B3;
            if ("break".equals(r10.f17662b)) {
                return InterfaceC1858s4.f18327X2;
            }
            if (!"return".equals(r10.f17662b)) {
                while (a10.b(p10, interfaceC1858s4).zze().booleanValue()) {
                    interfaceC1858s4B = p10.b((X0) interfaceC1858s4B2);
                    if (interfaceC1858s4B instanceof R1) {
                        r10 = (R1) interfaceC1858s4B;
                        if ("break".equals(r10.f17662b)) {
                            return InterfaceC1858s4.f18327X2;
                        }
                        if ("return".equals(r10.f17662b)) {
                        }
                    }
                    p10.a(interfaceC1858s5);
                }
                return InterfaceC1858s4.f18327X2;
            }
            return r10;
        }
        switch (iOrdinal) {
            case 26:
                if (!(android.support.v4.media.session.c.d(zzbk.FOR_IN, 3, arrayList, 0) instanceof C1926w4)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                return d(new J4(p10, ((InterfaceC1858s4) arrayList.get(0)).zzc()), p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)).zzf(), p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(2)));
            case 27:
                if (!(android.support.v4.media.session.c.d(zzbk.FOR_IN_CONST, 3, arrayList, 0) instanceof C1926w4)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                }
                return d(new G4(p10, ((InterfaceC1858s4) arrayList.get(0)).zzc()), p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)).zzf(), p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(2)));
            case 28:
                if (!(android.support.v4.media.session.c.d(zzbk.FOR_IN_LET, 3, arrayList, 0) instanceof C1926w4)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                }
                return d(new H4(p10, ((InterfaceC1858s4) arrayList.get(0)).zzc()), p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)).zzf(), p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(2)));
            case 29:
                InterfaceC1858s4 interfaceC1858s4B4 = p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.FOR_LET, 4, arrayList, 0));
                if (!(interfaceC1858s4B4 instanceof X0)) {
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                }
                X0 x10 = (X0) interfaceC1858s4B4;
                InterfaceC1858s4 interfaceC1858s7 = (InterfaceC1858s4) arrayList.get(1);
                InterfaceC1858s4 interfaceC1858s8 = (InterfaceC1858s4) arrayList.get(2);
                InterfaceC1858s4 interfaceC1858s9 = (InterfaceC1858s4) arrayList.get(3);
                A4 a11 = p10.f17634b;
                InterfaceC1858s4 interfaceC1858s4B5 = a11.b(p10, interfaceC1858s9);
                P6 p6C = p10.c();
                for (int i10 = 0; i10 < x10.i(); i10++) {
                    String strZzc = x10.p(i10).zzc();
                    p6C.e(strZzc, p10.g(strZzc));
                }
                while (a11.b(p10, interfaceC1858s7).zze().booleanValue()) {
                    InterfaceC1858s4 interfaceC1858s4B6 = p10.b((X0) interfaceC1858s4B5);
                    if (interfaceC1858s4B6 instanceof R1) {
                        R1 r11 = (R1) interfaceC1858s4B6;
                        if ("break".equals(r11.f17662b)) {
                            return InterfaceC1858s4.f18327X2;
                        }
                        if ("return".equals(r11.f17662b)) {
                            return r11;
                        }
                    }
                    P6 p6C2 = p10.c();
                    for (int i11 = 0; i11 < x10.i(); i11++) {
                        String strZzc2 = x10.p(i11).zzc();
                        p6C2.e(strZzc2, p6C.g(strZzc2));
                    }
                    p6C2.a(interfaceC1858s8);
                    p6C = p6C2;
                }
                return InterfaceC1858s4.f18327X2;
            case 30:
                if (!(android.support.v4.media.session.c.d(zzbk.FOR_OF, 3, arrayList, 0) instanceof C1926w4)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                }
                return c(new J4(p10, ((InterfaceC1858s4) arrayList.get(0)).zzc()), p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)), p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(2)));
            case 31:
                if (!(android.support.v4.media.session.c.d(zzbk.FOR_OF_CONST, 3, arrayList, 0) instanceof C1926w4)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                }
                return c(new G4(p10, ((InterfaceC1858s4) arrayList.get(0)).zzc()), p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)), p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(2)));
            case 32:
                if (!(android.support.v4.media.session.c.d(zzbk.FOR_OF_LET, 3, arrayList, 0) instanceof C1926w4)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                }
                return c(new H4(p10, ((InterfaceC1858s4) arrayList.get(0)).zzc()), p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)), p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(2)));
            default:
                b(str);
                throw null;
        }
    }
}
