package V3;

import S3.E;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class z implements E {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ Class f4661H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Class f4662L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ S3.D f4663M;

    public z(Class cls, Class cls2, S3.D d6) {
        this.f4661H = cls;
        this.f4662L = cls2;
        this.f4663M = d6;
    }

    @Override // S3.E
    public final S3.D create(S3.l lVar, Z3.a aVar) {
        Class cls = aVar.f5347a;
        if (cls != this.f4661H && cls != this.f4662L) {
            return null;
        }
        return this.f4663M;
    }

    public final String toString() {
        return "Factory[type=" + this.f4662L.getName() + "+" + this.f4661H.getName() + ",adapter=" + this.f4663M + "]";
    }
}
