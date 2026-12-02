package B0;

import android.util.Log;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.Writer;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i0 extends Writer {

    /* renamed from: L, reason: collision with root package name */
    public final StringBuilder f584L = new StringBuilder(RecognitionOptions.ITF);

    /* renamed from: H, reason: collision with root package name */
    public final String f583H = "FragmentManager";

    public final void a() {
        StringBuilder sb = this.f584L;
        if (sb.length() > 0) {
            Log.d(this.f583H, sb.toString());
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
    public final void write(char[] cArr, int i6, int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            char c6 = cArr[i6 + i8];
            if (c6 == '\n') {
                a();
            } else {
                this.f584L.append(c6);
            }
        }
    }
}
