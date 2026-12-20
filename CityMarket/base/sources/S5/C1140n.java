package S5;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: S5.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1140n extends p291s5.a {
    public static final Parcelable.Creator<C1140n> CREATOR = new C1147o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f7449a;

    public C1140n(Bundle bundle) {
        this.f7449a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.a(parcel, 1, this.f7449a);
        p291s5.c.q(iP, parcel);
    }
}
