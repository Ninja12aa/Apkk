package V3;

import S3.E;
import a4.C0673b;
import a4.C0675d;
import com.dexterous.flutterlocalnotifications.models.ScheduleMode;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class x extends v {

    /* renamed from: a, reason: collision with root package name */
    public final r1.b f4652a;

    /* renamed from: b, reason: collision with root package name */
    public final S3.l f4653b;

    /* renamed from: c, reason: collision with root package name */
    public final Z3.a f4654c;

    /* renamed from: d, reason: collision with root package name */
    public final E f4655d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f4656e;

    /* renamed from: f, reason: collision with root package name */
    public volatile S3.D f4657f;

    public x(r1.b bVar, S3.l lVar, Z3.a aVar, w wVar, boolean z3) {
        this.f4652a = bVar;
        this.f4653b = lVar;
        this.f4654c = aVar;
        this.f4655d = wVar;
        this.f4656e = z3;
    }

    @Override // S3.D
    public final Object a(C0673b c0673b) {
        if (this.f4652a == null) {
            S3.D d6 = this.f4657f;
            if (d6 == null) {
                d6 = this.f4653b.d(this.f4655d, this.f4654c);
                this.f4657f = d6;
            }
            return d6.a(c0673b);
        }
        S3.n h6 = U3.d.h(c0673b);
        if (this.f4656e) {
            h6.getClass();
            if (h6 instanceof S3.p) {
                return null;
            }
        }
        try {
            return ScheduleMode.valueOf(h6.f());
        } catch (Exception unused) {
            if (h6.d()) {
                return ScheduleMode.exactAllowWhileIdle;
            }
            return ScheduleMode.exact;
        }
    }

    @Override // S3.D
    public final void b(C0675d c0675d, Object obj) {
        S3.D d6 = this.f4657f;
        if (d6 == null) {
            d6 = this.f4653b.d(this.f4655d, this.f4654c);
            this.f4657f = d6;
        }
        d6.b(c0675d, obj);
    }

    @Override // V3.v
    public final S3.D c() {
        S3.D d6 = this.f4657f;
        if (d6 != null) {
            return d6;
        }
        S3.D d7 = this.f4653b.d(this.f4655d, this.f4654c);
        this.f4657f = d7;
        return d7;
    }
}
