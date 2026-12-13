package v0;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: v0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1367j implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16895a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f16895a) {
            case 0:
                return new C1369l(parcel);
            case 1:
                return new C1368k(parcel);
            default:
                return new C1348K(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        switch (this.f16895a) {
            case 0:
                return new C1369l[i9];
            case 1:
                return new C1368k[i9];
            default:
                return new C1348K[i9];
        }
    }
}
