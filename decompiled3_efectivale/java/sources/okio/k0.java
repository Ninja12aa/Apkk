package okio;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract /* synthetic */ class k0 {
    public static final Sink a(File file, boolean z6) {
        s5.h.f(file, "<this>");
        return j0.e(new FileOutputStream(file, z6));
    }

    public static final Sink b(OutputStream outputStream) {
        s5.h.f(outputStream, "<this>");
        return new n0(outputStream, new w0());
    }

    public static /* synthetic */ Sink c(File file, boolean z6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = false;
        }
        return j0.d(file, z6);
    }

    public static final Socket d(java.net.Socket socket) {
        s5.h.f(socket, "<this>");
        return new c6.g(socket);
    }

    public static final Source e(File file) {
        s5.h.f(file, "<this>");
        return new t(new FileInputStream(file), w0.NONE);
    }

    public static final Source f(InputStream inputStream) {
        s5.h.f(inputStream, "<this>");
        return new t(inputStream, new w0());
    }
}
