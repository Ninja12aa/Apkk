package F0;

import C0.C0048f;
import C0.InterfaceC0044d;
import C0.T;
import C0.W;
import C0.X;
import C0.Y;
import android.content.Context;
import c5.InterfaceC0765t;
import java.util.List;

/* loaded from: classes.dex */
public final class b implements U4.a {

    /* renamed from: a, reason: collision with root package name */
    public final String f1474a;

    /* renamed from: b, reason: collision with root package name */
    public final D0.a f1475b;

    /* renamed from: c, reason: collision with root package name */
    public final R4.l f1476c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC0765t f1477d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f1478e = new Object();

    /* renamed from: f, reason: collision with root package name */
    public volatile G0.d f1479f;

    public b(String str, D0.a aVar, R4.l lVar, InterfaceC0765t interfaceC0765t) {
        this.f1474a = str;
        this.f1475b = aVar;
        this.f1476c = lVar;
        this.f1477d = interfaceC0765t;
    }

    public final G0.d a(Context thisRef, Y4.j property) {
        G0.d dVar;
        kotlin.jvm.internal.l.f(thisRef, "thisRef");
        kotlin.jvm.internal.l.f(property, "property");
        G0.d dVar2 = this.f1479f;
        if (dVar2 != null) {
            return dVar2;
        }
        synchronized (this.f1478e) {
            try {
                if (this.f1479f == null) {
                    Context applicationContext = thisRef.getApplicationContext();
                    InterfaceC0044d interfaceC0044d = this.f1475b;
                    R4.l lVar = this.f1476c;
                    kotlin.jvm.internal.l.e(applicationContext, "applicationContext");
                    List migrations = (List) lVar.invoke(applicationContext);
                    InterfaceC0765t interfaceC0765t = this.f1477d;
                    E0.a aVar = new E0.a(1, applicationContext, this);
                    kotlin.jvm.internal.l.f(migrations, "migrations");
                    Y y6 = new Y(G0.i.f1698a, W.f590S, new X(2, aVar));
                    if (interfaceC0044d == null) {
                        interfaceC0044d = new L3.a(2);
                    }
                    this.f1479f = new G0.d(new G0.d(new T(y6, G4.l.e(new C0048f(migrations, null)), interfaceC0044d, interfaceC0765t)));
                }
                dVar = this.f1479f;
                kotlin.jvm.internal.l.c(dVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }
}
