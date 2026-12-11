package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public abstract class Z3 extends C1 implements InterfaceC1023a4 {
    public static InterfaceC1023a4 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.mlkit.vision.text.aidls.ITextRecognizerCreator");
        return queryLocalInterface instanceof InterfaceC1023a4 ? (InterfaceC1023a4) queryLocalInterface : new Y3(iBinder);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1
    public final boolean d(int i5, Parcel parcel, Parcel parcel2) {
        if (i5 == 1) {
            O2.a M5 = O2.b.M(parcel.readStrongBinder());
            O1.a(parcel);
            IInterface newTextRecognizer = newTextRecognizer(M5);
            parcel2.writeNoException();
            if (newTextRecognizer == null) {
                parcel2.writeStrongBinder(null);
                return true;
            }
            parcel2.writeStrongBinder(((C1) newTextRecognizer).asBinder());
            return true;
        }
        if (i5 != 2) {
            return false;
        }
        O2.a M6 = O2.b.M(parcel.readStrongBinder());
        Parcelable.Creator<C1063f4> creator = C1063f4.CREATOR;
        int i6 = O1.f7728a;
        C1063f4 createFromParcel = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
        O1.a(parcel);
        IInterface newTextRecognizerWithOptions = newTextRecognizerWithOptions(M6, createFromParcel);
        parcel2.writeNoException();
        if (newTextRecognizerWithOptions == null) {
            parcel2.writeStrongBinder(null);
            return true;
        }
        parcel2.writeStrongBinder(((C1) newTextRecognizerWithOptions).asBinder());
        return true;
    }
}
