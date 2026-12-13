package M3;

import J3.Y;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.s;
import java.util.ArrayList;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class e extends AbstractC1390a implements s {
    public static final Parcelable.Creator<e> CREATOR = new Y(21);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f4374a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4375b;

    public e(String str, ArrayList arrayList) {
        this.f4374a = arrayList;
        this.f4375b = str;
    }

    @Override // com.google.android.gms.common.api.s
    public final Status getStatus() {
        return this.f4375b != null ? Status.f9974e : Status.f9978v;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.M(parcel, 1, this.f4374a);
        p8.a.L(parcel, 2, this.f4375b, false);
        p8.a.S(R8, parcel);
    }
}
