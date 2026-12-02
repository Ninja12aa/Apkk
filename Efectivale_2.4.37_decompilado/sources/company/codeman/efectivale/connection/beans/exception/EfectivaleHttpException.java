package company.codeman.efectivale.connection.beans.exception;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class EfectivaleHttpException extends EfectivaleException {
    private final int responseCode;

    public EfectivaleHttpException(String str) {
        super(str);
        this.responseCode = -1;
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    public EfectivaleHttpException(String str, int i6) {
        super(str);
        this.responseCode = i6;
    }

    public EfectivaleHttpException(String str, Throwable th) {
        super(str, th);
        this.responseCode = -1;
    }

    public EfectivaleHttpException(String str, Throwable th, int i6) {
        super(str, th);
        this.responseCode = i6;
    }
}
