package m6;

import V5.i;
import V5.o;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Z5.b f14256a;

    /* renamed from: b, reason: collision with root package name */
    public final o f14257b;

    /* renamed from: c, reason: collision with root package name */
    public final o f14258c;

    /* renamed from: d, reason: collision with root package name */
    public final o f14259d;

    /* renamed from: e, reason: collision with root package name */
    public final o f14260e;

    /* renamed from: f, reason: collision with root package name */
    public final int f14261f;

    /* renamed from: g, reason: collision with root package name */
    public final int f14262g;

    /* renamed from: h, reason: collision with root package name */
    public final int f14263h;

    /* renamed from: i, reason: collision with root package name */
    public final int f14264i;

    public b(Z5.b bVar, o oVar, o oVar2, o oVar3, o oVar4) {
        boolean z8 = oVar == null || oVar2 == null;
        boolean z9 = oVar3 == null || oVar4 == null;
        if (z8 && z9) {
            throw i.f7080c;
        }
        if (z8) {
            oVar = new o(0.0f, oVar3.f7105b);
            oVar2 = new o(0.0f, oVar4.f7105b);
        } else if (z9) {
            int i9 = bVar.f8177a;
            oVar3 = new o(i9 - 1, oVar.f7105b);
            oVar4 = new o(i9 - 1, oVar2.f7105b);
        }
        this.f14256a = bVar;
        this.f14257b = oVar;
        this.f14258c = oVar2;
        this.f14259d = oVar3;
        this.f14260e = oVar4;
        this.f14261f = (int) Math.min(oVar.f7104a, oVar2.f7104a);
        this.f14262g = (int) Math.max(oVar3.f7104a, oVar4.f7104a);
        this.f14263h = (int) Math.min(oVar.f7105b, oVar3.f7105b);
        this.f14264i = (int) Math.max(oVar2.f7105b, oVar4.f7105b);
    }

    public b(b bVar) {
        this.f14256a = bVar.f14256a;
        this.f14257b = bVar.f14257b;
        this.f14258c = bVar.f14258c;
        this.f14259d = bVar.f14259d;
        this.f14260e = bVar.f14260e;
        this.f14261f = bVar.f14261f;
        this.f14262g = bVar.f14262g;
        this.f14263h = bVar.f14263h;
        this.f14264i = bVar.f14264i;
    }
}
