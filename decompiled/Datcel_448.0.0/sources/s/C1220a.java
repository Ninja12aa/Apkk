package s;

import java.util.HashMap;

/* renamed from: s.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1220a extends C1225f {

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f15828e = new HashMap();

    @Override // s.C1225f
    public final C1222c i(Object obj) {
        return (C1222c) this.f15828e.get(obj);
    }

    @Override // s.C1225f
    public final Object k(Object obj) {
        Object k2 = super.k(obj);
        this.f15828e.remove(obj);
        return k2;
    }
}
