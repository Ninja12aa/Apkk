package com.google.barhopper.deeplearning;

import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.internal.mlkit_vision_barcode.zzns;
import com.google.android.gms.internal.mlkit_vision_barcode.zzon;
import com.google.android.gms.internal.mlkit_vision_barcode.zzos;
import com.google.android.gms.internal.mlkit_vision_barcode.zzps;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrk;

/* loaded from: classes2.dex */
public final class BarcodeDetectorClientOptions extends zzon<BarcodeDetectorClientOptions, zzh> implements zzps {
    private static final BarcodeDetectorClientOptions zzq;
    private int zzb;
    private zzf zzj;
    private zzrk zzm;
    private String zze = "";
    private zzns zzf = zzns.zzb;
    private int zzg = 10;
    private float zzh = 0.5f;
    private float zzi = 0.05f;
    private zzos zzk = zzon.zzm();
    private int zzl = 1;
    private int zzn = 320;
    private int zzo = 4;
    private int zzp = 2;

    static {
        BarcodeDetectorClientOptions barcodeDetectorClientOptions = new BarcodeDetectorClientOptions();
        zzq = barcodeDetectorClientOptions;
        zzon.zzj(BarcodeDetectorClientOptions.class, barcodeDetectorClientOptions);
    }

    private BarcodeDetectorClientOptions() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzon
    @RecentlyNonNull
    protected final Object zzb(int i10, @RecentlyNonNull Object obj, @RecentlyNonNull Object obj2) {
        int i11 = i10 - 1;
        return i11 != 2 ? i11 != 3 ? i11 != 4 ? zzq : new zzh(null) : new BarcodeDetectorClientOptions() : zzon.zzk(zzq, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0001\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဋ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ဉ\u0005\u0007\u0013\bင\u0006\tဉ\u0007\nင\b\u000bင\t\fင\n", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp"});
    }
}
