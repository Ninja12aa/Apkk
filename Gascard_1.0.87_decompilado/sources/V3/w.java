package V3;

import S3.E;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class w implements E {

    /* renamed from: H, reason: collision with root package name */
    public final Z3.a f4649H;

    /* renamed from: L, reason: collision with root package name */
    public final boolean f4650L;

    /* renamed from: M, reason: collision with root package name */
    public final r1.b f4651M;

    public w(r1.b bVar, Z3.a aVar, boolean z3) {
        this.f4651M = bVar;
        this.f4649H = aVar;
        this.f4650L = z3;
    }

    @Override // S3.E
    public final S3.D create(S3.l lVar, Z3.a aVar) {
        Z3.a aVar2 = this.f4649H;
        aVar2.getClass();
        if (!aVar2.equals(aVar) && (!this.f4650L || aVar2.f5348b != aVar.f5347a)) {
            return null;
        }
        return new x(this.f4651M, lVar, aVar, this, true);
    }
}
