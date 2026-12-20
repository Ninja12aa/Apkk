package T6;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.G0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.O1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.X1;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends AbstractC2272i1 implements O1 {
    private static final e zzb;
    private int zzd;
    private String zze = "";
    private H0 zzf;
    private String zzg;
    private H0 zzh;
    private float zzi;
    private float zzj;
    private float zzk;
    private float zzl;
    private int zzm;

    static {
        e eVar = new e();
        zzb = eVar;
        AbstractC2272i1.j(e.class, eVar);
    }

    private e() {
        G0 g10 = H0.f19146b;
        this.zzf = g10;
        this.zzg = "";
        this.zzh = g10;
        this.zzi = 0.25f;
        this.zzj = 0.25f;
        this.zzk = 0.5f;
        this.zzl = 0.85f;
        this.zzm = 1;
    }

    public static C1233d t() {
        return (C1233d) zzb.d();
    }

    public static /* synthetic */ void v(e eVar, H0 h10) {
        h10.getClass();
        eVar.zzd |= 2;
        eVar.zzf = h10;
    }

    public static /* synthetic */ void w(e eVar, H0 h10) {
        h10.getClass();
        eVar.zzd |= 8;
        eVar.zzh = h10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0004\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ည\u0003\u0005ခ\u0004\u0006ခ\u0005\u0007ခ\u0006\bခ\u0007\tင\b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i11 == 3) {
            return new e();
        }
        C1232c c1232c = null;
        if (i11 == 4) {
            return new C1233d(c1232c);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
