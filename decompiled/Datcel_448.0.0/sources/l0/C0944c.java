package l0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* renamed from: l0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0944c implements Parcelable {
    public static final Parcelable.Creator<C0944c> CREATOR = new com.google.android.material.datepicker.n(9);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f13897a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f13898b;

    public C0944c(Parcel parcel) {
        this.f13897a = parcel.createStringArrayList();
        this.f13898b = parcel.createTypedArrayList(C0943b.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeStringList(this.f13897a);
        parcel.writeTypedList(this.f13898b);
    }
}
