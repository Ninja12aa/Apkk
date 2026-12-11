package Y2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: Y2.j2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0449j2 extends R2.a implements InterfaceC0468l3 {
    public final I1 O(O2.b bVar, E5 e52) {
        I1 i12;
        Parcel K5 = K();
        AbstractC0589z.a(K5, bVar);
        K5.writeInt(1);
        e52.writeToParcel(K5, 0);
        Parcel L5 = L(K5, 1);
        IBinder readStrongBinder = L5.readStrongBinder();
        if (readStrongBinder == null) {
            i12 = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.text.internal.client.INativeTextRecognizer");
            i12 = queryLocalInterface instanceof I1 ? (I1) queryLocalInterface : new I1(readStrongBinder, "com.google.android.gms.vision.text.internal.client.INativeTextRecognizer", 4);
        }
        L5.recycle();
        return i12;
    }
}
