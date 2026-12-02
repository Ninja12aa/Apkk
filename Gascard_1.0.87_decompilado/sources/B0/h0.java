package B0;

import B.C0006d;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.C0724w;
import androidx.lifecycle.EnumC0716n;
import androidx.lifecycle.InterfaceC0711i;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h0 implements InterfaceC0711i, M0.f, androidx.lifecycle.b0 {

    /* renamed from: H, reason: collision with root package name */
    public final C f573H;

    /* renamed from: L, reason: collision with root package name */
    public final androidx.lifecycle.a0 f574L;

    /* renamed from: M, reason: collision with root package name */
    public final A.d f575M;

    /* renamed from: Q, reason: collision with root package name */
    public C0724w f576Q = null;

    /* renamed from: X, reason: collision with root package name */
    public C0006d f577X = null;

    public h0(C c6, androidx.lifecycle.a0 a0Var, A.d dVar) {
        this.f573H = c6;
        this.f574L = a0Var;
        this.f575M = dVar;
    }

    @Override // androidx.lifecycle.InterfaceC0722u
    public final C0724w a() {
        e();
        return this.f576Q;
    }

    @Override // M0.f
    public final M0.e c() {
        e();
        return (M0.e) this.f577X.f237M;
    }

    public final void d(EnumC0716n enumC0716n) {
        this.f576Q.e(enumC0716n);
    }

    public final void e() {
        if (this.f576Q == null) {
            this.f576Q = new C0724w(this);
            C0006d c0006d = new C0006d(this);
            this.f577X = c0006d;
            c0006d.h();
            this.f575M.run();
        }
    }

    @Override // androidx.lifecycle.InterfaceC0711i
    public final D0.b f() {
        Application application;
        C c6 = this.f573H;
        Context applicationContext = c6.N().getApplicationContext();
        while (true) {
            if (applicationContext instanceof ContextWrapper) {
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            } else {
                application = null;
                break;
            }
        }
        D0.b bVar = new D0.b(0);
        LinkedHashMap linkedHashMap = (LinkedHashMap) bVar.f602a;
        if (application != null) {
            linkedHashMap.put(androidx.lifecycle.W.f6032a, application);
        }
        linkedHashMap.put(androidx.lifecycle.P.f6005a, c6);
        linkedHashMap.put(androidx.lifecycle.P.f6006b, this);
        Bundle bundle = c6.f367Y;
        if (bundle != null) {
            linkedHashMap.put(androidx.lifecycle.P.f6007c, bundle);
        }
        return bVar;
    }

    @Override // androidx.lifecycle.b0
    public final androidx.lifecycle.a0 g() {
        e();
        return this.f574L;
    }
}
