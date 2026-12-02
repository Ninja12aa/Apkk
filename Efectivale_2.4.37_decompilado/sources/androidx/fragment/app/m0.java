package androidx.fragment.app;

import java.io.Writer;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class m0 extends Writer {

    /* renamed from: b, reason: collision with root package name */
    private final String f3643b;

    /* renamed from: e, reason: collision with root package name */
    private StringBuilder f3644e = new StringBuilder(128);

    /* JADX INFO: Access modifiers changed from: package-private */
    public m0(String str) {
        this.f3643b = str;
    }

    private void b() {
        if (this.f3644e.length() > 0) {
            this.f3644e.toString();
            StringBuilder sb = this.f3644e;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        b();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        b();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i6, int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            char c7 = cArr[i6 + i8];
            if (c7 == '\n') {
                b();
            } else {
                this.f3644e.append(c7);
            }
        }
    }
}
