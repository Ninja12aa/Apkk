package X2;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import e3.C1308c;

/* renamed from: X2.i4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0263i4 {

    /* renamed from: a, reason: collision with root package name */
    public static V2.u f3939a;

    public static C1308c a(String str) {
        F2.C.i(str, "assetName must not be null");
        try {
            V2.u uVar = f3939a;
            F2.C.i(uVar, "IBitmapDescriptorFactory is not initialized");
            V2.s sVar = (V2.s) uVar;
            Parcel K5 = sVar.K();
            K5.writeString(str);
            Parcel f6 = sVar.f(K5, 2);
            O2.a M5 = O2.b.M(f6.readStrongBinder());
            f6.recycle();
            return new C1308c(M5);
        } catch (RemoteException e6) {
            throw new e3.x(e6);
        }
    }

    public static C1308c b(Bitmap bitmap) {
        F2.C.i(bitmap, "image must not be null");
        try {
            V2.u uVar = f3939a;
            F2.C.i(uVar, "IBitmapDescriptorFactory is not initialized");
            V2.s sVar = (V2.s) uVar;
            Parcel K5 = sVar.K();
            V2.r.c(K5, bitmap);
            Parcel f6 = sVar.f(K5, 6);
            O2.a M5 = O2.b.M(f6.readStrongBinder());
            f6.recycle();
            return new C1308c(M5);
        } catch (RemoteException e6) {
            throw new e3.x(e6);
        }
    }
}
