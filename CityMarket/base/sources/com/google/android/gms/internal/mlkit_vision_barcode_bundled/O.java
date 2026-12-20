package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class O extends B implements P {
    public O() {
        super("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.B
    public final boolean zza(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            zzd();
            parcel2.writeNoException();
        } else if (i10 == 2) {
            zzf();
            parcel2.writeNoException();
        } else if (i10 == 3) {
            A5.b bVarM3 = A5.b.a.M3(parcel.readStrongBinder());
            C2261g0 c2261g0 = (C2261g0) C2246d0.a(parcel, C2261g0.CREATOR);
            C2246d0.b(parcel);
            List listZzb = zzb(bVarM3, c2261g0);
            parcel2.writeNoException();
            parcel2.writeTypedList(listZzb);
        } else if (i10 == 4) {
            A5.b bVarM4 = A5.b.a.M3(parcel.readStrongBinder());
            C2261g0 c2261g1 = (C2261g0) C2246d0.a(parcel, C2261g0.CREATOR);
            E e10 = (E) C2246d0.a(parcel, E.CREATOR);
            C2246d0.b(parcel);
            List listZzc = zzc(bVarM4, c2261g1, e10);
            parcel2.writeNoException();
            parcel2.writeTypedList(listZzc);
        } else {
            if (i10 != 5) {
                return false;
            }
            G g10 = (G) C2246d0.a(parcel, G.CREATOR);
            C2246d0.b(parcel);
            zze(g10);
            parcel2.writeNoException();
        }
        return true;
    }
}
