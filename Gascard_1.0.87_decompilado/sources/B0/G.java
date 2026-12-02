package B0;

import android.os.Handler;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.C0724w;
import m0.InterfaceC1392a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class G extends G2.h implements d0.f, androidx.lifecycle.b0, e.x, g.h, M0.f, b0 {

    /* renamed from: M, reason: collision with root package name */
    public final H f399M;

    /* renamed from: Q, reason: collision with root package name */
    public final H f400Q;

    /* renamed from: X, reason: collision with root package name */
    public final Handler f401X;

    /* renamed from: Y, reason: collision with root package name */
    public final Y f402Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ H f403Z;

    public G(H h6) {
        this.f403Z = h6;
        Handler handler = new Handler();
        this.f399M = h6;
        this.f400Q = h6;
        this.f401X = handler;
        this.f402Y = new Y();
    }

    @Override // androidx.lifecycle.InterfaceC0722u
    public final C0724w a() {
        return this.f403Z.f405m0;
    }

    @Override // e.x
    public final e.w b() {
        return this.f403Z.b();
    }

    @Override // M0.f
    public final M0.e c() {
        return (M0.e) this.f403Z.f7217Q.f237M;
    }

    @Override // d0.f
    public final void d(InterfaceC1392a interfaceC1392a) {
        this.f403Z.d(interfaceC1392a);
    }

    @Override // d0.f
    public final void e(InterfaceC1392a interfaceC1392a) {
        this.f403Z.e(interfaceC1392a);
    }

    @Override // androidx.lifecycle.b0
    public final androidx.lifecycle.a0 g() {
        return this.f403Z.g();
    }

    @Override // G2.h
    public final View h(int i6) {
        return this.f403Z.findViewById(i6);
    }

    @Override // G2.h
    public final boolean i() {
        Window window = this.f403Z.getWindow();
        if (window != null && window.peekDecorView() != null) {
            return true;
        }
        return false;
    }

    @Override // B0.b0
    public final void f() {
    }
}
