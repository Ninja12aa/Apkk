package i4;

import B2.x;

/* loaded from: classes.dex */
public final class d extends x {
    @Override // B2.x
    public final void k(t tVar, float f9, float f10) {
        tVar.d(f10 * f9, 180.0f, 90.0f);
        double d4 = f10;
        double d7 = f9;
        tVar.c((float) (Math.sin(Math.toRadians(90.0f)) * d4 * d7), (float) (Math.sin(Math.toRadians(0.0f)) * d4 * d7));
    }
}
