package A0;

/* JADX INFO: compiled from: OperationCanceledException.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends RuntimeException {
    public k() {
        this(null);
    }

    public k(String str) {
        super(str != null ? str.toString() : "The operation has been canceled.");
    }
}
