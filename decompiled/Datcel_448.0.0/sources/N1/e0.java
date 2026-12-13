package N1;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class e0 implements Parcelable {
    public static final Parcelable.Creator<e0> CREATOR = new J3.Y(26);

    /* renamed from: a, reason: collision with root package name */
    public int f4548a;

    /* renamed from: b, reason: collision with root package name */
    public int f4549b;

    /* renamed from: c, reason: collision with root package name */
    public int f4550c;

    /* renamed from: d, reason: collision with root package name */
    public int[] f4551d;

    /* renamed from: e, reason: collision with root package name */
    public int f4552e;

    /* renamed from: f, reason: collision with root package name */
    public int[] f4553f;

    /* renamed from: t, reason: collision with root package name */
    public ArrayList f4554t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f4555u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f4556v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f4557w;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.f4548a);
        parcel.writeInt(this.f4549b);
        parcel.writeInt(this.f4550c);
        if (this.f4550c > 0) {
            parcel.writeIntArray(this.f4551d);
        }
        parcel.writeInt(this.f4552e);
        if (this.f4552e > 0) {
            parcel.writeIntArray(this.f4553f);
        }
        parcel.writeInt(this.f4555u ? 1 : 0);
        parcel.writeInt(this.f4556v ? 1 : 0);
        parcel.writeInt(this.f4557w ? 1 : 0);
        parcel.writeList(this.f4554t);
    }
}
