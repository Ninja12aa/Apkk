package s3;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import o3.s;
import v3.AbstractC1390a;

/* renamed from: s3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1236a extends AbstractC1390a {
    public static final Parcelable.Creator<C1236a> CREATOR = new s(17);

    /* renamed from: a, reason: collision with root package name */
    public final int f15991a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15992b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f15993c;

    public C1236a(int i9, int i10, Bundle bundle) {
        this.f15991a = i9;
        this.f15992b = i10;
        this.f15993c = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f15991a);
        p8.a.Q(parcel, 2, 4);
        parcel.writeInt(this.f15992b);
        p8.a.E(parcel, 3, this.f15993c, false);
        p8.a.S(R8, parcel);
    }
}
