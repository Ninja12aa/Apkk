package com.google.mlkit.vision.barcode;

import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.internal.Objects;
import com.google.mlkit.vision.barcode.Barcode;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public class BarcodeScannerOptions {
    private final int zza;
    private final Executor zzb;

    public static class Builder {
        private int zza = 0;
        private Executor zzb;

        public BarcodeScannerOptions build() {
            return new BarcodeScannerOptions(this.zza, this.zzb, null);
        }

        public Builder setBarcodeFormats(@Barcode.BarcodeFormat int i10, @RecentlyNonNull @Barcode.BarcodeFormat int... iArr) {
            this.zza = i10;
            if (iArr != null) {
                for (int i11 : iArr) {
                    this.zza = i11 | this.zza;
                }
            }
            return this;
        }

        public Builder setExecutor(@RecentlyNonNull Executor executor) {
            this.zzb = executor;
            return this;
        }
    }

    /* synthetic */ BarcodeScannerOptions(int i10, Executor executor, zza zzaVar) {
        this.zza = i10;
        this.zzb = executor;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof BarcodeScannerOptions) && this.zza == ((BarcodeScannerOptions) obj).zza;
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.zza));
    }

    public final int zza() {
        return this.zza;
    }

    @RecentlyNullable
    public final Executor zzb() {
        return this.zzb;
    }
}
