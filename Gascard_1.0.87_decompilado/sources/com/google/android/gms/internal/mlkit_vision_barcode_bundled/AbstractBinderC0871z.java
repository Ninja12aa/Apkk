package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC0871z extends AbstractBinderC0859t implements A {
    public static A asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
        if (queryLocalInterface instanceof A) {
            return (A) queryLocalInterface;
        }
        return new C0869y(iBinder);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractBinderC0859t
    public final boolean c(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            F2.a r6 = F2.b.r(parcel.readStrongBinder());
            C0861u c0861u = (C0861u) E.a(parcel, C0861u.CREATOR);
            E.b(parcel);
            IInterface newBarcodeScanner = newBarcodeScanner(r6, c0861u);
            parcel2.writeNoException();
            if (newBarcodeScanner == null) {
                parcel2.writeStrongBinder(null);
                return true;
            }
            parcel2.writeStrongBinder(((AbstractBinderC0859t) newBarcodeScanner).asBinder());
            return true;
        }
        return false;
    }
}
