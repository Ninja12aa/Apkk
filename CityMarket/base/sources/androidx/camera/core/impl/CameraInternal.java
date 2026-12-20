package androidx.camera.core.impl;

import O.C0966q;
import O.InterfaceC0969u;
import androidx.camera.core.InterfaceC1426m;
import androidx.camera.core.InterfaceC1433u;
import androidx.camera.core.UseCase;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public interface CameraInternal extends InterfaceC1426m, UseCase.b {

    public enum State {
        RELEASED(false),
        RELEASING(true),
        CLOSED(false),
        PENDING_OPEN(false),
        CLOSING(true),
        OPENING(true),
        OPEN(true),
        CONFIGURED(true);

        private final boolean mHoldsCameraSlot;

        State(boolean z10) {
            this.mHoldsCameraSlot = z10;
        }

        public boolean holdsCameraSlot() {
            return this.mHoldsCameraSlot;
        }
    }

    @Override // androidx.camera.core.InterfaceC1426m
    default InterfaceC1433u a() {
        return p();
    }

    default boolean c() {
        return a().s() == 0;
    }

    default void e(g gVar) {
    }

    h g();

    default g h() {
        return C0966q.f5402a;
    }

    default void i(boolean z10) {
    }

    default boolean j() {
        return false;
    }

    void k(Collection<UseCase> collection);

    void l(Collection<UseCase> collection);

    default void m() {
    }

    default boolean n() {
        return true;
    }

    default void o(boolean z10) {
    }

    InterfaceC0969u p();

    ListenableFuture<Void> release();
}
