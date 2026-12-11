package z3;

import x3.InterfaceC1883b;

/* renamed from: z3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1901c implements c3.k, c3.g {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ k f12709S;

    public /* synthetic */ C1901c(k kVar) {
        this.f12709S = kVar;
    }

    @Override // c3.g
    public void onInfoWindowClick(e3.o oVar) {
        x3.h hVar;
        x3.h hVar2;
        C1904f c1904f;
        k kVar = this.f12709S;
        hVar = kVar.mItemInfoWindowClickListener;
        if (hVar != null) {
            hVar2 = kVar.mItemInfoWindowClickListener;
            c1904f = kVar.mMarkerCache;
            hVar2.onClusterItemInfoWindowClick((InterfaceC1883b) c1904f.f12722b.get(oVar));
        }
    }

    @Override // c3.k
    public boolean onMarkerClick(e3.o oVar) {
        x3.g gVar;
        x3.g gVar2;
        C1904f c1904f;
        k kVar = this.f12709S;
        gVar = kVar.mItemClickListener;
        if (gVar == null) {
            return false;
        }
        gVar2 = kVar.mItemClickListener;
        c1904f = kVar.mMarkerCache;
        return gVar2.onClusterItemClick((InterfaceC1883b) c1904f.f12722b.get(oVar));
    }
}
