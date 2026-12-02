package company.codeman.efectivale.connection.beans.exception;

import company.codeman.efectivale.connection.beans.ErrorEfectivale;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
