package U3;

import S3.D;
import a4.C0673b;
import a4.C0675d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends D {

    /* renamed from: a, reason: collision with root package name */
    public D f4444a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f4445b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f4446c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S3.l f4447d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Z3.a f4448e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f4449f;

    public h(i iVar, boolean z3, boolean z4, S3.l lVar, Z3.a aVar) {
        this.f4449f = iVar;
        this.f4445b = z3;
        this.f4446c = z4;
        this.f4447d = lVar;
        this.f4448e = aVar;
    }

    @Override // S3.D
    public final Object a(C0673b c0673b) {
        if (this.f4445b) {
            c0673b.m();
            return null;
        }
        D d6 = this.f4444a;
        if (d6 == null) {
            d6 = this.f4447d.d(this.f4449f, this.f4448e);
            this.f4444a = d6;
        }
        return d6.a(c0673b);
    }

    @Override // S3.D
    public final void b(C0675d c0675d, Object obj) {
        if (this.f4446c) {
            c0675d.q();
            return;
        }
        D d6 = this.f4444a;
        if (d6 == null) {
            d6 = this.f4447d.d(this.f4449f, this.f4448e);
            this.f4444a = d6;
        }
        d6.b(c0675d, obj);
    }
}
