package D2;

import B.B0;
import B.C0009c0;
import E2.A;
import E2.B;
import E2.C0120a;
import E2.C0123d;
import E2.v;
import E2.w;
import E2.x;
import F2.C;
import android.content.Context;
import android.os.Looper;
import h0.C1435f;
import java.util.Collections;
import java.util.Set;
import k3.C1498k;
import k3.C1504q;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public final Context f1200a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1201b;

    /* renamed from: c, reason: collision with root package name */
    public final J3.c f1202c;

    /* renamed from: d, reason: collision with root package name */
    public final C0009c0 f1203d;

    /* renamed from: e, reason: collision with root package name */
    public final b f1204e;

    /* renamed from: f, reason: collision with root package name */
    public final C0120a f1205f;

    /* renamed from: g, reason: collision with root package name */
    public final Looper f1206g;

    /* renamed from: h, reason: collision with root package name */
    public final int f1207h;

    /* renamed from: i, reason: collision with root package name */
    public final E1.g f1208i;
    public final C0123d j;

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0090, code lost:
    
        if (r1 != null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a0, code lost:
    
        if (r2 != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d9, code lost:
    
        if (r1 == null) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public g(android.content.Context r6, android.app.Activity r7, B.C0009c0 r8, D2.b r9, D2.f r10) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D2.g.<init>(android.content.Context, android.app.Activity, B.c0, D2.b, D2.f):void");
    }

    public final B0 a() {
        B0 b02 = new B0(3, false);
        Set set = Collections.EMPTY_SET;
        if (((C1435f) b02.f63T) == null) {
            b02.f63T = new C1435f(0);
        }
        ((C1435f) b02.f63T).addAll(set);
        Context context = this.f1200a;
        b02.f64U = context.getClass().getName();
        b02.f65V = context.getPackageName();
        return b02;
    }

    public final C1504q b(C0009c0 c0009c0) {
        C.i((E2.g) ((C2.k) ((x) c0009c0.f192T).f1404U).f831b, "Listener has already been released.");
        C0009c0 c0009c02 = (C0009c0) c0009c0.f193U;
        C.i((E2.g) c0009c02.f192T, "Listener has already been released.");
        x xVar = (x) c0009c0.f192T;
        C0123d c0123d = this.j;
        c0123d.getClass();
        C1498k c1498k = new C1498k();
        c0123d.b(c1498k, xVar.f1403T, this);
        v vVar = new v(new A(new w(xVar, c0009c02), c1498k), c0123d.f1342i.get(), this);
        R2.f fVar = c0123d.f1346n;
        fVar.sendMessage(fVar.obtainMessage(8, vVar));
        return c1498k.f10495a;
    }

    public final C1504q c(E2.g gVar, int i5) {
        C.i(gVar, "Listener key cannot be null.");
        C0123d c0123d = this.j;
        c0123d.getClass();
        C1498k c1498k = new C1498k();
        c0123d.b(c1498k, i5, this);
        v vVar = new v(new A(gVar, c1498k), c0123d.f1342i.get(), this);
        R2.f fVar = c0123d.f1346n;
        fVar.sendMessage(fVar.obtainMessage(13, vVar));
        return c1498k.f10495a;
    }

    public final C1504q d(int i5, E2.j jVar) {
        C1498k c1498k = new C1498k();
        C0123d c0123d = this.j;
        c0123d.getClass();
        c0123d.b(c1498k, jVar.f1352c, this);
        v vVar = new v(new B(i5, jVar, c1498k, this.f1208i), c0123d.f1342i.get(), this);
        R2.f fVar = c0123d.f1346n;
        fVar.sendMessage(fVar.obtainMessage(4, vVar));
        return c1498k.f10495a;
    }
}
