package l5;

import g5.C0764g;
import o5.m;

/* renamed from: l5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0978a {

    /* renamed from: a, reason: collision with root package name */
    public final m f14161a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f14162b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f14163c;

    public C0978a(m mVar, boolean z8, boolean z9) {
        this.f14161a = mVar;
        this.f14162b = z8;
        this.f14163c = z9;
    }

    public final boolean a(o5.c cVar) {
        return (this.f14162b && !this.f14163c) || this.f14161a.f14685a.h(cVar);
    }

    public final boolean b(C0764g c0764g) {
        return c0764g.isEmpty() ? this.f14162b && !this.f14163c : a(c0764g.z());
    }
}
