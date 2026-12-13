package R2;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class g implements Parcelable {
    public static final Parcelable.Creator<g> CREATOR = new C0247a(1);

    /* renamed from: a, reason: collision with root package name */
    public String f5746a;

    /* renamed from: b, reason: collision with root package name */
    public String f5747b;

    /* renamed from: c, reason: collision with root package name */
    public String f5748c;

    /* renamed from: d, reason: collision with root package name */
    public long f5749d;

    /* renamed from: e, reason: collision with root package name */
    public long f5750e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i9) {
        kotlin.jvm.internal.k.f(dest, "dest");
        dest.writeString(this.f5746a);
        dest.writeString(this.f5747b);
        dest.writeString(this.f5748c);
        dest.writeLong(this.f5749d);
        dest.writeLong(this.f5750e);
    }
}
