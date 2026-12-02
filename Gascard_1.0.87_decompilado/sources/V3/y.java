package V3;

import S3.E;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class y implements E {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f4658H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f4659L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ S3.D f4660M;

    public /* synthetic */ y(Object obj, S3.D d6, int i6) {
        this.f4658H = i6;
        this.f4659L = obj;
        this.f4660M = d6;
    }

    @Override // S3.E
    public final S3.D create(S3.l lVar, Z3.a aVar) {
        switch (this.f4658H) {
            case 0:
                if (aVar.f5347a == ((Class) this.f4659L)) {
                    return this.f4660M;
                }
                return null;
            case 1:
                Class<?> cls = aVar.f5347a;
                if (!((Class) this.f4659L).isAssignableFrom(cls)) {
                    return null;
                }
                return new C0624b(this, cls);
            default:
                if (aVar.equals((Z3.a) this.f4659L)) {
                    return this.f4660M;
                }
                return null;
        }
    }

    public String toString() {
        switch (this.f4658H) {
            case 0:
                return "Factory[type=" + ((Class) this.f4659L).getName() + ",adapter=" + this.f4660M + "]";
            case 1:
                return "Factory[typeHierarchy=" + ((Class) this.f4659L).getName() + ",adapter=" + this.f4660M + "]";
            default:
                return super.toString();
        }
    }
}
