package wb;

import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class y implements lc.t {

    /* renamed from: a, reason: collision with root package name */
    public short f35799a;

    /* renamed from: b, reason: collision with root package name */
    public b0[] f35800b = null;

    /* renamed from: c, reason: collision with root package name */
    public int f35801c = 0;

    /* renamed from: d, reason: collision with root package name */
    public lc.q f35802d = null;

    /* renamed from: e, reason: collision with root package name */
    private String f35803e = null;

    private int l() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f35801c; i11++) {
            int n10 = this.f35800b[i11].n();
            if (n10 == -1) {
                return -1;
            }
            i10 += n10;
        }
        return i10;
    }

    private int m() {
        int i10 = 0;
        if (this.f35801c > 0 && (i10 = this.f35800b[0].n()) == -1) {
            return -1;
        }
        for (int i11 = 1; i11 < this.f35801c; i11++) {
            int n10 = this.f35800b[i11].n();
            if (n10 == -1) {
                return -1;
            }
            if (n10 > i10) {
                i10 = n10;
            }
        }
        return i10;
    }

    private int o() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f35801c; i11++) {
            i10 += this.f35800b[i11].o();
        }
        return i10;
    }

    private int p() {
        int o10 = this.f35801c > 0 ? this.f35800b[0].o() : 0;
        for (int i10 = 1; i10 < this.f35801c; i10++) {
            int o11 = this.f35800b[i10].o();
            if (o11 < o10) {
                o10 = o11;
            }
        }
        return o10;
    }

    @Override // lc.p
    public String getName() {
        return null;
    }

    @Override // lc.p
    public String i() {
        return null;
    }

    public boolean j() {
        for (int i10 = 0; i10 < this.f35801c; i10++) {
            if (!this.f35800b[i10].m()) {
                return false;
            }
        }
        return true;
    }

    public int k() {
        return this.f35799a == 101 ? m() : l();
    }

    public int n() {
        return this.f35799a == 101 ? p() : o();
    }

    public String toString() {
        if (this.f35803e == null) {
            StringBuffer stringBuffer = new StringBuffer();
            if (this.f35799a == 103) {
                stringBuffer.append("all(");
            } else {
                stringBuffer.append(PolyshapeWriter.KEY_ARG_START);
            }
            if (this.f35801c > 0) {
                stringBuffer.append(this.f35800b[0].toString());
            }
            for (int i10 = 1; i10 < this.f35801c; i10++) {
                stringBuffer.append(this.f35799a == 101 ? '|' : ',');
                stringBuffer.append(this.f35800b[i10].toString());
            }
            stringBuffer.append(PolyshapeWriter.KEY_ARG_END);
            this.f35803e = stringBuffer.toString();
        }
        return this.f35803e;
    }
}
