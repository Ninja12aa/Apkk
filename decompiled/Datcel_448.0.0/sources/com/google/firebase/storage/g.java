package com.google.firebase.storage;

import java.util.HashMap;
import java.util.concurrent.Executor;
import o4.AbstractC1032b;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f11017a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Q4.i f11018b;

    /* renamed from: c, reason: collision with root package name */
    public final B5.b f11019c;

    /* renamed from: d, reason: collision with root package name */
    public final B5.b f11020d;

    public g(Q4.i iVar, B5.b bVar, B5.b bVar2, Executor executor, Executor executor2) {
        this.f11018b = iVar;
        this.f11019c = bVar;
        this.f11020d = bVar2;
        AbstractC1032b.f14624b = new a5.j(executor, 5);
        AbstractC1032b.f14626d = new a5.j(executor, 3);
        AbstractC1032b.f14625c = new a5.j(executor, 2);
        AbstractC1032b.f14627e = new a5.k(executor);
        AbstractC1032b.f14628f = executor2;
    }
}
