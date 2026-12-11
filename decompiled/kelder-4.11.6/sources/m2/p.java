package m2;

import B.Y;
import com.google.android.gms.internal.measurement.C0981v7;
import j2.C1465a;
import j2.C1466b;
import j2.C1467c;
import j2.InterfaceC1469e;
import j2.InterfaceC1470f;
import java.util.HashMap;
import r2.C1694a;

/* loaded from: classes.dex */
public final class p implements InterfaceC1470f {

    /* renamed from: a, reason: collision with root package name */
    public final j f10912a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10913b;

    /* renamed from: c, reason: collision with root package name */
    public final C1467c f10914c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC1469e f10915d;

    /* renamed from: e, reason: collision with root package name */
    public final q f10916e;

    public p(j jVar, String str, C1467c c1467c, InterfaceC1469e interfaceC1469e, q qVar) {
        this.f10912a = jVar;
        this.f10913b = str;
        this.f10914c = c1467c;
        this.f10915d = interfaceC1469e;
        this.f10916e = qVar;
    }

    public final void a(C1465a c1465a, j2.h hVar) {
        j jVar = this.f10912a;
        String str = this.f10913b;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        InterfaceC1469e interfaceC1469e = this.f10915d;
        if (interfaceC1469e == null) {
            throw new NullPointerException("Null transformer");
        }
        C1467c c1467c = this.f10914c;
        q qVar = this.f10916e;
        j b2 = jVar.b(c1465a.f10262b);
        C0981v7 c0981v7 = new C0981v7();
        c0981v7.f7620f = new HashMap();
        c0981v7.f7618d = Long.valueOf(qVar.f10918a.a());
        c0981v7.f7619e = Long.valueOf(qVar.f10919b.a());
        c0981v7.f7615a = str;
        c0981v7.f7617c = new l(c1467c, (byte[]) interfaceC1469e.apply(c1465a.f10261a));
        c0981v7.f7616b = null;
        C1466b c1466b = c1465a.f10263c;
        if (c1466b != null) {
            c0981v7.f7621g = c1466b.f10264a;
        }
        i b4 = c0981v7.b();
        C1694a c1694a = (C1694a) qVar.f10920c;
        c1694a.getClass();
        c1694a.f11596b.execute(new Y(c1694a, b2, hVar, b4, 12));
    }
}
