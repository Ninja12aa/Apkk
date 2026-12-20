package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class W0 extends V0 {
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.V0
    public final void a(Object obj) {
        ((AbstractC2257f1) obj).zzb.d();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.V0
    public final void b(F2 f10, Map.Entry entry) {
        C2262g1 c2262g1 = (C2262g1) entry.getKey();
        zzhf zzhfVar = zzhf.zza;
        int iOrdinal = c2262g1.f19245b.ordinal();
        int i10 = c2262g1.f19244a;
        switch (iOrdinal) {
            case 0:
                ((Q0) f10).j(i10, ((Double) entry.getValue()).doubleValue());
                break;
            case 1:
                ((Q0) f10).n(i10, ((Float) entry.getValue()).floatValue());
                break;
            case 2:
                ((Q0) f10).q(i10, ((Long) entry.getValue()).longValue());
                break;
            case 3:
                ((Q0) f10).e(i10, ((Long) entry.getValue()).longValue());
                break;
            case 4:
                ((Q0) f10).p(i10, ((Integer) entry.getValue()).intValue());
                break;
            case 5:
                ((Q0) f10).m(i10, ((Long) entry.getValue()).longValue());
                break;
            case 6:
                ((Q0) f10).l(i10, ((Integer) entry.getValue()).intValue());
                break;
            case 7:
                ((Q0) f10).g(i10, ((Boolean) entry.getValue()).booleanValue());
                break;
            case 8:
                ((Q0) f10).f19162a.o(i10, (String) entry.getValue());
                break;
            case 9:
                ((Q0) f10).o(i10, entry.getValue(), V1.f19195c.a(entry.getValue().getClass()));
                break;
            case 10:
                ((Q0) f10).r(i10, entry.getValue(), V1.f19195c.a(entry.getValue().getClass()));
                break;
            case 11:
                ((Q0) f10).h(i10, (H0) entry.getValue());
                break;
            case 12:
                ((Q0) f10).d(i10, ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                ((Q0) f10).p(i10, ((Integer) entry.getValue()).intValue());
                break;
            case 14:
                ((Q0) f10).t(i10, ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                ((Q0) f10).u(i10, ((Long) entry.getValue()).longValue());
                break;
            case 16:
                ((Q0) f10).a(i10, ((Integer) entry.getValue()).intValue());
                break;
            case 17:
                ((Q0) f10).b(i10, ((Long) entry.getValue()).longValue());
                break;
        }
    }
}
