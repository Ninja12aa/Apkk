package b3;

import U2.x;
import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class f extends G2.a {
    public static final Parcelable.Creator<f> CREATOR = new x(28);

    /* renamed from: S, reason: collision with root package name */
    public final ArrayList f6365S;

    /* renamed from: T, reason: collision with root package name */
    public final boolean f6366T;

    /* renamed from: U, reason: collision with root package name */
    public final boolean f6367U;

    public f(ArrayList arrayList, boolean z2, boolean z6) {
        this.f6365S = arrayList;
        this.f6366T = z2;
        this.f6367U = z6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.j(parcel, 1, Collections.unmodifiableList(this.f6365S));
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f6366T ? 1 : 0);
        AbstractC0359z.k(parcel, 3, 4);
        parcel.writeInt(this.f6367U ? 1 : 0);
        AbstractC0359z.m(parcel, l6);
    }
}
