package p243p5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f34452a = new s(new t());

    private s(Parcelable.Creator creator) {
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iDataPosition = parcel.dataPosition();
        if (parcel.readInt() == -204102970) {
            return t.a(parcel);
        }
        parcel.setDataPosition(iDataPosition - 4);
        return c.f34409d;
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i10) {
        return new c[i10];
    }
}
