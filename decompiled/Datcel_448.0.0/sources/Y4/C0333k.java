package Y4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import v3.AbstractC1390a;

/* renamed from: Y4.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0333k extends AbstractC1390a {
    public static final Parcelable.Creator<C0333k> CREATOR = new C0325c(4);

    /* renamed from: a, reason: collision with root package name */
    public String f7987a;

    /* renamed from: b, reason: collision with root package name */
    public String f7988b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f7989c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f7990d;

    /* renamed from: e, reason: collision with root package name */
    public C0329g f7991e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f7987a, false);
        p8.a.L(parcel, 2, this.f7988b, false);
        p8.a.O(parcel, 3, this.f7989c, false);
        p8.a.O(parcel, 4, this.f7990d, false);
        p8.a.K(parcel, 5, this.f7991e, i9, false);
        p8.a.S(R8, parcel);
    }
}
