package okio;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public abstract class j0 {
    public static final Sink a() {
        return l0.a();
    }

    public static final BufferedSink b(Sink sink) {
        return l0.b(sink);
    }

    public static final BufferedSource c(Source source) {
        return l0.c(source);
    }

    public static final Sink d(File file, boolean z6) {
        return k0.a(file, z6);
    }

    public static final Sink e(OutputStream outputStream) {
        return k0.b(outputStream);
    }

    public static final Socket g(java.net.Socket socket) {
        return k0.d(socket);
    }

    public static final Source h(File file) {
        return k0.e(file);
    }

    public static final Source i(InputStream inputStream) {
        return k0.f(inputStream);
    }
}
