package l0;

import android.os.Handler;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.C0410v;

/* renamed from: l0.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0967z extends D2.e implements J.f, androidx.lifecycle.a0, f.w, O1.f, InterfaceC0934Q {

    /* renamed from: b, reason: collision with root package name */
    public final AbstractActivityC0918A f14013b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractActivityC0918A f14014c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f14015d;

    /* renamed from: e, reason: collision with root package name */
    public final C0930M f14016e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0918A f14017f;

    public C0967z(AbstractActivityC0918A abstractActivityC0918A) {
        this.f14017f = abstractActivityC0918A;
        Handler handler = new Handler();
        this.f14013b = abstractActivityC0918A;
        this.f14014c = abstractActivityC0918A;
        this.f14015d = handler;
        this.f14016e = new C0930M();
    }

    @Override // f.w
    public final f.v a() {
        return this.f14017f.a();
    }

    @Override // O1.f
    public final O1.e b() {
        return (O1.e) this.f14017f.f11874d.f3032d;
    }

    @Override // J.f
    public final void c(T.a aVar) {
        this.f14017f.c(aVar);
    }

    @Override // J.f
    public final void d(T.a aVar) {
        this.f14017f.d(aVar);
    }

    @Override // androidx.lifecycle.a0
    public final androidx.lifecycle.Z j() {
        return this.f14017f.j();
    }

    @Override // androidx.lifecycle.InterfaceC0408t
    public final C0410v k() {
        return this.f14017f.f13733G;
    }

    @Override // D2.e
    public final View u(int i9) {
        return this.f14017f.findViewById(i9);
    }

    @Override // D2.e
    public final boolean v() {
        Window window = this.f14017f.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // l0.InterfaceC0934Q
    public final void e() {
    }
}
