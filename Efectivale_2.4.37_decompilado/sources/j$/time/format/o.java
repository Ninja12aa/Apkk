package j$.time.format;

import j$.time.ZoneId;

/* loaded from: classes2.dex */
public final class o implements j$.time.temporal.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j$.time.chrono.b f12239a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j$.time.temporal.n f12240b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j$.time.chrono.m f12241c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ZoneId f12242d;

    @Override // j$.time.temporal.n
    public final /* synthetic */ int h(j$.time.temporal.q qVar) {
        return j$.time.temporal.r.a(this, qVar);
    }

    public o(j$.time.chrono.b bVar, j$.time.temporal.n nVar, j$.time.chrono.m mVar, ZoneId zoneId) {
        this.f12239a = bVar;
        this.f12240b = nVar;
        this.f12241c = mVar;
        this.f12242d = zoneId;
    }

    @Override // j$.time.temporal.n
    public final boolean e(j$.time.temporal.q qVar) {
        j$.time.chrono.b bVar = this.f12239a;
        if (bVar != null && qVar.isDateBased()) {
            return bVar.e(qVar);
        }
        return this.f12240b.e(qVar);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.u j(j$.time.temporal.q qVar) {
        j$.time.chrono.b bVar = this.f12239a;
        if (bVar != null && qVar.isDateBased()) {
            return bVar.j(qVar);
        }
        return this.f12240b.j(qVar);
    }

    @Override // j$.time.temporal.n
    public final long v(j$.time.temporal.q qVar) {
        j$.time.chrono.b bVar = this.f12239a;
        if (bVar != null && qVar.isDateBased()) {
            return bVar.v(qVar);
        }
        return this.f12240b.v(qVar);
    }

    @Override // j$.time.temporal.n
    public final Object k(a aVar) {
        if (aVar == j$.time.temporal.r.f12309b) {
            return this.f12241c;
        }
        if (aVar == j$.time.temporal.r.f12308a) {
            return this.f12242d;
        }
        if (aVar == j$.time.temporal.r.f12310c) {
            return this.f12240b.k(aVar);
        }
        return aVar.a(this);
    }

    public final String toString() {
        String str;
        String str2 = "";
        j$.time.chrono.m mVar = this.f12241c;
        if (mVar != null) {
            str = " with chronology " + mVar;
        } else {
            str = "";
        }
        ZoneId zoneId = this.f12242d;
        if (zoneId != null) {
            str2 = " with zone " + zoneId;
        }
        return this.f12240b + str + str2;
    }
}
