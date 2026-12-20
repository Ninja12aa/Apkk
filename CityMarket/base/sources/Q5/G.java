package Q5;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class G extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<G> CREATOR = new Q();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I5.s f6214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f6216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f6218e;

    public G() {
        this.f6215b = true;
        this.f6217d = true;
        this.f6218e = 0.0f;
    }

    public G(IBinder iBinder, boolean z10, float f10, boolean z11, float f11) {
        I5.s qVar;
        this.f6215b = true;
        this.f6217d = true;
        this.f6218e = 0.0f;
        int i10 = I5.r.f2923e;
        if (iBinder == null) {
            qVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ITileProviderDelegate");
            qVar = iInterfaceQueryLocalInterface instanceof I5.s ? (I5.s) iInterfaceQueryLocalInterface : new I5.q(iBinder);
        }
        this.f6214a = qVar;
        if (qVar != null) {
            new O(this);
        }
        this.f6215b = z10;
        this.f6216c = f10;
        this.f6217d = z11;
        this.f6218e = f11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        I5.s sVar = this.f6214a;
        p291s5.c.e(parcel, 2, sVar == null ? null : sVar.asBinder());
        boolean z10 = this.f6215b;
        p291s5.c.o(parcel, 3, 4);
        parcel.writeInt(z10 ? 1 : 0);
        float f10 = this.f6216c;
        p291s5.c.o(parcel, 4, 4);
        parcel.writeFloat(f10);
        boolean z11 = this.f6217d;
        p291s5.c.o(parcel, 5, 4);
        parcel.writeInt(z11 ? 1 : 0);
        float f11 = this.f6218e;
        p291s5.c.o(parcel, 6, 4);
        parcel.writeFloat(f11);
        p291s5.c.q(iP, parcel);
    }
}
