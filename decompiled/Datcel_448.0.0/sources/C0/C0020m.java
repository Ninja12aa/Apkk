package C0;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import w0.InterfaceC1408g;
import y0.AbstractC1506a;

/* renamed from: C0.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0020m implements x0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f947a;

    /* renamed from: b, reason: collision with root package name */
    public final K0.b f948b;

    public C0020m(Context context) {
        this.f947a = context;
        this.f948b = new K0.b(context);
    }

    @Override // C0.x0
    public final t0[] a(Handler handler, I i9, I i10, I i11, I i12) {
        ArrayList arrayList = new ArrayList();
        Context context = this.f947a;
        Y0.i iVar = new Y0.i(context);
        K0.b bVar = this.f948b;
        iVar.f7682c = bVar;
        iVar.f7683d = 5000L;
        iVar.f7684e = handler;
        iVar.f7685f = i9;
        iVar.f7686g = 50;
        AbstractC1506a.i(!iVar.f7681b);
        Handler handler2 = iVar.f7684e;
        AbstractC1506a.i((handler2 == null && iVar.f7685f == null) || !(handler2 == null || iVar.f7685f == null));
        iVar.f7681b = true;
        arrayList.add(new Y0.l(iVar));
        E0.s sVar = new E0.s(context);
        AbstractC1506a.i(!sVar.f1985a);
        sVar.f1985a = true;
        if (((p2.b) sVar.f1988d) == null) {
            sVar.f1988d = new p2.b(new InterfaceC1408g[0]);
        }
        if (((A0.l) sVar.f1991g) == null) {
            sVar.f1991g = new A0.l(context, 7);
        }
        arrayList.add(new E0.C(this.f947a, bVar, handler, i10, new E0.A(sVar)));
        arrayList.add(new U0.f(i11, handler.getLooper()));
        Looper looper = handler.getLooper();
        arrayList.add(new M0.b(i12, looper));
        arrayList.add(new M0.b(i12, looper));
        arrayList.add(new Z0.a());
        arrayList.add(new K0.h(new K0.b(context)));
        return (t0[]) arrayList.toArray(new t0[0]);
    }

    @Override // C0.x0
    public final void b(t0 t0Var) {
        t0Var.getClass();
    }
}
