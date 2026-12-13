package u8;

import android.os.Parcel;
import android.os.Parcelable;
import o3.s;
import pub.devrel.easypermissions.AppSettingsDialogHolderActivity;

/* loaded from: classes.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new s(22);

    /* renamed from: a, reason: collision with root package name */
    public final int f16718a;

    /* renamed from: b, reason: collision with root package name */
    public final String f16719b;

    /* renamed from: c, reason: collision with root package name */
    public final String f16720c;

    /* renamed from: d, reason: collision with root package name */
    public final String f16721d;

    /* renamed from: e, reason: collision with root package name */
    public final String f16722e;

    /* renamed from: f, reason: collision with root package name */
    public final int f16723f;

    /* renamed from: t, reason: collision with root package name */
    public final int f16724t;

    public b(Parcel parcel) {
        this.f16718a = parcel.readInt();
        this.f16719b = parcel.readString();
        this.f16720c = parcel.readString();
        this.f16721d = parcel.readString();
        this.f16722e = parcel.readString();
        this.f16723f = parcel.readInt();
        this.f16724t = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.f16718a);
        parcel.writeString(this.f16719b);
        parcel.writeString(this.f16720c);
        parcel.writeString(this.f16721d);
        parcel.writeString(this.f16722e);
        parcel.writeInt(this.f16723f);
        parcel.writeInt(this.f16724t);
    }

    public b(AppSettingsDialogHolderActivity appSettingsDialogHolderActivity, String str, String str2, String str3, String str4, int i9) {
        this.f16718a = -1;
        this.f16719b = str;
        this.f16720c = str2;
        this.f16721d = str3;
        this.f16722e = str4;
        this.f16723f = i9;
        this.f16724t = 0;
    }
}
