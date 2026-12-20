package ac;

import java.util.Locale;
import java.util.Vector;
import wb.b0;
import wb.c0;

/* loaded from: classes3.dex */
abstract class i {

    /* renamed from: a, reason: collision with root package name */
    protected o f717a;

    /* renamed from: c, reason: collision with root package name */
    protected f f719c;

    /* renamed from: b, reason: collision with root package name */
    protected hc.q f718b = null;

    /* renamed from: d, reason: collision with root package name */
    protected boolean f720d = false;

    /* renamed from: e, reason: collision with root package name */
    ub.d f721e = new ub.d();

    /* renamed from: f, reason: collision with root package name */
    private StringBuffer f722f = new StringBuffer();

    /* renamed from: g, reason: collision with root package name */
    private final org.apache.xerces.impl.dv.j f723g = new org.apache.xerces.impl.dv.j();

    static final class a {

        /* renamed from: a, reason: collision with root package name */
        final org.apache.xerces.impl.dv.j f724a;

        /* renamed from: b, reason: collision with root package name */
        final he.j f725b;

        /* renamed from: c, reason: collision with root package name */
        final short f726c;

        /* renamed from: d, reason: collision with root package name */
        final short f727d;

        a(org.apache.xerces.impl.dv.j jVar, he.j jVar2, short s10, short s11) {
            this.f724a = jVar;
            this.f725b = jVar2;
            this.f726c = s10;
            this.f727d = s11;
        }
    }

    static {
        android.support.v4.media.session.b.a(wb.e.M.G("QName"));
    }

    i(o oVar, f fVar) {
        this.f717a = null;
        this.f719c = null;
        this.f717a = oVar;
        this.f719c = fVar;
    }

    private void a(org.apache.xerces.impl.dv.k kVar, Vector vector, he.j jVar, String str) {
        String str2 = wb.g.f35560f;
        if (str2.equals(kVar.i()) && "hexBinary".equals(kVar.getName())) {
            for (int i10 = 0; i10 < vector.size(); i10++) {
                String str3 = (String) vector.get(i10);
                if (str3.length() / 2 != this.f723g.f32456a) {
                    k("FacetsContradict", new Object[]{str3, wb.g.B, str}, jVar);
                }
            }
            return;
        }
        if (!str2.equals(kVar.i()) || !"base64Binary".equals(kVar.getName())) {
            for (int i11 = 0; i11 < vector.size(); i11++) {
                String str4 = (String) vector.get(i11);
                if (str4.length() != this.f723g.f32456a) {
                    k("FacetsContradict", new Object[]{str4, wb.g.B, str}, jVar);
                }
            }
            return;
        }
        for (int i12 = 0; i12 < vector.size(); i12++) {
            String str5 = (String) vector.get(i12);
            byte[] a10 = rb.a.a(str5);
            if (a10 != null && new String(a10).length() != this.f723g.f32456a) {
                k("FacetsContradict", new Object[]{str5, wb.g.B, str}, jVar);
            }
        }
    }

    private void b(org.apache.xerces.impl.dv.k kVar, Vector vector, he.j jVar, String str) {
        String str2 = wb.g.f35560f;
        if (str2.equals(kVar.i()) && "hexBinary".equals(kVar.getName())) {
            for (int i10 = 0; i10 < vector.size(); i10++) {
                String str3 = (String) vector.get(i10);
                if (str3.length() / 2 > this.f723g.f32458c) {
                    k("FacetsContradict", new Object[]{str3, wb.g.F, str}, jVar);
                }
            }
            return;
        }
        if (!str2.equals(kVar.i()) || !"base64Binary".equals(kVar.getName())) {
            for (int i11 = 0; i11 < vector.size(); i11++) {
                String str4 = (String) vector.get(i11);
                if (str4.length() > this.f723g.f32458c) {
                    k("FacetsContradict", new Object[]{str4, wb.g.F, str}, jVar);
                }
            }
            return;
        }
        for (int i12 = 0; i12 < vector.size(); i12++) {
            String str5 = (String) vector.get(i12);
            byte[] a10 = rb.a.a(str5);
            if (a10 != null && new String(a10).length() > this.f723g.f32458c) {
                k("FacetsContradict", new Object[]{str5, wb.g.F, str}, jVar);
            }
        }
    }

    private void c(org.apache.xerces.impl.dv.k kVar, Vector vector, he.j jVar, String str) {
        String str2 = wb.g.f35560f;
        if (str2.equals(kVar.i()) && "hexBinary".equals(kVar.getName())) {
            for (int i10 = 0; i10 < vector.size(); i10++) {
                String str3 = (String) vector.get(i10);
                if (str3.length() / 2 < this.f723g.f32457b) {
                    k("FacetsContradict", new Object[]{str3, wb.g.I, str}, jVar);
                }
            }
            return;
        }
        if (!str2.equals(kVar.i()) || !"base64Binary".equals(kVar.getName())) {
            for (int i11 = 0; i11 < vector.size(); i11++) {
                String str4 = (String) vector.get(i11);
                if (str4.length() < this.f723g.f32457b) {
                    k("FacetsContradict", new Object[]{str4, wb.g.I, str}, jVar);
                }
            }
            return;
        }
        for (int i12 = 0; i12 < vector.size(); i12++) {
            String str5 = (String) vector.get(i12);
            byte[] a10 = rb.a.a(str5);
            if (a10 != null && new String(a10).length() < this.f723g.f32457b) {
                k("FacetsContradict", new Object[]{str5, wb.g.I, str}, jVar);
            }
        }
    }

    private boolean f(org.apache.xerces.impl.dv.k kVar) {
        if (kVar.a() == 1) {
            short h10 = kVar.h();
            return h10 == 18 || h10 == 20;
        }
        if (kVar.a() == 2) {
            kVar.b();
            return f(null);
        }
        if (kVar.a() == 3) {
            lc.q d10 = kVar.d();
            for (int i10 = 0; i10 < d10.getLength(); i10++) {
                android.support.v4.media.session.b.a(d10.d(i10));
                if (f(null)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static String g(String str, int i10) {
        String str2;
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length);
        stringBuffer.append(str.substring(0, i10));
        while (i10 < length) {
            char charAt = str.charAt(i10);
            if (charAt == '\"') {
                str2 = "&quot;";
            } else if (charAt == '<') {
                str2 = "&lt;";
            } else if (charAt == '&') {
                str2 = "&amp;";
            } else if (charAt == '\t') {
                str2 = "&#x9;";
            } else if (charAt == '\n') {
                str2 = "&#xA;";
            } else if (charAt == '\r') {
                str2 = "&#xD;";
            } else {
                stringBuffer.append(charAt);
                i10++;
            }
            stringBuffer.append(str2);
            i10++;
        }
        return stringBuffer.toString();
    }

    public static String h(lc.u uVar) {
        return ((wb.p) uVar).t();
    }

    private static String i(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (charAt == '\"' || charAt == '<' || charAt == '&' || charAt == '\t' || charAt == '\n' || charAt == '\r') {
                return g(str, i10);
            }
        }
        return str;
    }

    void d(String str, lc.u uVar, he.j jVar) {
        if (uVar.g() != 16) {
            return;
        }
        android.support.v4.media.session.b.a(uVar);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0089, code lost:
    
        if (r3 > 1) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected b0 e(b0 b0Var, String str, he.j jVar, int i10, long j10) {
        int i11 = b0Var.f35500c;
        int i12 = b0Var.f35501d;
        int i13 = 1;
        boolean z10 = (j10 & ((long) (1 << f.f703x))) != 0;
        boolean z11 = (j10 & ((long) (1 << f.f701v))) != 0;
        boolean z12 = (i10 & 1) != 0;
        boolean z13 = (i10 & 8) != 0;
        boolean z14 = (i10 & 2) != 0;
        if ((i10 & 4) != 0) {
            if (!z10) {
                j("s4s-att-not-allowed", new Object[]{str, "minOccurs"}, jVar);
                i11 = 1;
            }
            if (!z11) {
                j("s4s-att-not-allowed", new Object[]{str, "maxOccurs"}, jVar);
                i12 = 1;
            }
        }
        if (i11 == 0 && i12 == 0) {
            b0Var.f35498a = (short) 0;
            return null;
        }
        if (z12) {
            if (i12 != 1) {
                Object[] objArr = new Object[2];
                objArr[0] = i12 == -1 ? "unbounded" : Integer.toString(i12);
                objArr[1] = ((wb.t) b0Var.f35499b).getName();
                j("cos-all-limited.2", objArr, jVar);
            }
            i13 = i11;
            b0Var.f35500c = i13;
            b0Var.f35501d = i12;
            return b0Var;
        }
        if ((z13 || z14) && i12 != 1) {
            j("cos-all-limited.1.2", null, jVar);
            if (i11 > 1) {
                i11 = 1;
            }
            i13 = i11;
            i12 = 1;
            b0Var.f35500c = i13;
            b0Var.f35501d = i12;
            return b0Var;
        }
        i13 = i11;
        b0Var.f35500c = i13;
        b0Var.f35501d = i12;
        return b0Var;
    }

    void j(String str, Object[] objArr, he.j jVar) {
        this.f717a.W(str, objArr, jVar);
    }

    void k(String str, Object[] objArr, he.j jVar) {
        this.f717a.Y(str, objArr, jVar);
    }

    void l(hc.q qVar, boolean z10, Locale locale) {
        this.f718b = qVar;
        this.f720d = z10;
        this.f721e.j(false);
        this.f721e.o(qVar);
        this.f721e.l(locale);
    }

    wb.l m(he.j jVar, Object[] objArr, boolean z10, u uVar) {
        String substring;
        String substring2;
        this.f719c.g(this.f719c.a(jVar, z10, uVar), uVar);
        String a10 = hc.c.a(jVar);
        he.j f10 = hc.c.f(jVar);
        if (f10 != null) {
            do {
                String h10 = hc.c.h(f10);
                if (h10.equals(wb.g.f35570k) || h10.equals(wb.g.f35582q)) {
                    this.f719c.g(this.f719c.a(f10, true, uVar), uVar);
                } else {
                    j("src-annotation", new Object[]{h10}, f10);
                }
                f10 = hc.c.k(f10);
            } while (f10 != null);
        }
        if (a10 == null) {
            return null;
        }
        wb.e F = this.f717a.F(uVar.f813h);
        Vector vector = (Vector) objArr[f.D];
        if (vector == null || vector.isEmpty()) {
            if (this.f720d) {
                uVar.b(new e(a10, jVar));
            }
            return new wb.l(a10, F);
        }
        StringBuffer stringBuffer = new StringBuffer(64);
        stringBuffer.append(" ");
        int i10 = 0;
        while (i10 < vector.size()) {
            int i11 = i10 + 1;
            String str = (String) vector.elementAt(i10);
            int indexOf = str.indexOf(58);
            if (indexOf == -1) {
                substring = "";
                substring2 = str;
            } else {
                substring = str.substring(0, indexOf);
                substring2 = str.substring(indexOf + 1);
            }
            if (jVar.n(uVar.f806a.e(this.f718b.a(substring)), substring2).length() != 0) {
                i10 += 2;
            } else {
                stringBuffer.append(str);
                stringBuffer.append("=\"");
                i10 += 2;
                stringBuffer.append(i((String) vector.elementAt(i11)));
                stringBuffer.append("\" ");
            }
        }
        StringBuffer stringBuffer2 = new StringBuffer(a10.length() + stringBuffer.length());
        String str2 = wb.g.f35564h;
        int indexOf2 = a10.indexOf(str2);
        if (indexOf2 == -1) {
            return null;
        }
        int length = indexOf2 + str2.length();
        stringBuffer2.append(a10.substring(0, length));
        stringBuffer2.append(stringBuffer.toString());
        stringBuffer2.append(a10.substring(length, a10.length()));
        String stringBuffer3 = stringBuffer2.toString();
        if (this.f720d) {
            uVar.b(new e(stringBuffer3, jVar));
        }
        return new wb.l(stringBuffer3, F);
    }

    he.j n(he.j jVar, wb.n nVar, u uVar, wb.e eVar, wb.p pVar) {
        String str;
        int i10;
        lc.q qVar;
        String str2;
        he.j jVar2 = jVar;
        while (true) {
            String str3 = "src-ct.4";
            String str4 = "src-attribute_group.2";
            if (jVar2 == null) {
                break;
            }
            String h10 = hc.c.h(jVar2);
            str = "ct-props-correct.4";
            short s10 = 2;
            if (!h10.equals(wb.g.f35572l)) {
                if (!h10.equals(wb.g.f35574m)) {
                    break;
                }
                wb.n r10 = this.f717a.Q.r(jVar2, uVar, eVar);
                if (r10 != null) {
                    lc.q m10 = r10.m();
                    int length = m10.getLength();
                    int i11 = 0;
                    while (i11 < length) {
                        String str5 = str3;
                        wb.o oVar = (wb.o) m10.d(i11);
                        String str6 = str4;
                        if (oVar.f35749b == s10) {
                            nVar.j(oVar);
                            i10 = length;
                            qVar = m10;
                            str2 = str;
                        } else {
                            lc.h l10 = nVar.l(oVar.f35748a.i(), oVar.f35748a.getName());
                            if (l10 == null) {
                                String j10 = nVar.j(oVar);
                                if (j10 != null) {
                                    i10 = length;
                                    qVar = m10;
                                    str2 = str;
                                    j(pVar == null ? "ag-props-correct.3" : "ct-props-correct.5", new Object[]{pVar == null ? nVar.f35739a : pVar.getName(), oVar.f35748a.getName(), j10}, jVar2);
                                } else {
                                    i10 = length;
                                    qVar = m10;
                                    str2 = str;
                                }
                            } else {
                                i10 = length;
                                qVar = m10;
                                str2 = str;
                                if (oVar != l10) {
                                    j(pVar == null ? "ag-props-correct.2" : str2, new Object[]{pVar == null ? nVar.f35739a : pVar.getName(), oVar.f35748a.getName()}, jVar2);
                                }
                            }
                        }
                        i11++;
                        m10 = qVar;
                        str4 = str6;
                        str3 = str5;
                        length = i10;
                        str = str2;
                        s10 = 2;
                    }
                    String str7 = str3;
                    String str8 = str4;
                    c0 c0Var = r10.f35743e;
                    if (c0Var != null) {
                        c0 c0Var2 = nVar.f35743e;
                        if (c0Var2 == null) {
                            nVar.f35743e = c0Var;
                        } else {
                            c0 p10 = c0Var2.p(c0Var, c0Var2.f35510b);
                            nVar.f35743e = p10;
                            if (p10 == null) {
                                j(pVar == null ? str8 : str7, new Object[]{pVar == null ? nVar.f35739a : pVar.getName()}, jVar2);
                            }
                        }
                    }
                }
            } else {
                wb.o t10 = this.f717a.R.t(jVar2, uVar, eVar, pVar);
                if (t10 != null) {
                    if (t10.f35749b == 2) {
                        nVar.j(t10);
                    } else {
                        lc.h l11 = nVar.l(t10.f35748a.i(), t10.f35748a.getName());
                        if (l11 == null) {
                            String j11 = nVar.j(t10);
                            if (j11 != null) {
                                j(pVar == null ? "ag-props-correct.3" : "ct-props-correct.5", new Object[]{pVar == null ? nVar.f35739a : pVar.getName(), t10.f35748a.getName(), j11}, jVar2);
                            }
                        } else if (l11 != t10) {
                            j(pVar == null ? "ag-props-correct.2" : "ct-props-correct.4", new Object[]{pVar == null ? nVar.f35739a : pVar.getName(), t10.f35748a.getName()}, jVar2);
                        }
                    }
                }
            }
            jVar2 = hc.c.k(jVar2);
        }
        if (jVar2 == null || !hc.c.h(jVar2).equals(wb.g.f35568j)) {
            return jVar2;
        }
        c0 r11 = this.f717a.Z.r(jVar2, uVar, eVar);
        c0 c0Var3 = nVar.f35743e;
        if (c0Var3 == null) {
            nVar.f35743e = r11;
        } else {
            c0 p11 = r11.p(c0Var3, r11.f35510b);
            nVar.f35743e = p11;
            if (p11 == null) {
                j(pVar == null ? "src-attribute_group.2" : "src-ct.4", new Object[]{pVar == null ? nVar.f35739a : pVar.getName()}, jVar2);
            }
        }
        return hc.c.k(jVar2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0454, code lost:
    
        if (r5 == null) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0456, code lost:
    
        r3 = (short) (r4 | 2048);
        r0 = r34.f723g;
        r0.f32463h = r5;
        r0.f32464i = r11;
        r0.f32476u = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0465, code lost:
    
        if (r16 == false) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0467, code lost:
    
        r3 = (short) (r3 | 8);
        r34.f723g.f32462g = r34.f722f.toString();
        r34.f723g.f32475t = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0478, code lost:
    
        r34.f722f.setLength(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x047e, code lost:
    
        if (r5 == null) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0480, code lost:
    
        if (r17 == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0482, code lost:
    
        r1 = r37;
        r2 = r28;
        a(r1, r5, r2, h(r36));
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0492, code lost:
    
        if (r18 == false) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0494, code lost:
    
        c(r1, r5, r2, h(r36));
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x049b, code lost:
    
        if (r19 == false) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x049d, code lost:
    
        b(r1, r5, r2, h(r36));
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x048e, code lost:
    
        r1 = r37;
        r2 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x04ab, code lost:
    
        return new ac.i.a(r34.f723g, r14, r3, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0464, code lost:
    
        r3 = r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    a o(he.j jVar, lc.u uVar, org.apache.xerces.impl.dv.k kVar, u uVar2) {
        short s10;
        bc.f fVar;
        he.j jVar2;
        short s11;
        boolean z10;
        short s12;
        short s13;
        Object obj;
        short s14;
        String str;
        wb.l lVar;
        Object[] objArr;
        bc.f fVar2;
        String str2;
        Vector vector;
        bc.f fVar3;
        Object[] objArr2;
        short s15;
        short s16;
        String str3;
        int i10;
        Vector vector2;
        boolean f10 = f(kVar);
        Vector vector3 = f10 ? new Vector() : null;
        this.f723g.a();
        he.j jVar3 = (he.j) jVar.z();
        boolean z11 = false;
        he.j jVar4 = jVar;
        short s17 = 0;
        short s18 = 0;
        bc.f fVar4 = null;
        Vector vector4 = null;
        bc.f fVar5 = null;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        while (true) {
            if (jVar4 == null) {
                s10 = s17;
                fVar = fVar4;
                jVar2 = jVar3;
                s11 = s18;
                break;
            }
            String h10 = hc.c.h(jVar4);
            Object obj2 = wb.g.f35586s;
            bc.f fVar6 = fVar4;
            if (h10.equals(obj2)) {
                Object[] b10 = this.f719c.b(jVar4, z11, uVar2, f10);
                String str4 = (String) b10[f.P];
                if (str4 == null) {
                    Object[] objArr3 = new Object[2];
                    objArr3[z11 ? 1 : 0] = obj2;
                    objArr3[1] = wb.g.B0;
                    j("s4s-att-must-appear", objArr3, jVar4);
                    this.f719c.g(b10, uVar2);
                    jVar4 = hc.c.k(jVar4);
                    fVar4 = fVar6;
                } else {
                    hc.k kVar2 = (hc.k) b10[f.Q];
                    if (kVar.a() == 1 && kVar.h() == 20) {
                        uVar2.f817l.m(kVar2);
                        throw null;
                    }
                    if (vector4 == null) {
                        vector4 = new Vector();
                        fVar3 = new bc.f();
                    } else {
                        fVar3 = fVar6;
                    }
                    vector4.addElement(str4);
                    fVar3.q(null);
                    if (f10) {
                        vector3.addElement(kVar2);
                    }
                    he.j f11 = hc.c.f(jVar4);
                    if (f11 == null || !hc.c.h(f11).equals(wb.g.f35564h)) {
                        String p10 = hc.c.p(jVar4);
                        if (p10 != null) {
                            objArr2 = b10;
                            z10 = f10;
                            s15 = s17;
                            s16 = s18;
                            jVar2 = jVar3;
                            str3 = "s4s-elt-must-match.1";
                            i10 = 3;
                            vector2 = vector4;
                            fVar3.o(fVar3.getLength() - 1, p(jVar4, p10, objArr2, false, uVar2));
                            if (f11 != null) {
                                Object[] objArr4 = new Object[i10];
                                objArr4[0] = "enumeration";
                                objArr4[1] = "(annotation?)";
                                objArr4[2] = hc.c.h(f11);
                                j(str3, objArr4, f11);
                            }
                            fVar4 = fVar3;
                            s17 = s15;
                            vector4 = vector2;
                            objArr = objArr2;
                            s18 = s16;
                        }
                    } else {
                        fVar3.o(fVar3.getLength() - 1, m(f11, b10, z11, uVar2));
                        f11 = hc.c.k(f11);
                    }
                    objArr2 = b10;
                    s16 = s18;
                    vector2 = vector4;
                    z10 = f10;
                    jVar2 = jVar3;
                    str3 = "s4s-elt-must-match.1";
                    i10 = 3;
                    s15 = s17;
                    if (f11 != null) {
                    }
                    fVar4 = fVar3;
                    s17 = s15;
                    vector4 = vector2;
                    objArr = objArr2;
                    s18 = s16;
                }
            } else {
                short s19 = s18;
                z10 = f10;
                jVar2 = jVar3;
                s10 = s17;
                Object obj3 = wb.g.K;
                if (h10.equals(obj3)) {
                    Object[] a10 = this.f719c.a(jVar4, false, uVar2);
                    String str5 = (String) a10[f.P];
                    if (str5 == null) {
                        j("s4s-att-must-appear", new Object[]{obj3, wb.g.B0}, jVar4);
                        this.f719c.g(a10, uVar2);
                        jVar4 = hc.c.k(jVar4);
                        fVar4 = fVar6;
                        s17 = s10;
                        f10 = z10;
                        jVar3 = jVar2;
                        s18 = s19;
                        z11 = false;
                    } else {
                        if (this.f722f.length() != 0) {
                            this.f722f.append("|");
                        }
                        this.f722f.append(str5);
                        he.j f12 = hc.c.f(jVar4);
                        if (f12 == null || !hc.c.h(f12).equals(wb.g.f35564h)) {
                            String p11 = hc.c.p(jVar4);
                            if (p11 != null) {
                                if (fVar5 == null) {
                                    fVar5 = new bc.f();
                                }
                                fVar2 = fVar6;
                                str2 = "s4s-elt-must-match.1";
                                vector = vector4;
                                fVar5.q(p(jVar4, p11, a10, false, uVar2));
                                if (f12 != null) {
                                    j(str2, new Object[]{"pattern", "(annotation?)", hc.c.h(f12)}, f12);
                                }
                                objArr = a10;
                                s17 = s10;
                                s18 = s19;
                                fVar4 = fVar2;
                                vector4 = vector;
                                z12 = true;
                            }
                        } else {
                            if (fVar5 == null) {
                                fVar5 = new bc.f();
                            }
                            fVar5.q(m(f12, a10, false, uVar2));
                            f12 = hc.c.k(f12);
                        }
                        fVar2 = fVar6;
                        str2 = "s4s-elt-must-match.1";
                        vector = vector4;
                        if (f12 != null) {
                        }
                        objArr = a10;
                        s17 = s10;
                        s18 = s19;
                        fVar4 = fVar2;
                        vector4 = vector;
                        z12 = true;
                    }
                } else {
                    fVar = fVar6;
                    Vector vector5 = vector4;
                    if (!h10.equals(wb.g.I)) {
                        if (!h10.equals(wb.g.F)) {
                            if (!h10.equals(wb.g.D)) {
                                if (!h10.equals(wb.g.E)) {
                                    if (!h10.equals(wb.g.G)) {
                                        if (!h10.equals(wb.g.H)) {
                                            if (!h10.equals(wb.g.S)) {
                                                if (!h10.equals(wb.g.f35592v)) {
                                                    if (!h10.equals(wb.g.V)) {
                                                        if (!h10.equals(wb.g.B)) {
                                                            s11 = s19;
                                                            vector4 = vector5;
                                                            break;
                                                        }
                                                        s12 = 1;
                                                    } else {
                                                        s12 = 16;
                                                    }
                                                } else {
                                                    s12 = 1024;
                                                }
                                            } else {
                                                s12 = 512;
                                            }
                                        } else {
                                            s12 = 256;
                                        }
                                    } else {
                                        s12 = 128;
                                    }
                                } else {
                                    s12 = 32;
                                }
                            } else {
                                s12 = 64;
                            }
                        } else {
                            s12 = 4;
                        }
                    } else {
                        s12 = 2;
                    }
                    Object[] a11 = this.f719c.a(jVar4, false, uVar2);
                    if ((s19 & s12) != 0) {
                        j("src-single-facet-value", new Object[]{h10}, jVar4);
                    } else {
                        int i11 = f.P;
                        if (a11[i11] != null) {
                            short s20 = (short) (s19 | s12);
                            if (((Boolean) a11[f.f696r]).booleanValue()) {
                                s10 = (short) (s10 | s12);
                            }
                            if (s12 == 1) {
                                this.f723g.f32456a = ((bc.d) a11[i11]).a();
                                z13 = true;
                            } else if (s12 == 2) {
                                this.f723g.f32457b = ((bc.d) a11[i11]).a();
                                z14 = true;
                            } else if (s12 == 4) {
                                this.f723g.f32458c = ((bc.d) a11[i11]).a();
                                z15 = true;
                            } else if (s12 == 16) {
                                this.f723g.f32459d = ((bc.d) a11[i11]).b();
                            } else if (s12 == 32) {
                                this.f723g.f32465j = (String) a11[i11];
                            } else if (s12 == 64) {
                                this.f723g.f32466k = (String) a11[i11];
                            } else if (s12 == 128) {
                                this.f723g.f32468m = (String) a11[i11];
                            } else if (s12 == 256) {
                                this.f723g.f32467l = (String) a11[i11];
                            } else if (s12 == 512) {
                                this.f723g.f32460e = ((bc.d) a11[i11]).a();
                            } else if (s12 == 1024) {
                                this.f723g.f32461f = ((bc.d) a11[i11]).a();
                            }
                            he.j f13 = hc.c.f(jVar4);
                            if (f13 == null || !hc.c.h(f13).equals(wb.g.f35564h)) {
                                String p12 = hc.c.p(jVar4);
                                if (p12 != null) {
                                    s13 = s12;
                                    obj = h10;
                                    s14 = s20;
                                    str = "s4s-elt-must-match.1";
                                    lVar = p(jVar4, p12, a11, false, uVar2);
                                    f13 = f13;
                                } else {
                                    s13 = s12;
                                    obj = h10;
                                    s14 = s20;
                                    str = "s4s-elt-must-match.1";
                                    lVar = null;
                                }
                            } else {
                                wb.l m10 = m(f13, a11, false, uVar2);
                                f13 = hc.c.k(f13);
                                s13 = s12;
                                obj = h10;
                                s14 = s20;
                                lVar = m10;
                                str = "s4s-elt-must-match.1";
                            }
                            if (s13 == 1) {
                                this.f723g.f32469n = lVar;
                            } else if (s13 == 2) {
                                this.f723g.f32470o = lVar;
                            } else if (s13 == 4) {
                                this.f723g.f32471p = lVar;
                            } else if (s13 == 16) {
                                this.f723g.f32472q = lVar;
                            } else if (s13 == 32) {
                                this.f723g.f32477v = lVar;
                            } else if (s13 == 64) {
                                this.f723g.f32478w = lVar;
                            } else if (s13 == 128) {
                                this.f723g.f32480y = lVar;
                            } else if (s13 == 256) {
                                this.f723g.f32479x = lVar;
                            } else if (s13 == 512) {
                                this.f723g.f32473r = lVar;
                            } else if (s13 == 1024) {
                                this.f723g.f32474s = lVar;
                            }
                            if (f13 != null) {
                                j(str, new Object[]{obj, "(annotation?)", hc.c.h(f13)}, f13);
                            }
                            s17 = s10;
                            objArr = a11;
                            s18 = s14;
                            fVar4 = fVar;
                            vector4 = vector5;
                        } else if (jVar4.c0(null, "value") == null) {
                            j("s4s-att-must-appear", new Object[]{jVar4.T(), wb.g.B0}, jVar4);
                        }
                    }
                    this.f719c.g(a11, uVar2);
                    jVar4 = hc.c.k(jVar4);
                    s18 = s19;
                    s17 = s10;
                    f10 = z10;
                    jVar3 = jVar2;
                    fVar4 = fVar;
                    vector4 = vector5;
                    z11 = false;
                }
            }
            this.f719c.g(objArr, uVar2);
            jVar4 = hc.c.k(jVar4);
            f10 = z10;
            jVar3 = jVar2;
            z11 = false;
        }
    }

    wb.l p(he.j jVar, String str, Object[] objArr, boolean z10, u uVar) {
        String substring;
        wb.e F = this.f717a.F(uVar.f813h);
        Vector vector = (Vector) objArr[f.D];
        if (vector == null || vector.isEmpty()) {
            if (this.f720d) {
                uVar.b(new e(str, jVar));
            }
            return new wb.l(str, F);
        }
        StringBuffer stringBuffer = new StringBuffer(64);
        stringBuffer.append(" ");
        int i10 = 0;
        while (i10 < vector.size()) {
            int i11 = i10 + 1;
            String str2 = (String) vector.elementAt(i10);
            int indexOf = str2.indexOf(58);
            if (indexOf == -1) {
                substring = "";
            } else {
                substring = str2.substring(0, indexOf);
                str2.substring(indexOf + 1);
            }
            uVar.f806a.e(this.f718b.a(substring));
            stringBuffer.append(str2);
            stringBuffer.append("=\"");
            i10 += 2;
            stringBuffer.append(i((String) vector.elementAt(i11)));
            stringBuffer.append("\" ");
        }
        StringBuffer stringBuffer2 = new StringBuffer(str.length() + stringBuffer.length());
        String str3 = wb.g.f35564h;
        int indexOf2 = str.indexOf(str3);
        if (indexOf2 == -1) {
            return null;
        }
        int length = indexOf2 + str3.length();
        stringBuffer2.append(str.substring(0, length));
        stringBuffer2.append(stringBuffer.toString());
        stringBuffer2.append(str.substring(length, str.length()));
        String stringBuffer3 = stringBuffer2.toString();
        if (this.f720d) {
            uVar.b(new e(stringBuffer3, jVar));
        }
        return new wb.l(stringBuffer3, F);
    }
}
