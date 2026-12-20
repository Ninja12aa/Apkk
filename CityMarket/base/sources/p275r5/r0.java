package p275r5;

import A5.b;
import H5.n;
import H5.o;
import android.os.Parcel;
import p227o5.u;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r0 extends n implements s0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f35645e = 0;

    public r0() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    @Override // H5.n
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 == 1) {
            b bVarZzd = ((u) this).zzd();
            parcel2.writeNoException();
            o.b(parcel2, bVarZzd);
        } else {
            if (i10 != 2) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(((u) this).f33918f);
        }
        return true;
    }
}
