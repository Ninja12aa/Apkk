package n3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.datepicker.n;
import v3.AbstractC1390a;

/* renamed from: n3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1006a extends AbstractC1390a {
    public static final Parcelable.Creator<C1006a> CREATOR = new n(17);

    /* renamed from: a, reason: collision with root package name */
    public final int f14345a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f14346b;

    /* renamed from: c, reason: collision with root package name */
    public final long f14347c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f14348d;

    public C1006a(int i9, boolean z8, long j9, boolean z9) {
        this.f14345a = i9;
        this.f14346b = z8;
        this.f14347c = j9;
        this.f14348d = z9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f14345a);
        p8.a.Q(parcel, 2, 4);
        parcel.writeInt(this.f14346b ? 1 : 0);
        p8.a.Q(parcel, 3, 8);
        parcel.writeLong(this.f14347c);
        p8.a.Q(parcel, 4, 4);
        parcel.writeInt(this.f14348d ? 1 : 0);
        p8.a.S(R8, parcel);
    }
}
