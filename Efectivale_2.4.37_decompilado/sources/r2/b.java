package r2;

import android.os.Parcel;
import com.google.android.gms.signin.internal.zae;
import com.google.android.gms.signin.internal.zak;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b extends f2.b implements zae {
    public b() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // f2.b
    protected final boolean D0(int i6, Parcel parcel, Parcel parcel2, int i7) {
        switch (i6) {
            case 3:
                f2.c.b(parcel);
                break;
            case 4:
                f2.c.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                f2.c.b(parcel);
                break;
            case 7:
                f2.c.b(parcel);
                break;
            case 8:
                zak zakVar = (zak) f2.c.a(parcel, zak.CREATOR);
                f2.c.b(parcel);
                w(zakVar);
                break;
            case 9:
                f2.c.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
