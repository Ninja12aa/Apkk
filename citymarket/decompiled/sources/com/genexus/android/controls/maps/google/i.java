package com.genexus.android.controls.maps.google;

import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
class i implements i4.m {

    /* renamed from: a, reason: collision with root package name */
    private final LatLng f6491a;

    public i(double d10, double d11) {
        this(new LatLng(d10, d11));
    }

    static List d(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i4.d dVar = (i4.d) it.next();
            arrayList.add(new i(new LatLng(dVar.b(), dVar.a())));
        }
        return arrayList;
    }

    static List e(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((i) ((i4.m) it.next())).c());
        }
        return arrayList;
    }

    static List f(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(e((List) it.next()));
        }
        return arrayList;
    }

    @Override // i4.m
    public double a() {
        return this.f6491a.longitude;
    }

    @Override // i4.m
    public double b() {
        return this.f6491a.latitude;
    }

    LatLng c() {
        return this.f6491a;
    }

    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        if (obj instanceof i) {
            return this.f6491a.equals(((i) obj).f6491a);
        }
        return false;
    }

    public int hashCode() {
        return this.f6491a.hashCode();
    }

    public String toString() {
        return this.f6491a.toString();
    }

    public i(LatLng latLng) {
        this.f6491a = latLng;
    }
}
