package i4;

import B2.x;

/* loaded from: classes.dex */
public final class i extends x {
    @Override // B2.x
    public final void k(t tVar, float f9, float f10) {
        tVar.d(f10 * f9, 180.0f, 90.0f);
        float f11 = f10 * 2.0f * f9;
        p pVar = new p(0.0f, 0.0f, f11, f11);
        pVar.f12541f = 180.0f;
        pVar.f12542g = 90.0f;
        tVar.f12553f.add(pVar);
        n nVar = new n(pVar);
        tVar.a(180.0f);
        tVar.f12554g.add(nVar);
        tVar.f12551d = 270.0f;
        float f12 = (0.0f + f11) * 0.5f;
        float f13 = (f11 - 0.0f) / 2.0f;
        double d4 = 270.0f;
        tVar.f12549b = (((float) Math.cos(Math.toRadians(d4))) * f13) + f12;
        tVar.f12550c = (f13 * ((float) Math.sin(Math.toRadians(d4)))) + f12;
    }
}
