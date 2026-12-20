package androidx.camera.core.impl;

import androidx.camera.core.H;
import androidx.camera.core.I;
import androidx.camera.core.U;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* JADX INFO: compiled from: ForwardingCameraControl.java */
/* JADX INFO: loaded from: classes.dex */
public class k implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f13750b;

    public k(h hVar) {
        this.f13750b = hVar;
    }

    @Override // androidx.camera.core.impl.h
    public final void a() {
        this.f13750b.a();
    }

    @Override // androidx.camera.core.impl.h
    public final void b(SessionConfig.b bVar) {
        this.f13750b.b(bVar);
    }

    @Override // androidx.camera.core.InterfaceC1427n
    public ListenableFuture<Void> c(float f10) {
        return this.f13750b.c(f10);
    }

    @Override // androidx.camera.core.impl.h
    public final void d(Config config) {
        this.f13750b.d(config);
    }

    @Override // androidx.camera.core.InterfaceC1427n
    public ListenableFuture<Void> e(float f10) {
        return this.f13750b.e(f10);
    }

    @Override // androidx.camera.core.impl.h
    public final void f(int i10) {
        this.f13750b.f(i10);
    }

    @Override // androidx.camera.core.impl.h
    public ListenableFuture g(int i10, int i11, List list) {
        return this.f13750b.g(i10, i11, list);
    }

    @Override // androidx.camera.core.InterfaceC1427n
    public ListenableFuture<Void> h(boolean z10) {
        return this.f13750b.h(z10);
    }

    @Override // androidx.camera.core.impl.h
    public final Config i() {
        return this.f13750b.i();
    }

    @Override // androidx.camera.core.impl.h
    public final void j(U.j jVar) {
        this.f13750b.j(jVar);
    }

    @Override // androidx.camera.core.impl.h
    public final void k() {
        this.f13750b.k();
    }

    @Override // androidx.camera.core.InterfaceC1427n
    public ListenableFuture<I> l(H h10) {
        return this.f13750b.l(h10);
    }

    @Override // androidx.camera.core.impl.h
    public final ListenableFuture m(int i10) {
        return this.f13750b.m(i10);
    }
}
