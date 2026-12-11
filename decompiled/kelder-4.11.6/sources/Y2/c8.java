package Y2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class c8 extends R2.a implements e8 {
    public final b8 O(O2.b bVar) {
        b8 b8Var;
        Parcel K5 = K();
        AbstractC0589z.a(K5, bVar);
        Parcel L5 = L(K5, 1);
        IBinder readStrongBinder = L5.readStrongBinder();
        if (readStrongBinder == null) {
            b8Var = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.text.aidls.ITextRecognizer");
            b8Var = queryLocalInterface instanceof b8 ? (b8) queryLocalInterface : new b8(readStrongBinder);
        }
        L5.recycle();
        return b8Var;
    }

    public final b8 P(O2.b bVar, j8 j8Var) {
        b8 b8Var;
        Parcel K5 = K();
        AbstractC0589z.a(K5, bVar);
        K5.writeInt(1);
        j8Var.writeToParcel(K5, 0);
        Parcel L5 = L(K5, 2);
        IBinder readStrongBinder = L5.readStrongBinder();
        if (readStrongBinder == null) {
            b8Var = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.text.aidls.ITextRecognizer");
            b8Var = queryLocalInterface instanceof b8 ? (b8) queryLocalInterface : new b8(readStrongBinder);
        }
        L5.recycle();
        return b8Var;
    }
}
