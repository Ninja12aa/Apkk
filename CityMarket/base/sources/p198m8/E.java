package p198m8;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.O1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.X1;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class E extends AbstractC2272i1 implements O1 {
    private static final E zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";
    private String zzl = "";
    private String zzm = "";
    private String zzn = "";
    private String zzo = "";
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";

    static {
        E e10 = new E();
        zzb = e10;
        AbstractC2272i1.j(E.class, e10);
    }

    private E() {
    }

    public static E u() {
        return zzb;
    }

    public final String A() {
        return this.zze;
    }

    public final String B() {
        return this.zzp;
    }

    public final String C() {
        return this.zzf;
    }

    public final String D() {
        return this.zzi;
    }

    public final String E() {
        return this.zzo;
    }

    public final String F() {
        return this.zzr;
    }

    public final String G() {
        return this.zzh;
    }

    public final String H() {
        return this.zzn;
    }

    public final String I() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0004\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဈ\u0007\tဈ\b\nဈ\t\u000bဈ\n\fဈ\u000b\rဈ\f\u000eဈ\r", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr"});
        }
        if (i11 == 3) {
            return new E();
        }
        C3102b c3102b = null;
        if (i11 == 4) {
            return new D(c3102b);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final String v() {
        return this.zzk;
    }

    public final String w() {
        return this.zzl;
    }

    public final String x() {
        return this.zzj;
    }

    public final String y() {
        return this.zzm;
    }

    public final String z() {
        return this.zzq;
    }
}
