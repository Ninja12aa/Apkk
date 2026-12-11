package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* loaded from: classes.dex */
public final class C0 extends Writer {

    /* renamed from: T, reason: collision with root package name */
    public final StringBuilder f5822T = new StringBuilder(128);

    /* renamed from: S, reason: collision with root package name */
    public final String f5821S = "FragmentManager";

    public final void a() {
        StringBuilder sb = this.f5822T;
        if (sb.length() > 0) {
            Log.d(this.f5821S, sb.toString());
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        a();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i5, int i6) {
        for (int i7 = 0; i7 < i6; i7++) {
            char c6 = cArr[i5 + i7];
            if (c6 == '\n') {
                a();
            } else {
                this.f5822T.append(c6);
            }
        }
    }
}
