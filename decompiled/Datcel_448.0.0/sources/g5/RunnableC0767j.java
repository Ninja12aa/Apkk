package g5;

import C0.B0;
import a7.C0363a;
import android.content.Context;
import c5.C0535d;
import c5.C0537f;
import c5.C0539h;
import i5.C0814a;
import j5.C0864b;
import j5.C0874l;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import r2.AbstractC1198l;
import u7.AbstractC1330t;

/* renamed from: g5.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0767j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12207a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0771n f12208b;

    public /* synthetic */ RunnableC0767j(C0771n c0771n, int i9) {
        this.f12207a = i9;
        this.f12208b = c0771n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i5.b b02;
        switch (this.f12207a) {
            case 0:
                C0771n c0771n = this.f12208b;
                o oVar = c0771n.f12227a;
                I0.f fVar = new I0.f(oVar.f12241a, oVar.f12243c, oVar.f12242b);
                C0762e c0762e = c0771n.f12234h;
                s3.k c3 = c0762e.c();
                L0.w wVar = c0762e.f12178a;
                C0535d c0535d = c0762e.f12180c;
                p2.b bVar = c0762e.f12182e;
                if (bVar == null) {
                    throw new RuntimeException("Custom run loops are not supported!");
                }
                C0864b c0864b = (C0864b) bVar.f14912b;
                D0.b bVar2 = new D0.b(12, c0535d, c0864b);
                C0535d c0535d2 = c0762e.f12181d;
                if (bVar == null) {
                    throw new RuntimeException("Custom run loops are not supported!");
                }
                D0.b bVar3 = new D0.b(12, c0535d2, c0864b);
                if (bVar == null) {
                    throw new RuntimeException("Custom run loops are not supported!");
                }
                boolean z8 = c0762e.f12186i;
                String str = c0762e.f12184g;
                Q4.i iVar = c0762e.f12188k;
                iVar.b();
                L1.a aVar = new L1.a(wVar, bVar2, bVar3, c0864b, z8, str, iVar.f5450c.f5459b, ((Context) c0762e.c().f16021b).getApplicationContext().getDir("sslcache", 0).getAbsolutePath());
                c3.getClass();
                e5.s sVar = new e5.s(aVar, fVar, c0771n);
                ((Q4.i) c3.f16023d).a(new C0537f(sVar));
                c0771n.f12229c = sVar;
                c0762e.f12180c.a((C0864b) c0762e.f12182e.f14912b, new C0768k(c0771n));
                c0762e.f12181d.a((C0864b) c0762e.f12182e.f14912b, new C0363a(c0771n, 10));
                c0771n.f12229c.p();
                String str2 = oVar.f12241a;
                if (c0762e.f12186i) {
                    s3.k kVar = c0762e.m;
                    kVar.getClass();
                    String str3 = c0762e.f12183f;
                    String d4 = AbstractC1330t.d(str2, "_", str3);
                    HashSet hashSet = (HashSet) kVar.f16022c;
                    if (hashSet.contains(d4)) {
                        throw new b5.d(B2.v.k("SessionPersistenceKey '", str3, "' has already been used."));
                    }
                    hashSet.add(d4);
                    C0539h c0539h = new C0539h((Context) kVar.f16021b, c0762e, d4);
                    long j9 = c0762e.f12187j;
                    a1.u uVar = new a1.u();
                    uVar.f8384a = j9;
                    b02 = new C0814a(c0762e, c0539h, uVar);
                } else {
                    b02 = new B0(3);
                }
                C0363a c0363a = new C0363a(11, false);
                c0363a.f8461b = o5.k.f14683e;
                c0771n.f12230d = c0363a;
                c0771n.f12231e = new s();
                Object obj = null;
                c0771n.f12232f = new p2.b(obj, obj, new C0874l(), 27);
                c0771n.m = new E(c0762e, new B0(3), new androidx.lifecycle.G(c0771n, 10));
                c0771n.f12238n = new E(c0762e, b02, new C0768k(c0771n));
                List<H> k2 = b02.k();
                HashMap f9 = AbstractC1198l.f(c0771n.f12228b);
                long j10 = Long.MIN_VALUE;
                for (H h9 : k2) {
                    b5.m mVar = new b5.m(17, c0771n, h9);
                    long j11 = h9.f12147a;
                    if (j10 >= j11) {
                        throw new IllegalStateException("Write ids were not in order.");
                    }
                    c0771n.l = 1 + j11;
                    boolean c9 = h9.c();
                    s3.k kVar2 = c0771n.f12235i;
                    long j12 = h9.f12147a;
                    C0764g c0764g = h9.f12148b;
                    if (c9) {
                        if (kVar2.N()) {
                            kVar2.t("Restoring overwrite with id " + j12, null, new Object[0]);
                        }
                        c0771n.f12229c.e("p", c0764g.i(), h9.b().s(true), null, mVar);
                        c0771n.f12238n.h(h9.f12148b, h9.b(), AbstractC1198l.y(h9.b(), new K(c0771n.f12238n, c0764g), f9), h9.f12147a, true, false);
                    } else {
                        if (kVar2.N()) {
                            kVar2.t("Restoring merge with id " + j12, null, new Object[0]);
                        }
                        c0771n.f12229c.e("m", c0764g.i(), h9.a().B(), null, mVar);
                        C0759b x8 = AbstractC1198l.x(h9.a(), c0771n.f12238n, c0764g, f9);
                        E e9 = c0771n.f12238n;
                        C0759b a2 = h9.a();
                        e9.getClass();
                    }
                    j10 = j11;
                }
                o5.c cVar = AbstractC0760c.f12173c;
                Boolean bool = Boolean.FALSE;
                c0771n.t(cVar, bool);
                c0771n.t(AbstractC0760c.f12174d, bool);
                return;
            case 1:
                this.f12208b.f12229c.c("repo_interrupt");
                return;
            default:
                this.f12208b.f12229c.h("repo_interrupt");
                return;
        }
    }
}
