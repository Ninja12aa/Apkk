package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4 extends AbstractC1977z4 {
    public C4() {
        this.f18522a.add(zzbk.APPLY);
        this.f18522a.add(zzbk.BLOCK);
        this.f18522a.add(zzbk.BREAK);
        this.f18522a.add(zzbk.CASE);
        this.f18522a.add(zzbk.DEFAULT);
        this.f18522a.add(zzbk.CONTINUE);
        this.f18522a.add(zzbk.DEFINE_FUNCTION);
        this.f18522a.add(zzbk.FN);
        this.f18522a.add(zzbk.IF);
        this.f18522a.add(zzbk.QUOTE);
        this.f18522a.add(zzbk.RETURN);
        this.f18522a.add(zzbk.SWITCH);
        this.f18522a.add(zzbk.TERNARY);
    }

    public static C1841r4 c(P6 p10, ArrayList arrayList) {
        zzbk zzbkVar = zzbk.FN;
        com.google.common.collect.A a10 = C1828q7.f18269a;
        C1828q7.b(zzbkVar.name(), 2, arrayList);
        InterfaceC1858s4 interfaceC1858s4B = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0));
        InterfaceC1858s4 interfaceC1858s4B2 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1));
        if (!(interfaceC1858s4B2 instanceof X0)) {
            throw new IllegalArgumentException(B.l.k("FN requires an ArrayValue of parameter names found ", interfaceC1858s4B2.getClass().getCanonicalName()));
        }
        List listG = ((X0) interfaceC1858s4B2).g();
        List arrayList2 = new ArrayList();
        if (arrayList.size() > 2) {
            arrayList2 = arrayList.subList(2, arrayList.size());
        }
        return new C1841r4(interfaceC1858s4B.zzc(), listG, arrayList2, p10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1977z4
    public final InterfaceC1858s4 a(String str, P6 p10, ArrayList arrayList) {
        zzbk zzbkVar = zzbk.ADD;
        int iOrdinal = C1828q7.e(str).ordinal();
        if (iOrdinal == 2) {
            InterfaceC1858s4 interfaceC1858s4B = p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.APPLY, 3, arrayList, 0));
            InterfaceC1858s4 interfaceC1858s4 = (InterfaceC1858s4) arrayList.get(1);
            A4 a10 = p10.f17634b;
            String strZzc = a10.b(p10, interfaceC1858s4).zzc();
            InterfaceC1858s4 interfaceC1858s4B2 = a10.b(p10, (InterfaceC1858s4) arrayList.get(2));
            if (!(interfaceC1858s4B2 instanceof X0)) {
                throw new IllegalArgumentException(B.l.k("Function arguments for Apply are not a list found ", interfaceC1858s4B2.getClass().getCanonicalName()));
            }
            if (strZzc.isEmpty()) {
                throw new IllegalArgumentException("Function name for apply is undefined");
            }
            return interfaceC1858s4B.d(strZzc, p10, (ArrayList) ((X0) interfaceC1858s4B2).g());
        }
        if (iOrdinal == 15) {
            C1828q7.a(zzbk.BREAK.name(), 0, arrayList);
            return InterfaceC1858s4.f18329Z2;
        }
        if (iOrdinal == 25) {
            return c(p10, arrayList);
        }
        if (iOrdinal == 41) {
            C1828q7.b(zzbk.IF.name(), 2, arrayList);
            InterfaceC1858s4 interfaceC1858s4B3 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0));
            InterfaceC1858s4 interfaceC1858s5 = (InterfaceC1858s4) arrayList.get(1);
            A4 a11 = p10.f17634b;
            InterfaceC1858s4 interfaceC1858s4B4 = a11.b(p10, interfaceC1858s5);
            InterfaceC1858s4 interfaceC1858s4B5 = arrayList.size() > 2 ? a11.b(p10, (InterfaceC1858s4) arrayList.get(2)) : null;
            InterfaceC1858s4 interfaceC1858s6 = InterfaceC1858s4.f18327X2;
            InterfaceC1858s4 interfaceC1858s4B6 = interfaceC1858s4B3.zze().booleanValue() ? p10.b((X0) interfaceC1858s4B4) : interfaceC1858s4B5 != null ? p10.b((X0) interfaceC1858s4B5) : interfaceC1858s6;
            return true != (interfaceC1858s4B6 instanceof R1) ? interfaceC1858s6 : interfaceC1858s4B6;
        }
        if (iOrdinal == 54) {
            return new X0(arrayList);
        }
        if (iOrdinal == 57) {
            if (arrayList.isEmpty()) {
                return InterfaceC1858s4.f18331b3;
            }
            return new R1("return", p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.RETURN, 1, arrayList, 0)));
        }
        if (iOrdinal != 19) {
            if (iOrdinal == 20) {
                C1828q7.b(zzbk.DEFINE_FUNCTION.name(), 2, arrayList);
                C1841r4 c1841r4C = c(p10, arrayList);
                String str2 = c1841r4C.f17680a;
                if (str2 == null) {
                    p10.e("", c1841r4C);
                    return c1841r4C;
                }
                p10.e(str2, c1841r4C);
                return c1841r4C;
            }
            if (iOrdinal == 60) {
                InterfaceC1858s4 interfaceC1858s4B7 = p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.SWITCH, 3, arrayList, 0));
                InterfaceC1858s4 interfaceC1858s7 = (InterfaceC1858s4) arrayList.get(1);
                A4 a12 = p10.f17634b;
                InterfaceC1858s4 interfaceC1858s4B8 = a12.b(p10, interfaceC1858s7);
                InterfaceC1858s4 interfaceC1858s4B9 = a12.b(p10, (InterfaceC1858s4) arrayList.get(2));
                if (!(interfaceC1858s4B8 instanceof X0)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, cases are not a list");
                }
                if (!(interfaceC1858s4B9 instanceof X0)) {
                    throw new IllegalArgumentException("Malformed SWITCH statement, case statements are not a list");
                }
                X0 x10 = (X0) interfaceC1858s4B8;
                X0 x11 = (X0) interfaceC1858s4B9;
                boolean z10 = false;
                for (int i10 = 0; i10 < x10.i(); i10++) {
                    if (z10 || interfaceC1858s4B7.equals(a12.b(p10, x10.p(i10)))) {
                        InterfaceC1858s4 interfaceC1858s4B10 = a12.b(p10, x11.p(i10));
                        if (interfaceC1858s4B10 instanceof R1) {
                            return ((R1) interfaceC1858s4B10).f17662b.equals("break") ? InterfaceC1858s4.f18327X2 : interfaceC1858s4B10;
                        }
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                if (x10.i() + 1 == x11.i()) {
                    InterfaceC1858s4 interfaceC1858s4B11 = a12.b(p10, x11.p(x10.i()));
                    if (interfaceC1858s4B11 instanceof R1) {
                        String str3 = ((R1) interfaceC1858s4B11).f17662b;
                        if (str3.equals("return") || str3.equals("continue")) {
                            return interfaceC1858s4B11;
                        }
                    }
                }
                return InterfaceC1858s4.f18327X2;
            }
            if (iOrdinal == 61) {
                boolean zBooleanValue = p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.TERNARY, 3, arrayList, 0)).zze().booleanValue();
                A4 a13 = p10.f17634b;
                return zBooleanValue ? a13.b(p10, (InterfaceC1858s4) arrayList.get(1)) : a13.b(p10, (InterfaceC1858s4) arrayList.get(2));
            }
            switch (iOrdinal) {
                case 11:
                    return p10.c().b(new X0(arrayList));
                case 12:
                    C1828q7.a(zzbk.BREAK.name(), 0, arrayList);
                    return InterfaceC1858s4.f18330a3;
                case 13:
                    break;
                default:
                    b(str);
                    throw null;
            }
        }
        if (arrayList.isEmpty()) {
            return InterfaceC1858s4.f18327X2;
        }
        InterfaceC1858s4 interfaceC1858s4B12 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0));
        return interfaceC1858s4B12 instanceof X0 ? p10.b((X0) interfaceC1858s4B12) : InterfaceC1858s4.f18327X2;
    }
}
