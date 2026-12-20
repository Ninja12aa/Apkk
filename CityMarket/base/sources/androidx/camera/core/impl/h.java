package androidx.camera.core.impl;

import androidx.camera.core.H;
import androidx.camera.core.I;
import androidx.camera.core.InterfaceC1427n;
import androidx.camera.core.U;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: CameraControlInternal.java */
/* JADX INFO: loaded from: classes.dex */
public interface h extends InterfaceC1427n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13731a = new a();

    /* JADX INFO: compiled from: CameraControlInternal.java */
    public class a implements h {
        @Override // androidx.camera.core.impl.h
        public final void a() {
        }

        @Override // androidx.camera.core.impl.h
        public final void b(SessionConfig.b bVar) {
        }

        @Override // androidx.camera.core.InterfaceC1427n
        public final ListenableFuture<Void> c(float f10) {
            R.g.a aVar = R.g.f6424a;
            return R.j.c.f6431b;
        }

        @Override // androidx.camera.core.impl.h
        public final void d(Config config) {
        }

        @Override // androidx.camera.core.InterfaceC1427n
        public final ListenableFuture<Void> e(float f10) {
            R.g.a aVar = R.g.f6424a;
            return R.j.c.f6431b;
        }

        @Override // androidx.camera.core.impl.h
        public final void f(int i10) {
        }

        @Override // androidx.camera.core.impl.h
        public final ListenableFuture g(int i10, int i11, List list) {
            return R.g.c(Collections.emptyList());
        }

        @Override // androidx.camera.core.InterfaceC1427n
        public final ListenableFuture<Void> h(boolean z10) {
            R.g.a aVar = R.g.f6424a;
            return R.j.c.f6431b;
        }

        @Override // androidx.camera.core.impl.h
        public final Config i() {
            return null;
        }

        @Override // androidx.camera.core.impl.h
        public final void k() {
        }

        @Override // androidx.camera.core.InterfaceC1427n
        public final ListenableFuture<I> l(H h10) {
            return R.g.c(I.b());
        }
    }

    void a();

    void b(SessionConfig.b bVar);

    void d(Config config);

    void f(int i10);

    ListenableFuture g(int i10, int i11, List list);

    Config i();

    default void j(U.j jVar) {
    }

    void k();

    default ListenableFuture m(int i10) {
        return R.g.c(new O.r(this));
    }
}
