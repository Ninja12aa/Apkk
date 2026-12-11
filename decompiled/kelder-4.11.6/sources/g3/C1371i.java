package g3;

import X2.AbstractC0359z;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: g3.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1371i extends G2.a {
    public static final Parcelable.Creator<C1371i> CREATOR = new b3.j(28);

    /* renamed from: S, reason: collision with root package name */
    public final Bundle f9594S;

    public C1371i(Bundle bundle) {
        this.f9594S = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.a(parcel, 1, this.f9594S);
        AbstractC0359z.m(parcel, l6);
    }
}
