package V4;

import java.util.Random;

/* loaded from: classes.dex */
public abstract class a extends e {
    @Override // V4.e
    public final int a(int i5) {
        return b().nextInt(i5);
    }

    public abstract Random b();
}
