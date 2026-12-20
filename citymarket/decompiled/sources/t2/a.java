package t2;

import com.google.android.gms.maps.model.Marker;

/* loaded from: classes.dex */
public final class a extends z5.k {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(h4.b bVar) {
        super(bVar);
        aa.k.f(bVar, "definition");
    }

    @Override // z5.k
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public z5.n e(Marker marker) {
        aa.k.f(marker, "marker");
        return new com.genexus.android.controls.maps.google.p(marker);
    }
}
