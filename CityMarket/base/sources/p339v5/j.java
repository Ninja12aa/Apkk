package p339v5;

import F5.b;
import F5.c;
import android.os.IInterface;
import android.os.Parcel;
import p323u5.f;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j extends b implements IInterface {
    public j() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallStatusListener");
    }

    @Override // F5.b
    public final boolean T3(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 1) {
            return false;
        }
        f fVar = (f) c.a(parcel, f.CREATOR);
        c.d(parcel);
        d dVar = (d) this;
        dVar.f36635e.a(new c(dVar, fVar));
        return true;
    }
}
