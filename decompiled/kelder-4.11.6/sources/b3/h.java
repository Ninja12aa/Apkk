package b3;

import U2.x;
import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public final class h extends G2.a {
    public static final Parcelable.Creator<h> CREATOR = new x(29);

    /* renamed from: S, reason: collision with root package name */
    public final Status f6369S;

    /* renamed from: T, reason: collision with root package name */
    public final i f6370T;

    public h(Status status, i iVar) {
        this.f6369S = status;
        this.f6370T = iVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.g(parcel, 1, this.f6369S, i5);
        AbstractC0359z.g(parcel, 2, this.f6370T, i5);
        AbstractC0359z.m(parcel, l6);
    }
}
