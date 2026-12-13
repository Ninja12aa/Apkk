package com.google.android.gms.common.internal;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.android.gms.common.internal.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0573h {

    /* renamed from: a, reason: collision with root package name */
    public final Set f10148a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f10149b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f10150c;

    /* renamed from: d, reason: collision with root package name */
    public final String f10151d;

    /* renamed from: e, reason: collision with root package name */
    public final String f10152e;

    /* renamed from: f, reason: collision with root package name */
    public final L3.a f10153f;

    /* renamed from: g, reason: collision with root package name */
    public Integer f10154g;

    public C0573h(Set set, String str, String str2) {
        L3.a aVar = L3.a.f4326a;
        Set unmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f10148a = unmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.f10150c = map;
        this.f10151d = str;
        this.f10152e = str2;
        this.f10153f = aVar;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        this.f10149b = Collections.unmodifiableSet(hashSet);
    }
}
