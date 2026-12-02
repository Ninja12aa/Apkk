package O2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0184d extends H2.a implements InterfaceC0204f {
    /* JADX WARN: Multi-variable type inference failed */
    public final C0174c s(F2.b bVar, C0164b c0164b) {
        C0174c aVar;
        Parcel o6 = o();
        int i6 = AbstractC0383x.f3125a;
        o6.writeStrongBinder(bVar);
        o6.writeInt(1);
        c0164b.writeToParcel(o6, 0);
        Parcel p6 = p(o6, 1);
        IBinder readStrongBinder = p6.readStrongBinder();
        if (readStrongBinder == null) {
            aVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
            if (queryLocalInterface instanceof C0174c) {
                aVar = (C0174c) queryLocalInterface;
            } else {
                aVar = new H2.a(readStrongBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", 5);
            }
        }
        p6.recycle();
        return aVar;
    }
}
