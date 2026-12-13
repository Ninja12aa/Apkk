package e5;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class j implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Long f11596a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f11597b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f11598c;

    public j(s sVar, Long l, o oVar) {
        this.f11598c = sVar;
        this.f11596a = l;
        this.f11597b = oVar;
    }

    @Override // e5.l
    public final void a(Map map) {
        s sVar = this.f11598c;
        ConcurrentHashMap concurrentHashMap = sVar.f11644o;
        Long l = this.f11596a;
        o oVar = (o) concurrentHashMap.get(l);
        o oVar2 = this.f11597b;
        if (oVar == oVar2) {
            sVar.f11644o.remove(l);
            oVar2.f11612b.a(map);
            return;
        }
        s3.k kVar = sVar.f11654y;
        if (kVar.N()) {
            kVar.t("Ignoring on complete for get " + l + " because it was removed already.", null, new Object[0]);
        }
    }
}
