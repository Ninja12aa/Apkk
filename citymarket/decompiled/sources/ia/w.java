package ia;

import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
final class w {

    /* renamed from: a, reason: collision with root package name */
    public final Object f29445a;

    /* renamed from: b, reason: collision with root package name */
    public final j f29446b;

    /* renamed from: c, reason: collision with root package name */
    public final z9.l f29447c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f29448d;

    /* renamed from: e, reason: collision with root package name */
    public final Throwable f29449e;

    public w(Object obj, j jVar, z9.l lVar, Object obj2, Throwable th) {
        this.f29445a = obj;
        this.f29446b = jVar;
        this.f29447c = lVar;
        this.f29448d = obj2;
        this.f29449e = th;
    }

    public static /* synthetic */ w b(w wVar, Object obj, j jVar, z9.l lVar, Object obj2, Throwable th, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            obj = wVar.f29445a;
        }
        if ((i10 & 2) != 0) {
            jVar = wVar.f29446b;
        }
        j jVar2 = jVar;
        if ((i10 & 4) != 0) {
            lVar = wVar.f29447c;
        }
        z9.l lVar2 = lVar;
        if ((i10 & 8) != 0) {
            obj2 = wVar.f29448d;
        }
        Object obj4 = obj2;
        if ((i10 & 16) != 0) {
            th = wVar.f29449e;
        }
        return wVar.a(obj, jVar2, lVar2, obj4, th);
    }

    public final w a(Object obj, j jVar, z9.l lVar, Object obj2, Throwable th) {
        return new w(obj, jVar, lVar, obj2, th);
    }

    public final boolean c() {
        return this.f29449e != null;
    }

    public final void d(m mVar, Throwable th) {
        j jVar = this.f29446b;
        if (jVar != null) {
            mVar.j(jVar, th);
        }
        z9.l lVar = this.f29447c;
        if (lVar != null) {
            mVar.l(lVar, th);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return aa.k.a(this.f29445a, wVar.f29445a) && aa.k.a(this.f29446b, wVar.f29446b) && aa.k.a(this.f29447c, wVar.f29447c) && aa.k.a(this.f29448d, wVar.f29448d) && aa.k.a(this.f29449e, wVar.f29449e);
    }

    public int hashCode() {
        Object obj = this.f29445a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        j jVar = this.f29446b;
        int hashCode2 = (hashCode + (jVar == null ? 0 : jVar.hashCode())) * 31;
        z9.l lVar = this.f29447c;
        int hashCode3 = (hashCode2 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        Object obj2 = this.f29448d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f29449e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f29445a + ", cancelHandler=" + this.f29446b + ", onCancellation=" + this.f29447c + ", idempotentResume=" + this.f29448d + ", cancelCause=" + this.f29449e + PolyshapeWriter.KEY_ARG_END;
    }

    public /* synthetic */ w(Object obj, j jVar, z9.l lVar, Object obj2, Throwable th, int i10, aa.g gVar) {
        this(obj, (i10 & 2) != 0 ? null : jVar, (i10 & 4) != 0 ? null : lVar, (i10 & 8) != 0 ? null : obj2, (i10 & 16) != 0 ? null : th);
    }
}
