package Q5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<D> CREATOR = new M();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f6208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f6209b;

    public D(int i10) {
        Parcelable.Creator<C> creator = C.CREATOR;
        C.a aVar = new C.a((K) null);
        aVar.f6204b = i10;
        aVar.f6205c = i10;
        this.f6208a = new C(aVar.f6203a, aVar.f6204b, aVar.f6205c, aVar.f6206d, aVar.f6207e);
        this.f6209b = 1.0d;
    }

    public D(int i10, double d10) {
        if (d10 <= 0.0d) {
            throw new IllegalArgumentException("A style must be applied to some segments on a polyline.");
        }
        Parcelable.Creator<C> creator = C.CREATOR;
        C.a aVar = new C.a((K) null);
        aVar.f6204b = i10;
        aVar.f6205c = i10;
        this.f6208a = new C(aVar.f6203a, aVar.f6204b, aVar.f6205c, aVar.f6206d, aVar.f6207e);
        this.f6209b = d10;
    }

    public D(@NonNull C c10) {
        this.f6208a = c10;
        this.f6209b = 1.0d;
    }

    public D(@NonNull C c10, double d10) {
        if (d10 <= 0.0d) {
            throw new IllegalArgumentException("A style must be applied to some segments on a polyline.");
        }
        this.f6208a = c10;
        this.f6209b = d10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.i(parcel, 2, this.f6208a, i10);
        p291s5.c.o(parcel, 3, 8);
        parcel.writeDouble(this.f6209b);
        p291s5.c.q(iP, parcel);
    }
}
