package Q5;

import android.graphics.Bitmap;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import p275r5.C3247p;

/* JADX INFO: renamed from: Q5.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1016d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static I5.x f6228a;

    private C1016d() {
    }

    @NonNull
    public static C1015c a(@NonNull String str) {
        C3247p.i(str, "assetName must not be null");
        try {
            I5.x xVar = f6228a;
            C3247p.i(xVar, "IBitmapDescriptorFactory is not initialized");
            return new C1015c(xVar.J2(str));
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @NonNull
    public static C1015c b(@NonNull Bitmap bitmap) {
        C3247p.i(bitmap, "image must not be null");
        try {
            I5.x xVar = f6228a;
            C3247p.i(xVar, "IBitmapDescriptorFactory is not initialized");
            return new C1015c(xVar.z0(bitmap));
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }
}
