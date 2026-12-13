package g5;

import a7.C0363a;
import java.util.HashMap;
import r2.AbstractC1198l;

/* loaded from: classes.dex */
public final class q extends o5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s8.k f12246a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap f12247b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0363a f12248c;

    public q(s8.k kVar, HashMap hashMap, C0363a c0363a) {
        this.f12246a = kVar;
        this.f12247b = hashMap;
        this.f12248c = c0363a;
    }

    @Override // o5.e
    public final void y(o5.c cVar, o5.s sVar) {
        o5.s y8 = AbstractC1198l.y(sVar, this.f12246a.j(cVar), this.f12247b);
        if (y8 != sVar) {
            C0764g c0764g = new C0764g(cVar.f14664a);
            C0363a c0363a = this.f12248c;
            c0363a.f8461b = ((o5.s) c0363a.f8461b).f(c0764g, y8);
        }
    }
}
