package t3;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import o4.AbstractC1032b;

/* renamed from: t3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1270c implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16266a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f16266a) {
            case 0:
                int Y3 = AbstractC1032b.Y(parcel);
                Intent intent = null;
                while (parcel.dataPosition() < Y3) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        AbstractC1032b.W(readInt, parcel);
                    } else {
                        intent = (Intent) AbstractC1032b.j(parcel, readInt, Intent.CREATOR);
                    }
                }
                AbstractC1032b.p(Y3, parcel);
                return new C1268a(intent);
            default:
                return new h(parcel.readStrongBinder());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i9) {
        switch (this.f16266a) {
            case 0:
                return new C1268a[i9];
            default:
                return new h[i9];
        }
    }
}
