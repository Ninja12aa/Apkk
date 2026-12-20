package p000a0;

import O.InterfaceC0969u;
import Q.q;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.h;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;

/* JADX INFO: compiled from: VirtualCamera.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements CameraInternal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CameraInternal f10473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f10474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f10475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final UseCase.b f10476d;

    public g(CameraInternal cameraInternal, UseCase.b bVar, d.a aVar) {
        this.f10473a = cameraInternal;
        this.f10476d = bVar;
        this.f10474b = new j(cameraInternal.g(), aVar);
        this.f10475c = new k(cameraInternal.p());
    }

    @Override // androidx.camera.core.UseCase.b
    public final void b(UseCase useCase) {
        q.a();
        this.f10476d.b(useCase);
    }

    @Override // androidx.camera.core.UseCase.b
    public final void d(UseCase useCase) {
        q.a();
        this.f10476d.d(useCase);
    }

    @Override // androidx.camera.core.UseCase.b
    public final void f(UseCase useCase) {
        q.a();
        this.f10476d.f(useCase);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final h g() {
        return this.f10474b;
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final void k(Collection<UseCase> collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final void l(Collection<UseCase> collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final boolean n() {
        return false;
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final InterfaceC0969u p() {
        return this.f10475c;
    }

    @Override // androidx.camera.core.UseCase.b
    public final void q(UseCase useCase) {
        q.a();
        this.f10476d.q(useCase);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final ListenableFuture<Void> release() {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }
}
