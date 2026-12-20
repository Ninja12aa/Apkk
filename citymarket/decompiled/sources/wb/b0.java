package wb;

import org.apache.commons.codec.language.Soundex;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class b0 implements lc.r {

    /* renamed from: a, reason: collision with root package name */
    public short f35498a = 0;

    /* renamed from: b, reason: collision with root package name */
    public lc.t f35499b = null;

    /* renamed from: c, reason: collision with root package name */
    public int f35500c = 1;

    /* renamed from: d, reason: collision with root package name */
    public int f35501d = 1;

    /* renamed from: e, reason: collision with root package name */
    public lc.q f35502e = null;

    /* renamed from: f, reason: collision with root package name */
    private String f35503f = null;

    @Override // lc.r
    public lc.t f() {
        return this.f35499b;
    }

    @Override // lc.p
    public String getName() {
        return null;
    }

    @Override // lc.p
    public String i() {
        return null;
    }

    void j(StringBuffer stringBuffer) {
        String str;
        short s10 = this.f35498a;
        if (s10 != 0) {
            if (s10 != 1) {
                if (s10 == 2) {
                    stringBuffer.append(PolyshapeWriter.KEY_ARG_START);
                    stringBuffer.append(this.f35499b.toString());
                    stringBuffer.append(PolyshapeWriter.KEY_ARG_END);
                    return;
                } else if (s10 != 3) {
                    return;
                }
            }
            str = this.f35499b.toString();
        } else {
            str = "EMPTY";
        }
        stringBuffer.append(str);
    }

    public boolean k() {
        return o() == 0;
    }

    public boolean l() {
        return this.f35501d == -1;
    }

    public boolean m() {
        short s10 = this.f35498a;
        if (s10 == 0) {
            return true;
        }
        if (s10 == 1 || s10 == 2) {
            return false;
        }
        return ((y) this.f35499b).j();
    }

    public int n() {
        short s10 = this.f35498a;
        if (s10 == 0) {
            return 0;
        }
        if (s10 != 3) {
            return this.f35501d;
        }
        int k10 = ((y) this.f35499b).k();
        if (k10 == -1) {
            return -1;
        }
        if (k10 == 0 || this.f35501d != -1) {
            return k10 * this.f35501d;
        }
        return -1;
    }

    public int o() {
        short s10 = this.f35498a;
        if (s10 == 0) {
            return 0;
        }
        return s10 == 3 ? ((y) this.f35499b).n() * this.f35500c : this.f35500c;
    }

    public String toString() {
        if (this.f35503f == null) {
            StringBuffer stringBuffer = new StringBuffer();
            j(stringBuffer);
            int i10 = this.f35500c;
            if ((i10 != 0 || this.f35501d != 0) && (i10 != 1 || this.f35501d != 1)) {
                stringBuffer.append('{');
                stringBuffer.append(this.f35500c);
                int i11 = this.f35501d;
                if (i11 == -1) {
                    stringBuffer.append("-UNBOUNDED");
                } else if (this.f35500c != i11) {
                    stringBuffer.append(Soundex.SILENT_MARKER);
                    stringBuffer.append(this.f35501d);
                }
                stringBuffer.append('}');
            }
            this.f35503f = stringBuffer.toString();
        }
        return this.f35503f;
    }
}
