package i3;

import X2.AbstractC0359z;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import g3.C1409v;

/* loaded from: classes.dex */
public final class b extends G2.a {
    public static final Parcelable.Creator<b> CREATOR = new C1409v(7);

    /* renamed from: S, reason: collision with root package name */
    public final int f10000S;

    /* renamed from: T, reason: collision with root package name */
    public final int f10001T;

    /* renamed from: U, reason: collision with root package name */
    public final Intent f10002U;

    public b(int i5, int i6, Intent intent) {
        this.f10000S = i5;
        this.f10001T = i6;
        this.f10002U = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f10000S);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f10001T);
        AbstractC0359z.g(parcel, 3, this.f10002U, i5);
        AbstractC0359z.m(parcel, l6);
    }
}
