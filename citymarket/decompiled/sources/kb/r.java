package kb;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class r {

    /* renamed from: a, reason: collision with root package name */
    private static final Logger f30265a = Logger.getLogger("okio.Okio");

    public static final b0 b(File file) {
        aa.k.f(file, "$this$appendingSink");
        return q.g(new FileOutputStream(file, true));
    }

    public static final boolean c(AssertionError assertionError) {
        String message;
        boolean G;
        aa.k.f(assertionError, "$this$isAndroidGetsocknameError");
        if (assertionError.getCause() == null || (message = assertionError.getMessage()) == null) {
            return false;
        }
        G = ha.r.G(message, "getsockname failed", false, 2, null);
        return G;
    }

    public static final b0 d(File file, boolean z10) {
        aa.k.f(file, "$this$sink");
        return q.g(new FileOutputStream(file, z10));
    }

    public static final b0 e(OutputStream outputStream) {
        aa.k.f(outputStream, "$this$sink");
        return new u(outputStream, new e0());
    }

    public static final b0 f(Socket socket) {
        aa.k.f(socket, "$this$sink");
        c0 c0Var = new c0(socket);
        OutputStream outputStream = socket.getOutputStream();
        aa.k.e(outputStream, "getOutputStream()");
        return c0Var.v(new u(outputStream, c0Var));
    }

    public static /* synthetic */ b0 g(File file, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return q.f(file, z10);
    }

    public static final d0 h(File file) {
        aa.k.f(file, "$this$source");
        return q.k(new FileInputStream(file));
    }

    public static final d0 i(InputStream inputStream) {
        aa.k.f(inputStream, "$this$source");
        return new p(inputStream, new e0());
    }

    public static final d0 j(Socket socket) {
        aa.k.f(socket, "$this$source");
        c0 c0Var = new c0(socket);
        InputStream inputStream = socket.getInputStream();
        aa.k.e(inputStream, "getInputStream()");
        return c0Var.w(new p(inputStream, c0Var));
    }
}
