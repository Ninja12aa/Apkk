package X5;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class C extends p291s5.a {
    public static final Parcelable.Creator<C> CREATOR = new D();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f9430b;

    private C() {
    }

    public C(String str, Bundle bundle) {
        this.f9429a = str;
        this.f9430b = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 2, this.f9429a);
        p291s5.c.a(parcel, 3, this.f9430b);
        p291s5.c.q(iP, parcel);
    }
}
