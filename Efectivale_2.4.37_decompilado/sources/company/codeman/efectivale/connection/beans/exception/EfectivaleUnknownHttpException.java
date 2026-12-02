package company.codeman.efectivale.connection.beans.exception;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class EfectivaleUnknownHttpException extends Exception {
    private final int responseCode;

    public EfectivaleUnknownHttpException(String str) {
        super(str);
        this.responseCode = -1;
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    public EfectivaleUnknownHttpException(String str, int i6) {
        super(str);
        this.responseCode = i6;
    }

    public EfectivaleUnknownHttpException(String str, Throwable th) {
        super(str, th);
        this.responseCode = -1;
    }

    public EfectivaleUnknownHttpException(String str, Throwable th, int i6) {
        super(str, th);
        this.responseCode = i6;
    }
}
