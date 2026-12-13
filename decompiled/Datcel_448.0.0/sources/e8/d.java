package e8;

import com.google.android.gms.common.api.f;
import java.nio.charset.Charset;
import java.nio.file.OpenOption;
import java.util.function.IntUnaryOperator;

/* loaded from: classes.dex */
public abstract class d extends b {
    static {
        OpenOption[] openOptionArr = f8.b.f12041a;
    }

    public d() {
        Charset.defaultCharset();
        Charset.defaultCharset();
        new IntUnaryOperator() { // from class: e8.c
            @Override // java.util.function.IntUnaryOperator
            public final int applyAsInt(int i9) {
                d.this.getClass();
                if (i9 <= Integer.MAX_VALUE) {
                    return i9;
                }
                throw new IllegalArgumentException(String.format("Request %,d exceeds maximum %,d", Integer.valueOf(i9), Integer.valueOf(f.API_PRIORITY_OTHER)));
            }
        };
    }
}
