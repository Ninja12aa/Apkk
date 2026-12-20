package com.google.common.collect;

/* JADX INFO: compiled from: Interners.java */
/* JADX INFO: loaded from: classes.dex */
public final class A<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MapMakerInternalMap<E, MapMaker.Dummy, ?, ?> f20692a;

    private A(MapMaker mapMaker) {
        com.google.common.base.e.a aVar = com.google.common.base.e.a.f20523a;
        com.google.common.base.e.a aVar2 = mapMaker.f20712c;
        com.google.common.base.o.l(aVar2, aVar2 == null, "key equivalence was already set to %s");
        aVar.getClass();
        mapMaker.f20712c = aVar;
        mapMaker.f20710a = true;
        this.f20692a = MapMakerInternalMap.c(mapMaker);
    }

    public final Object a(String str) {
        MapMakerInternalMap<E, MapMaker.Dummy, ?, ?> mapMakerInternalMap;
        MapMakerInternalMap.h hVarD;
        Object key;
        do {
            mapMakerInternalMap = this.f20692a;
            if (str == null) {
                mapMakerInternalMap.getClass();
                hVarD = null;
            } else {
                int iD = mapMakerInternalMap.d(str);
                hVarD = mapMakerInternalMap.e(iD).d(iD, str);
            }
            if (hVarD != null && (key = hVarD.getKey()) != null) {
                return key;
            }
        } while (mapMakerInternalMap.putIfAbsent(str, MapMaker.Dummy.VALUE) != null);
        return str;
    }
}
