package l0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* renamed from: l0.N, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0931N implements Parcelable {
    public static final Parcelable.Creator<C0931N> CREATOR = new com.google.android.material.datepicker.n(11);

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f13794a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f13795b;

    /* renamed from: c, reason: collision with root package name */
    public C0943b[] f13796c;

    /* renamed from: d, reason: collision with root package name */
    public int f13797d;

    /* renamed from: e, reason: collision with root package name */
    public String f13798e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f13799f;

    /* renamed from: t, reason: collision with root package name */
    public ArrayList f13800t;

    /* renamed from: u, reason: collision with root package name */
    public ArrayList f13801u;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeStringList(this.f13794a);
        parcel.writeStringList(this.f13795b);
        parcel.writeTypedArray(this.f13796c, i9);
        parcel.writeInt(this.f13797d);
        parcel.writeString(this.f13798e);
        parcel.writeStringList(this.f13799f);
        parcel.writeTypedList(this.f13800t);
        parcel.writeTypedList(this.f13801u);
    }
}
