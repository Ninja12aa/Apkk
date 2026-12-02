package J5;

import java.util.Random;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class a extends e {
    @Override // J5.e
    public final int a(int i6) {
        return ((-i6) >> 31) & (e().nextInt() >>> (32 - i6));
    }

    @Override // J5.e
    public final int b() {
        return e().nextInt();
    }

    @Override // J5.e
    public final int c(int i6) {
        return e().nextInt(i6);
    }

    public abstract Random e();
}
