package com.google.android.gms.internal.play_billing;

import java.io.IOException;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
public final class zzfa extends zzfd {
    private final byte[] zzb;
    private final int zzc;
    private final int zzd;

    public zzfa(byte[] bArr, int i, int i2) {
        super(null);
        zzj(i, i + i2, bArr.length);
        this.zzb = bArr;
        this.zzc = i;
        this.zzd = i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final byte zza(int i) {
        return this.zzb[this.zzc + i];
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    protected final int zzc(int i, int i2, int i3) {
        return zzgm.zzb(i, this.zzb, this.zzc, i3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final zzfg zze(int i, int i2) {
        int zzj = zzj(i, i2, this.zzd);
        return zzj == 0 ? zzfg.zza : new zzfa(this.zzb, this.zzc + i, zzj);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    protected final void zzf(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zzb, this.zzc, bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final void zzg(zzex zzexVar) throws IOException {
        ((zzfl) zzexVar).zzc(this.zzb, this.zzc, this.zzd);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfg
    public final boolean zzh(zzfg zzfgVar) {
        byte[] bArr;
        boolean z = zzfgVar instanceof zzfe;
        if (z || (zzfgVar instanceof zzfa)) {
            int i = this.zzd;
            if (i > zzfgVar.zzd()) {
                throw new IllegalArgumentException("Length too large: " + i + i);
            }
            if (i > zzfgVar.zzd()) {
                throw new IllegalArgumentException("Ran off end of other: 0, " + i + ", " + zzfgVar.zzd());
            }
            if (z) {
                byte[] bArr2 = this.zzb;
                int i2 = this.zzc;
                bArr = ((zzfe) zzfgVar).zzb;
                return zzfg.zzl(bArr2, i2, bArr, 0, i);
            }
            if (zzfgVar instanceof zzfa) {
                zzfa zzfaVar = (zzfa) zzfgVar;
                return zzfg.zzl(this.zzb, this.zzc, zzfaVar.zzb, zzfaVar.zzc, i);
            }
            zzfg zze = zzfgVar.zze(0, i);
            int i3 = this.zzc;
            return zze.equals(zze(i3, i + i3));
        }
        return zzfgVar.zzh(this);
    }
}
