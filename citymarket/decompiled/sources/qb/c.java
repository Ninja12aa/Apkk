package qb;

import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class c extends d {

    /* renamed from: g, reason: collision with root package name */
    private final ic.c f33082g;

    /* renamed from: h, reason: collision with root package name */
    private int f33083h;

    public c(ic.c cVar) {
        super(0);
        ic.c cVar2 = new ic.c();
        this.f33082g = cVar2;
        this.f33083h = -1;
        cVar2.b(cVar);
    }

    @Override // qb.d
    protected void a(e eVar) {
        int i10 = this.f33083h;
        if (i10 == -1) {
            eVar.g();
        } else {
            eVar.d(i10);
        }
    }

    @Override // qb.d
    protected void b(e eVar) {
        int i10 = this.f33083h;
        if (i10 == -1) {
            eVar.g();
        } else {
            eVar.d(i10);
        }
    }

    @Override // qb.d
    public boolean e() {
        return this.f33083h == -1;
    }

    final ic.c j() {
        return this.f33082g;
    }

    final void k(int i10) {
        this.f33083h = i10;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(this.f33082g.toString());
        stringBuffer.append(" (");
        stringBuffer.append(this.f33082g.f29471d);
        stringBuffer.append(',');
        stringBuffer.append(this.f33082g.f29469b);
        stringBuffer.append(PolyshapeWriter.KEY_ARG_END);
        if (this.f33083h >= 0) {
            stringBuffer.append(" (Pos:");
            stringBuffer.append(Integer.toString(this.f33083h));
            stringBuffer.append(PolyshapeWriter.KEY_ARG_END);
        }
        return stringBuffer.toString();
    }

    public c(ic.c cVar, int i10) {
        super(0);
        ic.c cVar2 = new ic.c();
        this.f33082g = cVar2;
        this.f33083h = -1;
        cVar2.b(cVar);
        this.f33083h = i10;
    }
}
