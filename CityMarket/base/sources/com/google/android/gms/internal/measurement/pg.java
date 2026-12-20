package com.google.android.gms.internal.measurement;

import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pg extends AbstractC1583c {
    public pg(Level level, boolean z10) {
        super(level, false);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1583c
    public final L0 c() {
        return L0.f17542b;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1583c
    public final boolean d(InterfaceC1651g interfaceC1651g) {
        I iH = h();
        int iA = iH.a();
        for (int i10 = 0; i10 < iA; i10++) {
            if (iH.b(i10).f18189a == "eye3tag") {
                if (iH.d(yg.f18508a) != null) {
                    break;
                }
                C1786o c1786o = yg.f18516i;
                if (iH.d(c1786o) != null) {
                    break;
                }
                i(c1786o, zzaaw.SMALL);
                break;
            }
        }
        return super.d(interfaceC1651g);
    }
}
