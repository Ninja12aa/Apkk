package androidx.camera.core;

/* JADX INFO: loaded from: classes.dex */
public abstract class CameraState {

    public enum ErrorType {
        RECOVERABLE,
        CRITICAL
    }

    public enum Type {
        PENDING_OPEN,
        OPENING,
        OPEN,
        CLOSING,
        CLOSED
    }

    public static abstract class a {
        public abstract Throwable a();

        public abstract int b();
    }

    public abstract a a();

    public abstract Type b();
}
