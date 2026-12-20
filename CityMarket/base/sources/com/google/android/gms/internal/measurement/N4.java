package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class N4 extends AbstractC1977z4 {
    public N4() {
        this.f18522a.add(zzbk.ASSIGN);
        this.f18522a.add(zzbk.CONST);
        this.f18522a.add(zzbk.CREATE_ARRAY);
        this.f18522a.add(zzbk.CREATE_OBJECT);
        this.f18522a.add(zzbk.EXPRESSION_LIST);
        this.f18522a.add(zzbk.GET);
        this.f18522a.add(zzbk.GET_INDEX);
        this.f18522a.add(zzbk.GET_PROPERTY);
        this.f18522a.add(zzbk.NULL);
        this.f18522a.add(zzbk.SET_PROPERTY);
        this.f18522a.add(zzbk.TYPEOF);
        this.f18522a.add(zzbk.UNDEFINED);
        this.f18522a.add(zzbk.VAR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1977z4
    public final InterfaceC1858s4 a(String str, P6 p10, ArrayList arrayList) {
        InterfaceC1858s4 interfaceC1858s4B;
        InterfaceC1858s4 interfaceC1858s4B2;
        String str2;
        zzbk zzbkVar = zzbk.ADD;
        int iOrdinal = C1828q7.e(str).ordinal();
        int i10 = 0;
        if (iOrdinal != 3) {
            if (iOrdinal == 14) {
                C1828q7.b(zzbk.CONST.name(), 2, arrayList);
                if (arrayList.size() % 2 != 0) {
                    throw new IllegalArgumentException(Dc.a.k(arrayList.size(), "CONST requires an even number of arguments, found "));
                }
                while (i10 < arrayList.size() - 1) {
                    InterfaceC1858s4 interfaceC1858s4B3 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(i10));
                    if (!(interfaceC1858s4B3 instanceof C1926w4)) {
                        throw new IllegalArgumentException(B.l.k("Expected string for const name. got ", interfaceC1858s4B3.getClass().getCanonicalName()));
                    }
                    String str3 = ((C1926w4) interfaceC1858s4B3).f18440a;
                    p10.f(str3, p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(i10 + 1)));
                    p10.f17636d.put(str3, Boolean.TRUE);
                    i10 += 2;
                }
                return InterfaceC1858s4.f18327X2;
            }
            if (iOrdinal == 24) {
                C1828q7.b(zzbk.EXPRESSION_LIST.name(), 1, arrayList);
                InterfaceC1858s4 interfaceC1858s4B4 = InterfaceC1858s4.f18327X2;
                while (i10 < arrayList.size()) {
                    interfaceC1858s4B4 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(i10));
                    if (interfaceC1858s4B4 instanceof R1) {
                        throw new IllegalStateException("ControlValue cannot be in an expression list");
                    }
                    i10++;
                }
                return interfaceC1858s4B4;
            }
            if (iOrdinal == 33) {
                InterfaceC1858s4 interfaceC1858s4B5 = p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.GET, 1, arrayList, 0));
                if (interfaceC1858s4B5 instanceof C1926w4) {
                    return p10.g(((C1926w4) interfaceC1858s4B5).f18440a);
                }
                throw new IllegalArgumentException(B.l.k("Expected string for get var. got ", interfaceC1858s4B5.getClass().getCanonicalName()));
            }
            if (iOrdinal == 49) {
                C1828q7.a(zzbk.NULL.name(), 0, arrayList);
                return InterfaceC1858s4.f18328Y2;
            }
            if (iOrdinal == 58) {
                InterfaceC1858s4 interfaceC1858s4B6 = p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.SET_PROPERTY, 3, arrayList, 0));
                InterfaceC1858s4 interfaceC1858s4 = (InterfaceC1858s4) arrayList.get(1);
                A4 a10 = p10.f17634b;
                InterfaceC1858s4 interfaceC1858s4B7 = a10.b(p10, interfaceC1858s4);
                interfaceC1858s4B2 = a10.b(p10, (InterfaceC1858s4) arrayList.get(2));
                if (interfaceC1858s4B6 == InterfaceC1858s4.f18327X2 || interfaceC1858s4B6 == InterfaceC1858s4.f18328Y2) {
                    throw new IllegalStateException(androidx.camera.camera2.pipe.internal.j.m("Can't set property ", interfaceC1858s4B7.zzc(), " of ", interfaceC1858s4B6.zzc()));
                }
                if ((interfaceC1858s4B6 instanceof X0) && (interfaceC1858s4B7 instanceof C1839r2)) {
                    ((X0) interfaceC1858s4B6).q(((C1839r2) interfaceC1858s4B7).f18297a.intValue(), interfaceC1858s4B2);
                } else if (interfaceC1858s4B6 instanceof P3) {
                    ((P3) interfaceC1858s4B6).c(interfaceC1858s4B7.zzc(), interfaceC1858s4B2);
                    return interfaceC1858s4B2;
                }
            } else {
                if (iOrdinal == 17) {
                    if (arrayList.isEmpty()) {
                        return new X0();
                    }
                    X0 x10 = new X0();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        InterfaceC1858s4 interfaceC1858s4B8 = p10.f17634b.b(p10, (InterfaceC1858s4) it.next());
                        if (interfaceC1858s4B8 instanceof R1) {
                            throw new IllegalStateException("Failed to evaluate array element");
                        }
                        x10.q(i10, interfaceC1858s4B8);
                        i10++;
                    }
                    return x10;
                }
                if (iOrdinal == 18) {
                    if (arrayList.isEmpty()) {
                        return new C1808p4();
                    }
                    if (arrayList.size() % 2 != 0) {
                        throw new IllegalArgumentException(Dc.a.k(arrayList.size(), "CREATE_OBJECT requires an even number of arguments, found "));
                    }
                    C1808p4 c1808p4 = new C1808p4();
                    while (i10 < arrayList.size() - 1) {
                        InterfaceC1858s4 interfaceC1858s4B9 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(i10));
                        InterfaceC1858s4 interfaceC1858s4B10 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(i10 + 1));
                        if ((interfaceC1858s4B9 instanceof R1) || (interfaceC1858s4B10 instanceof R1)) {
                            throw new IllegalStateException("Failed to evaluate map entry");
                        }
                        c1808p4.c(interfaceC1858s4B9.zzc(), interfaceC1858s4B10);
                        i10 += 2;
                    }
                    return c1808p4;
                }
                if (iOrdinal == 35 || iOrdinal == 36) {
                    InterfaceC1858s4 interfaceC1858s4B11 = p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.GET_PROPERTY, 2, arrayList, 0));
                    InterfaceC1858s4 interfaceC1858s4B12 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1));
                    if ((interfaceC1858s4B11 instanceof X0) && C1828q7.d(interfaceC1858s4B12)) {
                        return ((X0) interfaceC1858s4B11).p(interfaceC1858s4B12.zzd().intValue());
                    }
                    if (interfaceC1858s4B11 instanceof P3) {
                        return ((P3) interfaceC1858s4B11).b(interfaceC1858s4B12.zzc());
                    }
                    if (interfaceC1858s4B11 instanceof C1926w4) {
                        if ("length".equals(interfaceC1858s4B12.zzc())) {
                            interfaceC1858s4B2 = new C1839r2(Double.valueOf(((C1926w4) interfaceC1858s4B11).f18440a.length()));
                        } else if (C1828q7.d(interfaceC1858s4B12)) {
                            C1926w4 c1926w4 = (C1926w4) interfaceC1858s4B11;
                            if (interfaceC1858s4B12.zzd().doubleValue() < c1926w4.f18440a.length()) {
                                interfaceC1858s4B = new C1926w4(String.valueOf(c1926w4.f18440a.charAt(interfaceC1858s4B12.zzd().intValue())));
                            }
                        }
                    }
                    return InterfaceC1858s4.f18327X2;
                }
                switch (iOrdinal) {
                    case 62:
                        InterfaceC1858s4 interfaceC1858s4B13 = p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.TYPEOF, 1, arrayList, 0));
                        if (interfaceC1858s4B13 instanceof C1943x4) {
                            str2 = "undefined";
                        } else if (interfaceC1858s4B13 instanceof C1889u1) {
                            str2 = "boolean";
                        } else if (interfaceC1858s4B13 instanceof C1839r2) {
                            str2 = "number";
                        } else if (interfaceC1858s4B13 instanceof C1926w4) {
                            str2 = "string";
                        } else if (interfaceC1858s4B13 instanceof C1841r4) {
                            str2 = "function";
                        } else {
                            if ((interfaceC1858s4B13 instanceof C1875t4) || (interfaceC1858s4B13 instanceof R1)) {
                                throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", interfaceC1858s4B13));
                            }
                            str2 = "object";
                        }
                        interfaceC1858s4B2 = new C1926w4(str2);
                        break;
                    case 63:
                        C1828q7.a(zzbk.UNDEFINED.name(), 0, arrayList);
                        return InterfaceC1858s4.f18327X2;
                    case 64:
                        C1828q7.b(zzbk.VAR.name(), 1, arrayList);
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            InterfaceC1858s4 interfaceC1858s4B14 = p10.f17634b.b(p10, (InterfaceC1858s4) it2.next());
                            if (!(interfaceC1858s4B14 instanceof C1926w4)) {
                                throw new IllegalArgumentException(B.l.k("Expected string for var name. got ", interfaceC1858s4B14.getClass().getCanonicalName()));
                            }
                            p10.f(((C1926w4) interfaceC1858s4B14).f18440a, InterfaceC1858s4.f18327X2);
                        }
                        return InterfaceC1858s4.f18327X2;
                    default:
                        b(str);
                        throw null;
                }
            }
            return interfaceC1858s4B2;
        }
        InterfaceC1858s4 interfaceC1858s4B15 = p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.ASSIGN, 2, arrayList, 0));
        if (!(interfaceC1858s4B15 instanceof C1926w4)) {
            throw new IllegalArgumentException(B.l.k("Expected string for assign var. got ", interfaceC1858s4B15.getClass().getCanonicalName()));
        }
        C1926w4 c1926w5 = (C1926w4) interfaceC1858s4B15;
        boolean zD = p10.d(c1926w5.f18440a);
        String str4 = c1926w5.f18440a;
        if (!zD) {
            throw new IllegalArgumentException(B.l.k("Attempting to assign undefined value ", str4));
        }
        interfaceC1858s4B = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1));
        p10.e(str4, interfaceC1858s4B);
        return interfaceC1858s4B;
    }
}
