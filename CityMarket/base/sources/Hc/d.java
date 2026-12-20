package Hc;

/* JADX INFO: compiled from: OnErrorNotImplementedException.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends RuntimeException {
    public d(String str, Throwable th) {
        super(str, th == null ? new NullPointerException() : th);
    }

    public d(Throwable th) {
        super(th != null ? th.getMessage() : null, th == null ? new NullPointerException() : th);
    }
}
