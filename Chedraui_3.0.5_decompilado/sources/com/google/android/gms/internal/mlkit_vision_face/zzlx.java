package com.google.android.gms.internal.mlkit_vision_face;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* compiled from: com.google.android.gms:play-services-mlkit-face-detection@@16.2.0 */
/* loaded from: classes.dex */
public final class zzlx extends zza implements zzlz {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzlx(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.face.aidls.IFaceDetectorCreator");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face.zzlz
    public final zzlw zzd(IObjectWrapper iObjectWrapper, zzls zzlsVar) throws RemoteException {
        zzlw zzlwVar;
        Parcel zza = zza();
        zzc.zzb(zza, iObjectWrapper);
        zzc.zza(zza, zzlsVar);
        Parcel zzb = zzb(1, zza);
        IBinder readStrongBinder = zzb.readStrongBinder();
        if (readStrongBinder == null) {
            zzlwVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.face.aidls.IFaceDetector");
            if (queryLocalInterface instanceof zzlw) {
                zzlwVar = (zzlw) queryLocalInterface;
            } else {
                zzlwVar = new zzlw(readStrongBinder);
            }
        }
        zzb.recycle();
        return zzlwVar;
    }
}
