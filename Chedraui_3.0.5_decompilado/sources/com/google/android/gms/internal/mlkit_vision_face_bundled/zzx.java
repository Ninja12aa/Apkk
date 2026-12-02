package com.google.android.gms.internal.mlkit_vision_face_bundled;

import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzx extends zzaa<Boolean> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzx(zzy zzyVar, String str, Boolean bool, boolean z) {
        super(zzyVar, str, bool, true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzaa
    final /* bridge */ /* synthetic */ Boolean zza(Object obj) {
        if (zze.zzc.matcher(obj).matches()) {
            return true;
        }
        if (!zze.zzd.matcher(obj).matches()) {
            String zzc = super.zzc();
            String str = (String) obj;
            StringBuilder sb = new StringBuilder(String.valueOf(zzc).length() + 28 + str.length());
            sb.append("Invalid boolean value for ");
            sb.append(zzc);
            sb.append(": ");
            sb.append(str);
            Log.e("PhenotypeFlag", sb.toString());
            return null;
        }
        return false;
    }
}
