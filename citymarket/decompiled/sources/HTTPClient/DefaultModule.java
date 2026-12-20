package HTTPClient;

import java.io.IOException;
import java.net.ProtocolException;

/* loaded from: classes.dex */
class DefaultModule implements HTTPClientModule {

    /* renamed from: a, reason: collision with root package name */
    private int f18a = 3;

    DefaultModule() {
    }

    @Override // HTTPClient.HTTPClientModule
    public void a(m0 m0Var, p0 p0Var) {
    }

    @Override // HTTPClient.HTTPClientModule
    public void b(m0 m0Var, p0 p0Var) {
    }

    @Override // HTTPClient.HTTPClientModule
    public int c(m0 m0Var, k0 k0Var) {
        int statusCode = m0Var.getStatusCode();
        if (statusCode != 408) {
            if (statusCode != 411) {
                return 10;
            }
            k0Var.getStream();
            try {
                m0Var.h().close();
            } catch (IOException unused) {
            }
            if (k0Var.getData() != null) {
                throw new ProtocolException("Received status code 411 even though Content-Length was sent");
            }
            b0.c(32, "DefM:  Handling " + statusCode + " " + m0Var.i() + " - resending request with 'Content-length: 0'");
            k0Var.f(new byte[0]);
            return 13;
        }
        int i10 = this.f18a;
        this.f18a = i10 - 1;
        if (i10 == 0) {
            b0.c(32, "DefM:  Status " + statusCode + " " + m0Var.i() + " not handled - maximum number of retries exceeded");
            return 10;
        }
        k0Var.getStream();
        b0.c(32, "DefM:  Handling " + statusCode + " " + m0Var.i() + " - resending request");
        return 13;
    }

    @Override // HTTPClient.HTTPClientModule
    public int d(k0 k0Var, m0[] m0VarArr) {
        return 0;
    }

    @Override // HTTPClient.HTTPClientModule
    public void e(m0 m0Var, p0 p0Var) {
    }
}
