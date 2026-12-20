package com.genexus.android.controls.maps.google;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import i4.x;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
class k extends x {
    protected k(h4.b bVar) {
        super(bVar);
    }

    public static LatLng t(String str) {
        i4.d v10 = x3.c.v(str);
        if (v10 != null) {
            return new LatLng(v10.b(), v10.a());
        }
        return null;
    }

    @Override // i4.x
    protected List p(List list) {
        return i.d(list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // i4.x
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public j l(i iVar, i iVar2) {
        return new j(new LatLngBounds(iVar.c(), iVar2.c()));
    }

    @Override // i4.x
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public j m(List list) {
        LatLngBounds.Builder builder = LatLngBounds.builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            builder.include(((i) it.next()).c());
        }
        return new j(builder.build());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // i4.x
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public i n(double d10, double d11) {
        return new i(d10, d11);
    }
}
