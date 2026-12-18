package company.codeman.efectivale.connection.beans.exception;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
