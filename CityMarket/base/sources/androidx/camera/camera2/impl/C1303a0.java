package androidx.camera.camera2.impl;

import androidx.camera.camera2.pipe.compat.C1386n;
import androidx.camera.camera2.pipe.compat.C1388o;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ComboRequestListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/impl/a0;", "Landroidx/camera/camera2/pipe/t$a;", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1303a0 implements androidx.camera.camera2.pipe.t.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f12035a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public volatile Map<androidx.camera.camera2.pipe.t.a, ? extends Executor> f12036b = p174kotlin.collections.I.f();

    @Override // androidx.camera.camera2.pipe.t.a
    public final void D(@NotNull E.L requestMetadata, long j10, @NotNull C1386n result) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(result, "result");
        for (Map.Entry<androidx.camera.camera2.pipe.t.a, ? extends Executor> entry : this.f12036b.entrySet()) {
            entry.getValue().execute(new V(entry.getKey(), requestMetadata, j10, result, 0));
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void L(@NotNull E.L requestMetadata) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        for (Map.Entry<androidx.camera.camera2.pipe.t.a, ? extends Executor> entry : this.f12036b.entrySet()) {
            entry.getValue().execute(new A3.c(18, entry.getKey(), requestMetadata));
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void M(@NotNull androidx.camera.camera2.pipe.t request) {
        Intrinsics.checkNotNullParameter(request, "request");
        for (Map.Entry<androidx.camera.camera2.pipe.t.a, ? extends Executor> entry : this.f12036b.entrySet()) {
            entry.getValue().execute(new A3.f(18, entry.getKey(), request));
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void S(@NotNull final E.L requestMetadata, final long j10, final long j11) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        for (Map.Entry<androidx.camera.camera2.pipe.t.a, ? extends Executor> entry : this.f12036b.entrySet()) {
            final androidx.camera.camera2.pipe.t.a key = entry.getKey();
            entry.getValue().execute(new Runnable() { // from class: androidx.camera.camera2.impl.Z
                @Override // java.lang.Runnable
                public final void run() {
                    key.S(requestMetadata, j10, j11);
                }
            });
        }
    }

    public final void a(@NotNull androidx.camera.camera2.pipe.t.a listener, @NotNull l1 executor) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(executor, "executor");
        if (this.f12036b.containsKey(listener)) {
            throw new IllegalStateException((listener + " was already registered!").toString());
        }
        synchronized (this.f12035a) {
            this.f12035a.put(listener, executor);
            this.f12036b = p174kotlin.collections.I.o(this.f12035a);
            Unit unit = Unit.f31176a;
        }
    }

    public final void c(@NotNull androidx.camera.camera2.pipe.t.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.f12035a) {
            this.f12035a.remove(listener);
            this.f12036b = p174kotlin.collections.I.o(this.f12035a);
            Unit unit = Unit.f31176a;
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void e(@NotNull E.L requestMetadata, long j10, @NotNull E.K requestFailure) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(requestFailure, "requestFailure");
        for (Map.Entry<androidx.camera.camera2.pipe.t.a, ? extends Executor> entry : this.f12036b.entrySet()) {
            entry.getValue().execute(new W(entry.getKey(), requestMetadata, j10, requestFailure, 0));
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void j(@NotNull E.L requestMetadata) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        for (Map.Entry<androidx.camera.camera2.pipe.t.a, ? extends Executor> entry : this.f12036b.entrySet()) {
            entry.getValue().execute(new A3.f(17, entry.getKey(), requestMetadata));
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void k(@NotNull E.L requestMetadata) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        for (Map.Entry<androidx.camera.camera2.pipe.t.a, ? extends Executor> entry : this.f12036b.entrySet()) {
            entry.getValue().execute(new A3.d(20, entry.getKey(), requestMetadata));
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void l(@NotNull E.L requestMetadata, long j10, @NotNull C1388o captureResult) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(captureResult, "captureResult");
        for (Map.Entry<androidx.camera.camera2.pipe.t.a, ? extends Executor> entry : this.f12036b.entrySet()) {
            entry.getValue().execute(new Y(entry.getKey(), requestMetadata, j10, captureResult, 0));
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void m(@NotNull final E.L requestMetadata, final long j10, final int i10, final int i11) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        for (Map.Entry<androidx.camera.camera2.pipe.t.a, ? extends Executor> entry : this.f12036b.entrySet()) {
            final androidx.camera.camera2.pipe.t.a key = entry.getKey();
            entry.getValue().execute(new Runnable() { // from class: androidx.camera.camera2.impl.X
                @Override // java.lang.Runnable
                public final void run() {
                    key.m(requestMetadata, j10, i10, i11);
                }
            });
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void o(@NotNull E.L requestMetadata, long j10) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        for (Map.Entry<androidx.camera.camera2.pipe.t.a, ? extends Executor> entry : this.f12036b.entrySet()) {
            entry.getValue().execute(new Z3.c(entry.getKey(), requestMetadata, j10, 1));
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void u(@NotNull E.L requestMetadata, long j10, @NotNull C1386n totalCaptureResult) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(totalCaptureResult, "totalCaptureResult");
        for (Map.Entry<androidx.camera.camera2.pipe.t.a, ? extends Executor> entry : this.f12036b.entrySet()) {
            entry.getValue().execute(new V(entry.getKey(), requestMetadata, j10, totalCaptureResult, 1));
        }
    }
}
