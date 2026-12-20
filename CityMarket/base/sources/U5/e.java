package U5;

import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e extends F5.b implements f {
    public e() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // F5.b
    public final boolean T3(int i10, Parcel parcel, Parcel parcel2) {
        switch (i10) {
            case 3:
                F5.c.d(parcel);
                break;
            case 4:
                F5.c.d(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                F5.c.d(parcel);
                break;
            case 7:
                F5.c.d(parcel);
                break;
            case 8:
                l lVar = (l) F5.c.a(parcel, l.CREATOR);
                F5.c.d(parcel);
                f3(lVar);
                break;
            case 9:
                F5.c.d(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
