package g;

import X2.u;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: g.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0997a implements Parcelable {
    public static final Parcelable.Creator<C0997a> CREATOR = new u(28);

    /* renamed from: H, reason: collision with root package name */
    public final int f7579H;

    /* renamed from: L, reason: collision with root package name */
    public final Intent f7580L;

    public C0997a(Intent intent, int i6) {
        this.f7579H = i6;
        this.f7580L = intent;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ActivityResult{resultCode=");
        int i6 = this.f7579H;
        if (i6 != -1) {
            if (i6 != 0) {
                str = String.valueOf(i6);
            } else {
                str = "RESULT_CANCELED";
            }
        } else {
            str = "RESULT_OK";
        }
        sb.append(str);
        sb.append(", data=");
        sb.append(this.f7580L);
        sb.append('}');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int i7;
        G5.i.f("dest", parcel);
        parcel.writeInt(this.f7579H);
        Intent intent = this.f7580L;
        if (intent == null) {
            i7 = 0;
        } else {
            i7 = 1;
        }
        parcel.writeInt(i7);
        if (intent != null) {
            intent.writeToParcel(parcel, i6);
        }
    }
}
