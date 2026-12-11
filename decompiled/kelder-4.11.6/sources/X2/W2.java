package X2;

import java.nio.ByteBuffer;
import l3.C1546m;

/* loaded from: classes.dex */
public abstract class W2 {
    public static C1546m a(ByteBuffer byteBuffer, com.google.android.gms.internal.mlkit_vision_text_bundled_common.V3 v3) {
        int i5;
        byte[] array = byteBuffer.array();
        int i6 = v3.f7784V;
        int i7 = 1;
        if (i6 != 1) {
            if (i6 == 2) {
                i5 = 3;
            } else if (i6 == 3) {
                i5 = 2;
            }
            return new C1546m(array, 1000 * v3.f7785W, new com.google.android.gms.internal.mlkit_vision_text_bundled_common.U1(v3.f7782T, v3.f7783U), i5);
        }
        i7 = 4;
        i5 = i7;
        return new C1546m(array, 1000 * v3.f7785W, new com.google.android.gms.internal.mlkit_vision_text_bundled_common.U1(v3.f7782T, v3.f7783U), i5);
    }
}
