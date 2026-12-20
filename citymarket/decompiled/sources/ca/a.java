package ca;

import java.util.Random;

/* loaded from: classes3.dex */
public abstract class a extends c {
    @Override // ca.c
    public int b(int i10) {
        return d.e(e().nextInt(), i10);
    }

    @Override // ca.c
    public int c() {
        return e().nextInt();
    }

    public abstract Random e();
}
