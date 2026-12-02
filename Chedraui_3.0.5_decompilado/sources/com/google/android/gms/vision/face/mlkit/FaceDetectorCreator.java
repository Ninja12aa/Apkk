package com.google.android.gms.vision.face.mlkit;

import android.content.Context;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzlo;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzlt;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzlv;
import com.google.android.gms.vision.face.FaceDetectorV2Jni;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public class FaceDetectorCreator extends zzlv {
    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzlw
    public zzlt newFaceDetector(IObjectWrapper iObjectWrapper, zzlo zzloVar) throws RemoteException {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Context context = (Context) ObjectWrapper.unwrap(iObjectWrapper);
        zzb zzbVar = new zzb(context);
        try {
            System.loadLibrary("face_detector_v2_jni");
            zzbVar.zzb(zzloVar, null, SystemClock.elapsedRealtime() - elapsedRealtime);
            return new zza(context, zzloVar, new FaceDetectorV2Jni(), zzbVar);
        } catch (UnsatisfiedLinkError e) {
            Log.e("FaceDetectorCreator", "Failed to load library face_detector_v2_jni");
            zzbVar.zzb(zzloVar, "Failed to load library face_detector_v2_jni", SystemClock.elapsedRealtime() - elapsedRealtime);
            throw ((RemoteException) zze.zza("Failed to load library face_detector_v2_jni").initCause(e));
        }
    }
}
