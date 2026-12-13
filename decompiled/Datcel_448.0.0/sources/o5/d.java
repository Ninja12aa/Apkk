package o5;

import r2.AbstractC1192f;

/* loaded from: classes.dex */
public final class d extends AbstractC1192f {

    /* renamed from: a, reason: collision with root package name */
    public boolean f14665a = false;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f14666b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f14667c;

    public d(f fVar, e eVar) {
        this.f14667c = fVar;
        this.f14666b = eVar;
    }

    @Override // r2.AbstractC1192f
    public final void v(Object obj, Object obj2) {
        c cVar = (c) obj;
        s sVar = (s) obj2;
        boolean z8 = this.f14665a;
        e eVar = this.f14666b;
        if (!z8) {
            c cVar2 = c.f14662d;
            if (cVar.compareTo(cVar2) > 0) {
                this.f14665a = true;
                eVar.y(cVar2, this.f14667c.g());
            }
        }
        eVar.y(cVar, sVar);
    }
}
