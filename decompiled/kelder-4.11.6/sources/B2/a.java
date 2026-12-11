package B2;

import X2.AbstractC0359z;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class a extends G2.a {
    public static final Parcelable.Creator<a> CREATOR = new d(0);

    /* renamed from: S, reason: collision with root package name */
    public final Intent f325S;

    public a(Intent intent) {
        this.f325S = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.g(parcel, 1, this.f325S, i5);
        AbstractC0359z.m(parcel, l6);
    }
}
