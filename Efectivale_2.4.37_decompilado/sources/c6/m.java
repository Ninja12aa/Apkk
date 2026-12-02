package c6;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class m extends okio.c {

    /* renamed from: a, reason: collision with root package name */
    private final Socket f5792a;

    public m(Socket socket) {
        s5.h.f(socket, "socket");
        this.f5792a = socket;
    }

    @Override // okio.c
    protected IOException newTimeoutException(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // okio.c
    protected void timedOut() {
        Logger logger;
        Logger logger2;
        try {
            this.f5792a.close();
        } catch (AssertionError e6) {
            if (t.b(e6)) {
                logger2 = t.f5827a;
                logger2.log(Level.WARNING, "Failed to close timed out socket " + this.f5792a, (Throwable) e6);
                return;
            }
            throw e6;
        } catch (Exception e7) {
            logger = t.f5827a;
            logger.log(Level.WARNING, "Failed to close timed out socket " + this.f5792a, (Throwable) e7);
        }
    }
}
