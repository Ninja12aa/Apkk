package Y5;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends p291s5.a {
    public static final Parcelable.Creator<a> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9905c;

    private a() {
    }

    public a(String str, int i10, boolean z10) {
        this.f9903a = str;
        this.f9904b = i10;
        this.f9905c = z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.j(parcel, 1, this.f9903a);
        c.o(parcel, 2, 4);
        parcel.writeInt(this.f9904b);
        c.o(parcel, 3, 4);
        parcel.writeInt(this.f9905c ? 1 : 0);
        c.q(iP, parcel);
    }
}
