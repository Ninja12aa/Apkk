package d8;

import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;
import java.util.function.Supplier;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f11483a;

    static {
        char c3 = File.separatorChar;
        f11483a = new byte[0];
        System.lineSeparator();
        e.f11485b.getClass();
        e.f11484a.getClass();
        final int i9 = 0;
        final Supplier supplier = new Supplier() { // from class: d8.b
            @Override // java.util.function.Supplier
            public final Object get() {
                switch (i9) {
                    case 0:
                        return new byte[8192];
                    default:
                        return new char[8192];
                }
            }
        };
        final int i10 = 0;
        new ThreadLocal() { // from class: d8.c
            @Override // java.lang.ThreadLocal
            public final Object initialValue() {
                switch (i10) {
                    case 0:
                        ((b) supplier).getClass();
                        return new byte[8192];
                    default:
                        ((b) supplier).getClass();
                        return new char[8192];
                }
            }
        };
        final int i11 = 1;
        final Supplier supplier2 = new Supplier() { // from class: d8.b
            @Override // java.util.function.Supplier
            public final Object get() {
                switch (i11) {
                    case 0:
                        return new byte[8192];
                    default:
                        return new char[8192];
                }
            }
        };
        final int i12 = 1;
        new ThreadLocal() { // from class: d8.c
            @Override // java.lang.ThreadLocal
            public final Object initialValue() {
                switch (i12) {
                    case 0:
                        ((b) supplier2).getClass();
                        return new byte[8192];
                    default:
                        ((b) supplier2).getClass();
                        return new char[8192];
                }
            }
        };
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static int b(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[8192];
        Objects.requireNonNull(inputStream, "inputStream");
        Objects.requireNonNull(outputStream, "outputStream");
        long j9 = 0;
        while (true) {
            int read = inputStream.read(bArr);
            if (-1 == read) {
                break;
            }
            outputStream.write(bArr, 0, read);
            j9 += read;
        }
        if (j9 > 2147483647L) {
            return -1;
        }
        return (int) j9;
    }
}
