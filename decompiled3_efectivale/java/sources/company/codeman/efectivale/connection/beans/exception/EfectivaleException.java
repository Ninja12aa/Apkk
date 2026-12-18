package company.codeman.efectivale.connection.beans.exception;

import company.codeman.efectivale.connection.beans.ErrorEfectivale;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class EfectivaleException extends Exception {
    ErrorEfectivale error;

    public EfectivaleException(String str) {
        super(str);
    }

    public ErrorEfectivale getError() {
        return this.error;
    }

    public EfectivaleException(String str, Throwable th) {
        super(str, th);
    }

    public EfectivaleException(String str, ErrorEfectivale errorEfectivale) {
        super(str);
        this.error = errorEfectivale;
    }
}
