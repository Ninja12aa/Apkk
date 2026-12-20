package androidx.camera.core.impl;

import O.C0952c;
import O.C0953d;
import O.InterfaceC0969u;
import androidx.camera.core.InterfaceC1433u;
import androidx.camera.core.UseCase;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;

/* JADX INFO: compiled from: AdapterCameraInternal.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements CameraInternal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CameraInternal f13683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0953d f13684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0952c f13685c;

    public a(CameraInternal cameraInternal, C0953d c0953d) {
        this.f13683a = cameraInternal;
        this.f13684b = c0953d;
        this.f13685c = new C0952c(cameraInternal.g(), c0953d.f5336d.F());
    }

    @Override // androidx.camera.core.impl.CameraInternal, androidx.camera.core.InterfaceC1426m
    public final InterfaceC1433u a() {
        return this.f13684b;
    }

    @Override // androidx.camera.core.UseCase.b
    public final void b(UseCase useCase) {
        this.f13683a.b(useCase);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final boolean c() {
        return this.f13683a.c();
    }

    @Override // androidx.camera.core.UseCase.b
    public final void d(UseCase useCase) {
        this.f13683a.d(useCase);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final void e(g gVar) {
        this.f13683a.e(gVar);
    }

    @Override // androidx.camera.core.UseCase.b
    public final void f(UseCase useCase) {
        this.f13683a.f(useCase);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final h g() {
        return this.f13685c;
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final g h() {
        return this.f13683a.h();
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final void i(boolean z10) {
        this.f13683a.i(z10);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final boolean j() {
        return this.f13683a.j();
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final void k(Collection<UseCase> collection) {
        this.f13683a.k(collection);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final void l(Collection<UseCase> collection) {
        this.f13683a.l(collection);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final boolean n() {
        return this.f13683a.n();
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final void o(boolean z10) {
        this.f13683a.o(z10);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final InterfaceC0969u p() {
        return this.f13684b;
    }

    @Override // androidx.camera.core.UseCase.b
    public final void q(UseCase useCase) {
        this.f13683a.q(useCase);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final ListenableFuture<Void> release() {
        return this.f13683a.release();
    }
}
