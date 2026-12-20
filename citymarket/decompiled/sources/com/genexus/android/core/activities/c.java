package com.genexus.android.core.activities;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
class c {

    /* renamed from: a, reason: collision with root package name */
    private final LinkedHashMap f6596a = new LinkedHashMap();

    public d4.h a(z2.a aVar, z2.b bVar, b bVar2, s4.j jVar) {
        d4.h hVar = (d4.h) this.f6596a.get(aVar);
        if (hVar != null) {
            this.f6596a.remove(aVar);
            if (hVar.getDefinition() != bVar.f36699b) {
                return null;
            }
            hVar.d(bVar2, jVar);
        }
        return hVar;
    }

    public void b(Map map) {
        for (d4.h hVar : map.values()) {
            hVar.f();
            this.f6596a.put(hVar.getId(), hVar);
        }
    }
}
