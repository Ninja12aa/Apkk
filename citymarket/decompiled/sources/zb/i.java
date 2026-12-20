package zb;

import hc.y;
import java.util.ArrayList;
import java.util.Enumeration;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class i extends b {

    /* renamed from: h, reason: collision with root package name */
    h[][] f37015h;

    /* renamed from: i, reason: collision with root package name */
    f f37016i;

    /* renamed from: j, reason: collision with root package name */
    int f37017j;

    /* renamed from: k, reason: collision with root package name */
    int f37018k;

    /* renamed from: l, reason: collision with root package name */
    boolean f37019l;

    /* renamed from: m, reason: collision with root package name */
    private StringBuffer f37020m = null;

    public i() {
        Q();
    }

    private static String F(String str, int i10) {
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

    private static String J(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (charAt == '\"' || charAt == '<' || charAt == '&' || charAt == '\t' || charAt == '\n' || charAt == '\r') {
                return F(str, i10);
            }
        }
        return str;
    }

    private void K(ic.c cVar, ic.d dVar, f fVar) {
        fVar.f37009a = cVar.f29468a;
        fVar.f37010b = cVar.f29469b;
        fVar.f37011c = cVar.f29470c;
        fVar.f37012d = cVar.f29471d;
        fVar.f36998g = this;
        he.a[] aVarArr = new he.a[dVar.getLength()];
        for (int i10 = 0; i10 < dVar.getLength(); i10++) {
            aVarArr[i10] = new a(fVar, dVar.r(i10), dVar.a(i10), dVar.c(i10), dVar.d(i10), dVar.e(i10));
        }
        fVar.f36999h = aVarArr;
        if (this.f37018k == this.f37015h.length) {
            V();
        }
        h[][] hVarArr = this.f37015h;
        h hVar = hVarArr[this.f37017j][0];
        f fVar2 = this.f37016i;
        if (hVar != fVar2) {
            int i11 = this.f37018k;
            hVarArr[i11][0] = fVar2;
            this.f37018k = i11 + 1;
            this.f37017j = i11;
        }
        int i12 = 1;
        while (true) {
            h[][] hVarArr2 = this.f37015h;
            int i13 = this.f37017j;
            h[] hVarArr3 = hVarArr2[i13];
            if (i12 >= hVarArr3.length) {
                Z(i13);
                break;
            } else if (hVarArr3[i12] == null) {
                break;
            } else {
                i12++;
            }
        }
        h[][] hVarArr4 = this.f37015h;
        int i14 = this.f37017j;
        hVarArr4[i14][i12] = fVar;
        this.f37016i.f37002k = i14;
        fVar.f37000i = i14;
        fVar.f37001j = i12;
    }

    private void V() {
        h[][] hVarArr = this.f37015h;
        int length = hVarArr.length + 15;
        h[][] hVarArr2 = new h[length][];
        System.arraycopy(hVarArr, 0, hVarArr2, 0, hVarArr.length);
        for (int length2 = this.f37015h.length; length2 < length; length2++) {
            hVarArr2[length2] = new h[10];
        }
        this.f37015h = hVarArr2;
    }

    private void Z(int i10) {
        h[] hVarArr = this.f37015h[i10];
        h[] hVarArr2 = new h[hVarArr.length + 10];
        System.arraycopy(hVarArr, 0, hVarArr2, 0, hVarArr.length);
        this.f37015h[i10] = hVarArr2;
    }

    public void A() {
        int i10 = this.f37016i.f37000i;
        this.f37017j = i10;
        this.f37016i = (f) this.f37015h[i10][0];
    }

    void C(String str, boolean z10) {
        if (!z10) {
            StringBuffer stringBuffer = this.f37020m;
            stringBuffer.append("</");
            stringBuffer.append(str);
            stringBuffer.append(">");
            return;
        }
        StringBuffer stringBuffer2 = this.f37020m;
        stringBuffer2.append("\n</");
        stringBuffer2.append(str);
        stringBuffer2.append(">");
        this.f37016i.f37007p = this.f37020m.toString();
        this.f37020m = null;
    }

    @Override // he.g
    public he.j G() {
        return (f) this.f37015h[0][1];
    }

    void O(String str, ic.j jVar) {
        StringBuffer stringBuffer = this.f37020m;
        stringBuffer.append("<?");
        stringBuffer.append(str);
        if (jVar.f29474c > 0) {
            StringBuffer stringBuffer2 = this.f37020m;
            stringBuffer2.append(PolyshapeWriter.KEY_SEPERATOR);
            stringBuffer2.append(jVar.f29472a, jVar.f29473b, jVar.f29474c);
        }
        this.f37020m.append("?>");
    }

    public void Q() {
        if (this.f37015h != null) {
            for (int i10 = 0; i10 < this.f37015h.length; i10++) {
                int i11 = 0;
                while (true) {
                    h[] hVarArr = this.f37015h[i10];
                    if (i11 < hVarArr.length) {
                        hVarArr[i11] = null;
                        i11++;
                    }
                }
            }
        }
        this.f37015h = new h[15][];
        f fVar = new f(0, 0, 0);
        this.f37016i = fVar;
        fVar.f37011c = "DOCUMENT_NODE";
        this.f37017j = 0;
        this.f37018k = 1;
        this.f37019l = false;
        for (int i12 = 0; i12 < 15; i12++) {
            this.f37015h[i12] = new h[10];
        }
        this.f37015h[this.f37017j][0] = this.f37016i;
    }

    void a0(ic.c cVar, ic.d dVar, ic.b bVar) {
        j0(cVar.f29470c, dVar, bVar);
    }

    void i(ic.j jVar) {
        String str;
        if (this.f37019l) {
            this.f37020m.append(jVar.f29472a, jVar.f29473b, jVar.f29474c);
            return;
        }
        StringBuffer stringBuffer = this.f37020m;
        for (int i10 = jVar.f29473b; i10 < jVar.f29473b + jVar.f29474c; i10++) {
            char c10 = jVar.f29472a[i10];
            if (c10 == '&') {
                str = "&amp;";
            } else if (c10 == '<') {
                str = "&lt;";
            } else if (c10 == '>') {
                str = "&gt;";
            } else if (c10 == '\r') {
                str = "&#xD;";
            } else {
                stringBuffer.append(c10);
            }
            stringBuffer.append(str);
        }
    }

    void j0(String str, ic.d dVar, ic.b bVar) {
        if (this.f37020m == null) {
            this.f37020m = new StringBuffer(256);
        }
        StringBuffer stringBuffer = this.f37020m;
        stringBuffer.append("<");
        stringBuffer.append(str);
        stringBuffer.append(" ");
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < dVar.getLength(); i10++) {
            String e10 = dVar.e(i10);
            String r10 = dVar.r(i10);
            String c10 = dVar.c(i10);
            String str2 = y.f28838c;
            if (r10 == str2 || c10 == str2) {
                arrayList.add(r10 == str2 ? dVar.a(i10) : y.f28836a);
            }
            StringBuffer stringBuffer2 = this.f37020m;
            stringBuffer2.append(c10);
            stringBuffer2.append("=\"");
            stringBuffer2.append(J(e10));
            stringBuffer2.append("\" ");
        }
        Enumeration f10 = bVar.f();
        while (f10.hasMoreElements()) {
            String str3 = (String) f10.nextElement();
            String e11 = bVar.e(str3);
            if (e11 == null) {
                e11 = y.f28836a;
            }
            if (!arrayList.contains(str3)) {
                if (str3 == y.f28836a) {
                    StringBuffer stringBuffer3 = this.f37020m;
                    stringBuffer3.append("xmlns");
                    stringBuffer3.append("=\"");
                    stringBuffer3.append(J(e11));
                    stringBuffer3.append("\" ");
                } else {
                    StringBuffer stringBuffer4 = this.f37020m;
                    stringBuffer4.append("xmlns:");
                    stringBuffer4.append(str3);
                    stringBuffer4.append("=\"");
                    stringBuffer4.append(J(e11));
                    stringBuffer4.append("\" ");
                }
            }
        }
        this.f37020m.append(">\n");
    }

    void o(String str) {
        this.f37020m.append(str);
    }

    void p(ic.j jVar) {
        this.f37020m.append("<!--");
        int i10 = jVar.f29474c;
        if (i10 > 0) {
            this.f37020m.append(jVar.f29472a, jVar.f29473b, i10);
        }
        this.f37020m.append("-->");
    }

    public f q(ic.c cVar, ic.d dVar, int i10, int i11, int i12) {
        f fVar = new f(i10, i11, i12);
        K(cVar, dVar, fVar);
        return fVar;
    }

    void s(ic.c cVar, f fVar) {
        StringBuffer stringBuffer = this.f37020m;
        stringBuffer.append("\n</");
        stringBuffer.append(cVar.f29470c);
        stringBuffer.append(">");
        fVar.f37006o = this.f37020m.toString();
        this.f37020m = null;
    }

    void u() {
        this.f37020m.append("]]>");
        this.f37019l = false;
    }

    void u0() {
        this.f37019l = true;
        this.f37020m.append("<![CDATA[");
    }

    void v(ic.c cVar) {
        w(cVar.f29470c);
    }

    void v0(ic.c cVar, ic.d dVar) {
        y0(cVar.f29470c, dVar);
    }

    void w(String str) {
        StringBuffer stringBuffer = this.f37020m;
        stringBuffer.append("</");
        stringBuffer.append(str);
        stringBuffer.append(">");
    }

    @Override // he.g
    public he.f y() {
        return j.b();
    }

    void y0(String str, ic.d dVar) {
        StringBuffer stringBuffer = this.f37020m;
        stringBuffer.append("<");
        stringBuffer.append(str);
        for (int i10 = 0; i10 < dVar.getLength(); i10++) {
            String e10 = dVar.e(i10);
            StringBuffer stringBuffer2 = this.f37020m;
            stringBuffer2.append(" ");
            stringBuffer2.append(dVar.c(i10));
            stringBuffer2.append("=\"");
            stringBuffer2.append(J(e10));
            stringBuffer2.append("\"");
        }
        this.f37020m.append(">");
    }

    public f z0(ic.c cVar, ic.d dVar, int i10, int i11, int i12) {
        f fVar = new f(i10, i11, i12);
        K(cVar, dVar, fVar);
        this.f37016i = fVar;
        return fVar;
    }
}
