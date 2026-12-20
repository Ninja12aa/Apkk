package n1;

import android.graphics.PointF;
import java.util.Collections;
import n1.a;

/* loaded from: classes.dex */
public class n extends a {

    /* renamed from: i, reason: collision with root package name */
    private final PointF f31501i;

    /* renamed from: j, reason: collision with root package name */
    private final PointF f31502j;

    /* renamed from: k, reason: collision with root package name */
    private final a f31503k;

    /* renamed from: l, reason: collision with root package name */
    private final a f31504l;

    /* renamed from: m, reason: collision with root package name */
    protected x1.c f31505m;

    /* renamed from: n, reason: collision with root package name */
    protected x1.c f31506n;

    public n(a aVar, a aVar2) {
        super(Collections.emptyList());
        this.f31501i = new PointF();
        this.f31502j = new PointF();
        this.f31503k = aVar;
        this.f31504l = aVar2;
        m(f());
    }

    @Override // n1.a
    public void m(float f10) {
        this.f31503k.m(f10);
        this.f31504l.m(f10);
        this.f31501i.set(((Float) this.f31503k.h()).floatValue(), ((Float) this.f31504l.h()).floatValue());
        for (int i10 = 0; i10 < this.f31463a.size(); i10++) {
            ((a.b) this.f31463a.get(i10)).a();
        }
    }

    @Override // n1.a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF h() {
        return i(null, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // n1.a
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF i(x1.a aVar, float f10) {
        Float f11;
        x1.a b10;
        x1.a b11;
        Float f12 = null;
        if (this.f31505m == null || (b11 = this.f31503k.b()) == null) {
            f11 = null;
        } else {
            float d10 = this.f31503k.d();
            Float f13 = b11.f35848h;
            x1.c cVar = this.f31505m;
            float f14 = b11.f35847g;
            f11 = (Float) cVar.b(f14, f13 == null ? f14 : f13.floatValue(), (Float) b11.f35842b, (Float) b11.f35843c, f10, f10, d10);
        }
        if (this.f31506n != null && (b10 = this.f31504l.b()) != null) {
            float d11 = this.f31504l.d();
            Float f15 = b10.f35848h;
            x1.c cVar2 = this.f31506n;
            float f16 = b10.f35847g;
            f12 = (Float) cVar2.b(f16, f15 == null ? f16 : f15.floatValue(), (Float) b10.f35842b, (Float) b10.f35843c, f10, f10, d11);
        }
        if (f11 == null) {
            this.f31502j.set(this.f31501i.x, 0.0f);
        } else {
            this.f31502j.set(f11.floatValue(), 0.0f);
        }
        PointF pointF = this.f31502j;
        pointF.set(pointF.x, f12 == null ? this.f31501i.y : f12.floatValue());
        return this.f31502j;
    }

    public void r(x1.c cVar) {
        x1.c cVar2 = this.f31505m;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.f31505m = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }

    public void s(x1.c cVar) {
        x1.c cVar2 = this.f31506n;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.f31506n = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }
}
