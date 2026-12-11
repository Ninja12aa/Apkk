package i3;

import E2.z;
import H.k;
import android.os.Parcel;

/* loaded from: classes.dex */
public abstract class c extends R2.b {
    @Override // R2.b
    public final boolean J(int i5, Parcel parcel, Parcel parcel2) {
        switch (i5) {
            case 3:
                R2.c.d(parcel);
                break;
            case 4:
                R2.c.d(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                R2.c.d(parcel);
                break;
            case 7:
                R2.c.d(parcel);
                break;
            case 8:
                g gVar = (g) R2.c.a(parcel, g.CREATOR);
                R2.c.d(parcel);
                z zVar = (z) this;
                zVar.f1411e.post(new k(zVar, gVar));
                break;
            case 9:
                R2.c.d(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
