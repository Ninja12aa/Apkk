package g5;

import j5.AbstractC0876n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class y implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f12273a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0764g f12274b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o5.s f12275c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f12276d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o5.s f12277e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f12278f;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ E f12279t;

    public y(E e9, boolean z8, C0764g c0764g, o5.s sVar, long j9, o5.s sVar2, boolean z9) {
        this.f12279t = e9;
        this.f12273a = z8;
        this.f12274b = c0764g;
        this.f12275c = sVar;
        this.f12276d = j9;
        this.f12277e = sVar2;
        this.f12278f = z9;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        boolean z8 = this.f12273a;
        C0764g c0764g = this.f12274b;
        E e9 = this.f12279t;
        if (z8) {
            e9.f12143g.m(c0764g, this.f12275c, this.f12276d);
        }
        M m = e9.f12138b;
        long j9 = this.f12276d;
        Long valueOf = Long.valueOf(j9);
        m.getClass();
        AbstractC0876n.c(j9 > ((Long) m.f12163c).longValue());
        ArrayList arrayList = (ArrayList) m.f12162b;
        C0764g c0764g2 = this.f12274b;
        o5.s sVar = this.f12277e;
        boolean z9 = this.f12278f;
        arrayList.add(new H(j9, c0764g2, sVar, z9));
        if (z9) {
            m.f12161a = ((C0759b) m.f12161a).i(c0764g2, sVar);
        }
        m.f12163c = valueOf;
        return !this.f12278f ? Collections.EMPTY_LIST : E.a(e9, new h5.e(h5.d.f12345d, c0764g, this.f12277e));
    }
}
