package kb;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes3.dex */
final class c0 extends d {

    /* renamed from: m, reason: collision with root package name */
    private final Socket f30215m;

    public c0(Socket socket) {
        aa.k.f(socket, "socket");
        this.f30215m = socket;
    }

    @Override // kb.d
    protected IOException t(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kb.d
    protected void x() {
        Logger logger;
        Level level;
        StringBuilder sb2;
        Logger logger2;
        Exception exc;
        Logger logger3;
        try {
            this.f30215m.close();
        } catch (AssertionError e10) {
            if (!q.e(e10)) {
                throw e10;
            }
            logger3 = r.f30265a;
            level = Level.WARNING;
            sb2 = new StringBuilder();
            exc = e10;
            logger2 = logger3;
            sb2.append("Failed to close timed out socket ");
            sb2.append(this.f30215m);
            logger2.log(level, sb2.toString(), (Throwable) exc);
        } catch (Exception e11) {
            logger = r.f30265a;
            level = Level.WARNING;
            sb2 = new StringBuilder();
            exc = e11;
            logger2 = logger;
            sb2.append("Failed to close timed out socket ");
            sb2.append(this.f30215m);
            logger2.log(level, sb2.toString(), (Throwable) exc);
        }
    }
}
