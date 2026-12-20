package qb;

import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class a extends d {

    /* renamed from: g, reason: collision with root package name */
    private final int f33077g;

    /* renamed from: h, reason: collision with root package name */
    private final String f33078h;

    /* renamed from: i, reason: collision with root package name */
    private int f33079i;

    public a(int i10, String str, int i11) {
        super(i10);
        this.f33077g = i10;
        this.f33078h = str;
        this.f33079i = i11;
    }

    @Override // qb.d
    protected void a(e eVar) {
        int i10 = this.f33079i;
        if (i10 == -1) {
            eVar.g();
        } else {
            eVar.d(i10);
        }
    }

    @Override // qb.d
    protected void b(e eVar) {
        int i10 = this.f33079i;
        if (i10 == -1) {
            eVar.g();
        } else {
            eVar.d(i10);
        }
    }

    @Override // qb.d
    public boolean e() {
        return this.f33079i == -1;
    }

    final int j() {
        return this.f33079i;
    }

    final String k() {
        return this.f33078h;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(PolyshapeWriter.KEY_ARG_START);
        stringBuffer.append("##any:uri=");
        stringBuffer.append(this.f33078h);
        stringBuffer.append(PolyshapeWriter.KEY_ARG_END);
        if (this.f33079i >= 0) {
            stringBuffer.append(" (Pos:");
            stringBuffer.append(Integer.toString(this.f33079i));
            stringBuffer.append(PolyshapeWriter.KEY_ARG_END);
        }
        return stringBuffer.toString();
    }
}
