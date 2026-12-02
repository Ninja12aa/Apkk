package io.flutter.plugins.googlemaps;

import android.content.Context;
import b4.C0737c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugins.googlemaps.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1071e extends d4.i {

    /* renamed from: t, reason: collision with root package name */
    public final C1073f f8106t;

    public C1071e(Context context, io.sentry.internal.debugmeta.b bVar, C0737c c0737c, C1073f c1073f) {
        super(context, bVar, c0737c);
        this.f8106t = c1073f;
    }

    @Override // d4.i
    public final void d(C1093u c1093u, W2.o oVar) {
        W2.o oVar2 = c1093u.f8269a;
        oVar.f4879f0 = oVar2.f4879f0;
        float f2 = oVar2.f4871X;
        float f6 = oVar2.f4872Y;
        oVar.f4871X = f2;
        oVar.f4872Y = f6;
        oVar.f4873Z = oVar2.f4873Z;
        oVar.f4875b0 = oVar2.f4875b0;
        oVar.f4870Q = oVar2.f4870Q;
        float f7 = oVar2.f4877d0;
        float f8 = oVar2.f4878e0;
        oVar.f4877d0 = f7;
        oVar.f4878e0 = f8;
        oVar.f4868L = oVar2.f4868L;
        oVar.f4869M = oVar2.f4869M;
        oVar.b(oVar2.f4867H);
        oVar.f4876c0 = oVar2.f4876c0;
        oVar.f4874a0 = oVar2.f4874a0;
        oVar.f4880g0 = oVar2.f4880g0;
    }

    @Override // d4.i
    public final void e(C1093u c1093u, W2.n nVar) {
        C1081j c1081j = this.f8106t.f8117Z;
        if (c1081j != null) {
            C1096x c1096x = c1081j.f8188l0;
            c1096x.getClass();
            if (c1096x.f8296a.get(c1093u.f8271c) == c1093u) {
                String str = c1093u.f8271c;
                c1096x.f8297b.put(str, new C1094v(nVar, c1093u.f8272d));
                c1096x.f8298c.put(nVar.a(), str);
            }
        }
    }
}
