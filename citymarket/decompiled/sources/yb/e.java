package yb;

import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class e extends qb.d {

    /* renamed from: g, reason: collision with root package name */
    private final Object f36653g;

    /* renamed from: h, reason: collision with root package name */
    private int f36654h;

    /* renamed from: i, reason: collision with root package name */
    private int f36655i;

    public e(int i10, Object obj, int i11, int i12) {
        super(i10);
        this.f36653g = obj;
        this.f36654h = i11;
        this.f36655i = i12;
    }

    @Override // qb.d
    protected void a(qb.e eVar) {
        int i10 = this.f36655i;
        if (i10 == -1) {
            eVar.g();
        } else {
            eVar.d(i10);
        }
    }

    @Override // qb.d
    protected void b(qb.e eVar) {
        int i10 = this.f36655i;
        if (i10 == -1) {
            eVar.g();
        } else {
            eVar.d(i10);
        }
    }

    @Override // qb.d
    public boolean e() {
        return this.f36655i == -1;
    }

    final Object j() {
        return this.f36653g;
    }

    final int k() {
        return this.f36654h;
    }

    final int l() {
        return this.f36655i;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(this.f36653g.toString());
        if (this.f36655i >= 0) {
            stringBuffer.append(" (Pos:");
            stringBuffer.append(Integer.toString(this.f36655i));
            stringBuffer.append(PolyshapeWriter.KEY_ARG_END);
        }
        return stringBuffer.toString();
    }
}
