package ob;

import java.io.CharConversionException;
import java.io.EOFException;
import ob.l;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class r {

    /* renamed from: f, reason: collision with root package name */
    private static final char[] f32379f = {PolyshapeWriter.KEY_LINE, '.', PolyshapeWriter.KEY_LINE};

    /* renamed from: g, reason: collision with root package name */
    protected static final String f32380g = "version".intern();

    /* renamed from: h, reason: collision with root package name */
    protected static final String f32381h = "[xml]".intern();

    /* renamed from: a, reason: collision with root package name */
    protected hc.q f32382a;

    /* renamed from: b, reason: collision with root package name */
    protected n f32383b;

    /* renamed from: c, reason: collision with root package name */
    protected l f32384c;

    /* renamed from: d, reason: collision with root package name */
    protected String f32385d = null;

    /* renamed from: e, reason: collision with root package name */
    private final char[] f32386e = {'<', '?', 'x', 'm', 'l', PolyshapeWriter.KEY_SEPERATOR, 'v', 'e', 'r', 's', 'i', 'o', 'n', '=', PolyshapeWriter.KEY_SEPERATOR, PolyshapeWriter.KEY_SEPERATOR, PolyshapeWriter.KEY_SEPERATOR, PolyshapeWriter.KEY_SEPERATOR, PolyshapeWriter.KEY_SEPERATOR};

    private void b(l lVar, char[] cArr, int i10) {
        l.j y10 = lVar.y();
        int i11 = y10.f32319q;
        int i12 = y10.f32316n;
        int i13 = (i11 - i12) + i10;
        char[] cArr2 = y10.f32315m;
        if (i13 > cArr2.length) {
            char[] cArr3 = new char[((i11 + i10) - i12) + 1];
            y10.f32315m = cArr3;
            System.arraycopy(cArr2, 0, cArr3, 0, cArr2.length);
        }
        int i14 = y10.f32316n;
        if (i14 < i10) {
            char[] cArr4 = y10.f32315m;
            System.arraycopy(cArr4, i14, cArr4, i10, y10.f32319q - i14);
            y10.f32319q += i10 - y10.f32316n;
        } else {
            for (int i15 = i10; i15 < y10.f32316n; i15++) {
                y10.f32315m[i15] = PolyshapeWriter.KEY_SEPERATOR;
            }
        }
        System.arraycopy(cArr, 0, y10.f32315m, 0, i10);
        y10.f32316n = 0;
        y10.f32317o = 0;
        y10.f32318p = 0;
        y10.f32308f = 1;
        y10.f32309g = 1;
    }

    public short a(kc.k kVar) {
        char[] cArr;
        int i10 = 0;
        this.f32385d = this.f32384c.T(f32381h, kVar, false, true);
        this.f32384c.R((short) 1);
        m C = this.f32384c.C();
        try {
            if (!C.C("<?xml")) {
                return (short) 1;
            }
            if (!C.A()) {
                b(this.f32384c, this.f32386e, 5);
                return (short) 1;
            }
            if (!C.C("version")) {
                b(this.f32384c, this.f32386e, 6);
                return (short) 1;
            }
            C.A();
            if (C.k() != 61) {
                b(this.f32384c, this.f32386e, 13);
                return (short) 1;
            }
            C.n();
            C.A();
            this.f32386e[14] = (char) C.n();
            for (int i11 = 0; i11 < f32379f.length; i11++) {
                this.f32386e[i11 + 15] = (char) C.n();
            }
            this.f32386e[18] = (char) C.n();
            b(this.f32384c, this.f32386e, 19);
            while (true) {
                cArr = f32379f;
                if (i10 >= cArr.length || this.f32386e[i10 + 15] != cArr[i10]) {
                    break;
                }
                i10++;
            }
            return i10 == cArr.length ? (short) 2 : (short) 1;
        } catch (EOFException unused) {
            this.f32383b.j("http://www.w3.org/TR/1998/REC-xml-19980210", "PrematureEOF", null, (short) 2);
            return (short) -1;
        } catch (sb.c e10) {
            this.f32383b.k(e10.b(), e10.c(), e10.a(), (short) 2, e10);
            return (short) -1;
        } catch (CharConversionException e11) {
            this.f32383b.k("http://www.w3.org/TR/1998/REC-xml-19980210", "CharConversionFailure", null, (short) 2, e11);
            return (short) -1;
        }
    }

    public void c(kc.b bVar) {
        this.f32382a = (hc.q) bVar.a("http://apache.org/xml/properties/internal/symbol-table");
        this.f32383b = (n) bVar.a("http://apache.org/xml/properties/internal/error-reporter");
        this.f32384c = (l) bVar.a("http://apache.org/xml/properties/internal/entity-manager");
        int i10 = 14;
        while (true) {
            char[] cArr = this.f32386e;
            if (i10 >= cArr.length) {
                return;
            }
            cArr[i10] = PolyshapeWriter.KEY_SEPERATOR;
            i10++;
        }
    }

    public void d(k kVar, short s10) {
        l lVar;
        short s11 = 1;
        if (s10 == 1) {
            lVar = this.f32384c;
        } else {
            lVar = this.f32384c;
            s11 = 2;
        }
        lVar.R(s11);
        this.f32383b.l(this.f32384c.C());
        this.f32384c.Q(kVar);
        kVar.e(f32381h, this.f32384c.z(), this.f32385d, null);
    }
}
