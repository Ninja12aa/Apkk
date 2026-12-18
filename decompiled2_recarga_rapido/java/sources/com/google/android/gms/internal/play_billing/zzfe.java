package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
public final class zzfe extends zzfd {
    private final byte[] zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzfe(byte[] bArr) {
        super(null);
        this.zzb = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final byte zza(int i) {
        return this.zzb[i];
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    protected final int zzc(int i, int i2, int i3) {
        return zzgm.zzb(i, this.zzb, 0, i3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final int zzd() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final zzfg zze(int i, int i2) {
        byte[] bArr = this.zzb;
        int zzj = zzj(0, i2, bArr.length);
        return zzj == 0 ? zzfg.zza : new zzfa(bArr, 0, zzj);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    protected final void zzf(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zzb, 0, bArr, 0, i3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final void zzg(zzex zzexVar) throws IOException {
        byte[] bArr = this.zzb;
        ((zzfl) zzexVar).zzc(bArr, 0, bArr.length);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final boolean zzh(zzfg zzfgVar) {
        boolean z = zzfgVar instanceof zzfe;
        if (z) {
            return Arrays.equals(this.zzb, ((zzfe) zzfgVar).zzb);
        }
        boolean z2 = zzfgVar instanceof zzfa;
        if (z2) {
            byte[] bArr = this.zzb;
            int zzd = zzfgVar.zzd();
            int length = bArr.length;
            if (length > zzd) {
                throw new IllegalArgumentException("Length too large: " + length + length);
            }
            if (length <= zzfgVar.zzd()) {
                if (z) {
                    return zzfg.zzl(bArr, 0, ((zzfe) zzfgVar).zzb, 0, length);
                }
                if (z2) {
                    zzfa zzfaVar = (zzfa) zzfgVar;
                    return zzfg.zzl(bArr, 0, zzfa.zzi(zzfaVar), zzfa.zzb(zzfaVar), length);
                }
                return zzfgVar.zze(0, length).equals(zze(0, length));
            }
            throw new IllegalArgumentException("Ran off end of other: 0, " + length + ", " + zzfgVar.zzd());
        }
        return zzfgVar.zzh(this);
    }
}
