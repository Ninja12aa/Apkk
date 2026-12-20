package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* loaded from: classes.dex */
final class b0 extends Writer {

    /* renamed from: a, reason: collision with root package name */
    private final String f3507a;

    /* renamed from: b, reason: collision with root package name */
    private StringBuilder f3508b = new StringBuilder(128);

    b0(String str) {
        this.f3507a = str;
    }

    private void a() {
        if (this.f3508b.length() > 0) {
            Log.d(this.f3507a, this.f3508b.toString());
            StringBuilder sb2 = this.f3508b;
            sb2.delete(0, sb2.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            char c10 = cArr[i10 + i12];
            if (c10 == '\n') {
                a();
            } else {
                this.f3508b.append(c10);
            }
        }
    }
}
