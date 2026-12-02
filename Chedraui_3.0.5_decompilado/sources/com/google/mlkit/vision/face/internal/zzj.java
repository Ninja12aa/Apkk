package com.google.mlkit.vision.face.internal;

import com.google.android.gms.internal.mlkit_vision_face.zzhz;
import com.google.android.gms.internal.mlkit_vision_face.zzia;
import com.google.android.gms.internal.mlkit_vision_face.zzib;
import com.google.android.gms.internal.mlkit_vision_face.zzic;
import com.google.android.gms.internal.mlkit_vision_face.zzid;
import com.google.android.gms.internal.mlkit_vision_face.zzie;
import com.google.android.gms.internal.mlkit_vision_face.zzis;
import com.google.android.gms.internal.mlkit_vision_face.zzit;
import com.google.android.gms.internal.mlkit_vision_face.zziv;
import com.google.android.gms.internal.mlkit_vision_face.zzjk;
import com.google.android.gms.internal.mlkit_vision_face.zzky;
import com.google.android.gms.internal.mlkit_vision_face.zzla;
import com.google.android.gms.internal.mlkit_vision_face.zzld;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.vision.face.FaceDetectorOptions;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-mlkit-face-detection@@16.2.0 */
/* loaded from: classes2.dex */
public final class zzj {
    static final AtomicReference<String> zza = new AtomicReference<>();

    public static zzie zza(FaceDetectorOptions faceDetectorOptions) {
        zzic zzicVar;
        zzia zziaVar;
        zzid zzidVar;
        zzib zzibVar;
        zzhz zzhzVar = new zzhz();
        int zzd = faceDetectorOptions.zzd();
        if (zzd == 1) {
            zzicVar = zzic.NO_LANDMARKS;
        } else if (zzd == 2) {
            zzicVar = zzic.ALL_LANDMARKS;
        } else {
            zzicVar = zzic.UNKNOWN_LANDMARKS;
        }
        zzhzVar.zzd(zzicVar);
        int zzb = faceDetectorOptions.zzb();
        if (zzb == 1) {
            zziaVar = zzia.NO_CLASSIFICATIONS;
        } else if (zzb == 2) {
            zziaVar = zzia.ALL_CLASSIFICATIONS;
        } else {
            zziaVar = zzia.UNKNOWN_CLASSIFICATIONS;
        }
        zzhzVar.zza(zziaVar);
        int zze = faceDetectorOptions.zze();
        if (zze == 1) {
            zzidVar = zzid.FAST;
        } else if (zze == 2) {
            zzidVar = zzid.ACCURATE;
        } else {
            zzidVar = zzid.UNKNOWN_PERFORMANCE;
        }
        zzhzVar.zzf(zzidVar);
        int zzc = faceDetectorOptions.zzc();
        if (zzc == 1) {
            zzibVar = zzib.NO_CONTOURS;
        } else if (zzc == 2) {
            zzibVar = zzib.ALL_CONTOURS;
        } else {
            zzibVar = zzib.UNKNOWN_CONTOURS;
        }
        zzhzVar.zzb(zzibVar);
        zzhzVar.zzc(Boolean.valueOf(faceDetectorOptions.zzg()));
        zzhzVar.zze(Float.valueOf(faceDetectorOptions.zza()));
        return zzhzVar.zzk();
    }

    public static String zzb() {
        AtomicReference<String> atomicReference = zza;
        if (atomicReference.get() != null) {
            return atomicReference.get();
        }
        String str = true != zza.zzc(MlKitContext.getInstance().getApplicationContext()) ? "play-services-mlkit-face-detection" : "face-detection";
        atomicReference.set(str);
        return str;
    }

    public static void zzc(zzla zzlaVar, final boolean z, final zzis zzisVar) {
        zzlaVar.zzb(new zzky() { // from class: com.google.mlkit.vision.face.internal.zzi
            @Override // com.google.android.gms.internal.mlkit_vision_face.zzky
            public final zzld zza() {
                boolean z2 = z;
                zzis zzisVar2 = zzisVar;
                zziv zzivVar = new zziv();
                zzivVar.zze(Boolean.valueOf(z2));
                zzjk zzjkVar = new zzjk();
                zzjkVar.zzb(zzisVar2);
                zzivVar.zzg(zzjkVar.zzc());
                return zzld.zzd(zzivVar);
            }
        }, zzit.ON_DEVICE_FACE_LOAD);
    }
}
