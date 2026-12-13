package k3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import com.google.android.material.datepicker.n;
import java.util.ArrayList;
import v3.AbstractC1390a;

/* renamed from: k3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0908c extends AbstractC1390a {
    public static final Parcelable.Creator<C0908c> CREATOR = new n(6);

    /* renamed from: a, reason: collision with root package name */
    public final int f13677a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f13678b;

    public C0908c(int i9, ArrayList arrayList) {
        this.f13677a = i9;
        D.g(arrayList);
        this.f13678b = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f13677a);
        p8.a.O(parcel, 2, this.f13678b, false);
        p8.a.S(R8, parcel);
    }
}
