package V1;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class f implements Parcelable {
    public static final Parcelable.Creator<f> CREATOR = new U2.x(3);

    /* renamed from: S, reason: collision with root package name */
    public String f3433S;

    /* renamed from: T, reason: collision with root package name */
    public String f3434T;

    /* renamed from: U, reason: collision with root package name */
    public String f3435U;

    /* renamed from: V, reason: collision with root package name */
    public long f3436V;

    /* renamed from: W, reason: collision with root package name */
    public long f3437W;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i5) {
        kotlin.jvm.internal.l.f(dest, "dest");
        dest.writeString(this.f3433S);
        dest.writeString(this.f3434T);
        dest.writeString(this.f3435U);
        dest.writeLong(this.f3436V);
        dest.writeLong(this.f3437W);
    }
}
