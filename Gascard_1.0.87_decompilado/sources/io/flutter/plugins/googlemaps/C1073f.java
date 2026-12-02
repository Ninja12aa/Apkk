package io.flutter.plugins.googlemaps;

import android.content.Context;
import b4.C0737c;
import e4.C0925a;
import e4.C0926b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1073f implements U2.a {

    /* renamed from: H, reason: collision with root package name */
    public final Context f8111H;

    /* renamed from: L, reason: collision with root package name */
    public final HashMap f8112L = new HashMap();

    /* renamed from: M, reason: collision with root package name */
    public final V0.a f8113M;

    /* renamed from: Q, reason: collision with root package name */
    public C0926b f8114Q;

    /* renamed from: X, reason: collision with root package name */
    public io.sentry.internal.debugmeta.b f8115X;

    /* renamed from: Y, reason: collision with root package name */
    public C1081j f8116Y;

    /* renamed from: Z, reason: collision with root package name */
    public C1081j f8117Z;

    public C1073f(V0.a aVar, Context context) {
        this.f8111H = context;
        this.f8113M = aVar;
    }

    public final void a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((C1066b0) it.next()).f8097a;
            io.sentry.internal.debugmeta.b bVar = this.f8115X;
            C0926b c0926b = this.f8114Q;
            Context context = this.f8111H;
            C0737c c0737c = new C0737c(context, bVar, c0926b);
            C1071e c1071e = new C1071e(context, this.f8115X, c0737c, this);
            d4.i iVar = c0737c.f6255X;
            iVar.f7184p = null;
            iVar.f7185q = null;
            c0737c.f6253M.b();
            c0737c.f6252L.b();
            C0737c c0737c2 = c0737c.f6255X.f7172c;
            C0925a c0925a = c0737c2.f6252L;
            c0925a.f7358e = null;
            c0925a.f7356c = null;
            c0925a.f7357d = null;
            C0925a c0925a2 = c0737c2.f6253M;
            c0925a2.f7358e = null;
            c0925a2.f7356c = null;
            c0925a2.f7357d = null;
            c0737c.f6255X = c1071e;
            c1071e.c();
            d4.i iVar2 = c0737c.f6255X;
            iVar2.f7184p = c0737c.f6261d0;
            iVar2.getClass();
            c0737c.f6255X.getClass();
            d4.i iVar3 = c0737c.f6255X;
            iVar3.f7185q = c0737c.f6260c0;
            iVar3.getClass();
            c0737c.f6255X.getClass();
            c0737c.a();
            C1081j c1081j = this.f8116Y;
            c0737c.f6261d0 = this;
            d4.i iVar4 = c0737c.f6255X;
            iVar4.f7184p = this;
            c0737c.f6260c0 = c1081j;
            iVar4.f7185q = c1081j;
            this.f8112L.put(str, c0737c);
        }
    }

    @Override // U2.a
    public final void z() {
        Iterator it = this.f8112L.entrySet().iterator();
        while (it.hasNext()) {
            ((C0737c) ((Map.Entry) it.next()).getValue()).z();
        }
    }
}
