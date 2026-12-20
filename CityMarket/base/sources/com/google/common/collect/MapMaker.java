package com.google.common.collect;

import com.google.common.base.C2365b;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class MapMaker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f20710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MapMakerInternalMap.Strength f20711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.common.base.e.a f20712c;

    public enum Dummy {
        VALUE
    }

    public static MapMakerInternalMap.Strength b() {
        return (MapMakerInternalMap.Strength) com.google.common.base.k.a(null, MapMakerInternalMap.Strength.STRONG);
    }

    public final MapMakerInternalMap.Strength a() {
        return (MapMakerInternalMap.Strength) com.google.common.base.k.a(this.f20711b, MapMakerInternalMap.Strength.STRONG);
    }

    public final void c() {
        if (this.f20710a) {
            MapMakerInternalMap.b(this);
        } else {
            new ConcurrentHashMap(16, 0.75f, 4);
        }
    }

    public final void d() {
        MapMakerInternalMap.Strength strength = MapMakerInternalMap.Strength.WEAK;
        MapMakerInternalMap.Strength strength2 = this.f20711b;
        com.google.common.base.o.l(strength2, strength2 == null, "Key strength was already set to %s");
        strength.getClass();
        this.f20711b = strength;
        if (strength != MapMakerInternalMap.Strength.STRONG) {
            this.f20710a = true;
        }
    }

    public final String toString() {
        com.google.common.base.k.b bVar = new com.google.common.base.k.b(MapMaker.class.getSimpleName());
        MapMakerInternalMap.Strength strength = this.f20711b;
        if (strength != null) {
            String strA = C2365b.a(strength.toString());
            com.google.common.base.k.b.C0233b c0233b = new com.google.common.base.k.b.C0233b();
            bVar.f20531c.f20534c = c0233b;
            bVar.f20531c = c0233b;
            c0233b.f20533b = strA;
            c0233b.f20532a = "keyStrength";
        }
        if (this.f20712c != null) {
            com.google.common.base.k.b.C0233b c0233b2 = new com.google.common.base.k.b.C0233b();
            bVar.f20531c.f20534c = c0233b2;
            bVar.f20531c = c0233b2;
            c0233b2.f20533b = "keyEquivalence";
        }
        return bVar.toString();
    }
}
