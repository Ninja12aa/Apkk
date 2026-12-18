package company.codeman.efectivale.connection.beans.exception;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
