package androidx.camera.core;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: renamed from: androidx.camera.core.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraControl.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1427n {

    /* JADX INFO: renamed from: androidx.camera.core.n$a */
    /* JADX INFO: compiled from: CameraControl.java */
    public static final class a extends Exception {
        public a(String str) {
            super(str);
        }

        public a(String str, Throwable th) {
            super(str, th);
        }
    }

    ListenableFuture<Void> c(float f10);

    ListenableFuture<Void> e(float f10);

    ListenableFuture<Void> h(boolean z10);

    ListenableFuture<I> l(H h10);
}
