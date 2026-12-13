package g5;

import N1.AbstractC0161w;
import j5.C0869g;
import java.util.ArrayList;
import r2.AbstractC1192f;

/* loaded from: classes.dex */
public final class x extends AbstractC1192f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o5.s f12268a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b5.m f12269b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC0161w f12270c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f12271d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ E f12272e;

    public x(E e9, o5.s sVar, b5.m mVar, AbstractC0161w abstractC0161w, ArrayList arrayList) {
        this.f12272e = e9;
        this.f12268a = sVar;
        this.f12269b = mVar;
        this.f12270c = abstractC0161w;
        this.f12271d = arrayList;
    }

    @Override // r2.AbstractC1192f
    public final void v(Object obj, Object obj2) {
        o5.c cVar = (o5.c) obj;
        C0869g c0869g = (C0869g) obj2;
        o5.s sVar = this.f12268a;
        o5.s r9 = sVar != null ? sVar.r(cVar) : null;
        b5.m mVar = new b5.m(18, (Object) ((C0764g) this.f12269b.f9452c).v(cVar), r1.f9451b, false);
        AbstractC0161w p9 = this.f12270c.p(cVar);
        if (p9 != null) {
            this.f12271d.addAll(this.f12272e.e(p9, c0869g, r9, mVar));
        }
    }
}
