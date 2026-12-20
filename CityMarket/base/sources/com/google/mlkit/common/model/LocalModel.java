package com.google.mlkit.common.model;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_common.C2067h7;
import com.google.android.gms.internal.mlkit_common.H5;
import java.util.Arrays;
import p275r5.C3246o;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public class LocalModel {
    private final String zza;
    private final String zzb;
    private final Uri zzc;
    private final boolean zzd;

    /* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
    public static class Builder {
        private String zza = null;
        private String zzb = null;
        private Uri zzc = null;
        private boolean zzd = false;

        @NonNull
        public LocalModel build() {
            String str = this.zza;
            boolean z10 = true;
            if ((str == null || this.zzb != null || this.zzc != null) && ((str != null || this.zzb == null || this.zzc != null) && (str != null || this.zzb != null || this.zzc == null))) {
                z10 = false;
            }
            C3247p.a("Set one of filePath, assetFilePath and URI.", z10);
            return new LocalModel(this.zza, this.zzb, this.zzc, this.zzd, null);
        }

        @NonNull
        public Builder setAbsoluteFilePath(@NonNull String str) {
            C3247p.f(str, "Model Source file path can not be empty");
            boolean z10 = false;
            if (this.zzb == null && this.zzc == null && !this.zzd) {
                z10 = true;
            }
            C3247p.a("A local model source is from absolute file path, asset file path or URI, you can only set one of them.", z10);
            this.zza = str;
            return this;
        }

        @NonNull
        public Builder setAbsoluteManifestFilePath(@NonNull String str) {
            C3247p.f(str, "Manifest file path can not be empty");
            boolean z10 = false;
            if (this.zzb == null && this.zzc == null && (this.zza == null || this.zzd)) {
                z10 = true;
            }
            C3247p.a("A local model source is from absolute file path, asset file path or URI, you can only set one of them.", z10);
            this.zza = str;
            this.zzd = true;
            return this;
        }

        @NonNull
        public Builder setAssetFilePath(@NonNull String str) {
            C3247p.f(str, "Model Source file path can not be empty");
            boolean z10 = false;
            if (this.zza == null && this.zzc == null && !this.zzd) {
                z10 = true;
            }
            C3247p.a("A local model source is from absolute file path, asset file path or URI, you can only set one of them.", z10);
            this.zzb = str;
            return this;
        }

        @NonNull
        public Builder setAssetManifestFilePath(@NonNull String str) {
            C3247p.f(str, "Manifest file path can not be empty");
            boolean z10 = false;
            if (this.zza == null && this.zzc == null && (this.zzb == null || this.zzd)) {
                z10 = true;
            }
            C3247p.a("A local model source is from absolute file path, asset file path or URI, you can only set one of them.", z10);
            this.zzb = str;
            this.zzd = true;
            return this;
        }

        @NonNull
        public Builder setUri(@NonNull Uri uri) {
            boolean z10 = false;
            if (this.zza == null && this.zzb == null) {
                z10 = true;
            }
            C3247p.a("A local model source is from absolute file path, asset file path or URI, you can only set one of them.", z10);
            this.zzc = uri;
            return this;
        }
    }

    public /* synthetic */ LocalModel(String str, String str2, Uri uri, boolean z10, zzc zzcVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = uri;
        this.zzd = z10;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LocalModel)) {
            return false;
        }
        LocalModel localModel = (LocalModel) obj;
        return C3246o.a(this.zza, localModel.zza) && C3246o.a(this.zzb, localModel.zzb) && C3246o.a(this.zzc, localModel.zzc) && this.zzd == localModel.zzd;
    }

    public String getAbsoluteFilePath() {
        return this.zza;
    }

    public String getAssetFilePath() {
        return this.zzb;
    }

    public Uri getUri() {
        return this.zzc;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb, this.zzc, Boolean.valueOf(this.zzd)});
    }

    public boolean isManifestFile() {
        return this.zzd;
    }

    @NonNull
    public String toString() {
        C2067h7 c2067h7 = new C2067h7(getClass().getSimpleName(), null);
        c2067h7.a(this.zza, "absoluteFilePath");
        c2067h7.a(this.zzb, "assetFilePath");
        c2067h7.a(this.zzc, "uri");
        String strValueOf = String.valueOf(this.zzd);
        H5 h10 = new H5(null);
        c2067h7.f18825c.f18808c = h10;
        c2067h7.f18825c = h10;
        h10.f18807b = strValueOf;
        h10.f18806a = "isManifestFile";
        return c2067h7.toString();
    }
}
