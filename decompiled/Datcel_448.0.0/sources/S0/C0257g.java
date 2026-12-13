package S0;

import java.io.IOException;
import y0.AbstractC1506a;

/* renamed from: S0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0257g extends IOException {
    public C0257g(int i9) {
        this(i9, -9223372036854775807L, -9223372036854775807L);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0257g(int i9, long j9, long j10) {
        super(r0.toString());
        String str;
        StringBuilder sb = new StringBuilder("Illegal clipping: ");
        if (i9 != 0) {
            if (i9 == 1) {
                str = "not seekable to start";
            } else if (i9 != 2) {
                str = "unknown";
            } else {
                AbstractC1506a.i((j9 == -9223372036854775807L || j10 == -9223372036854775807L) ? false : true);
                str = "start exceeds end. Start time: " + j9 + ", End time: " + j10;
            }
        } else {
            str = "invalid period count";
        }
        sb.append(str);
    }
}
