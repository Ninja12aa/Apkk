package B0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.barhopper.RecognitionOptions;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c0 implements Parcelable {
    public static final Parcelable.Creator<c0> CREATOR = new W2.F(5);

    /* renamed from: H, reason: collision with root package name */
    public final String f527H;

    /* renamed from: L, reason: collision with root package name */
    public final String f528L;

    /* renamed from: M, reason: collision with root package name */
    public final boolean f529M;

    /* renamed from: Q, reason: collision with root package name */
    public final int f530Q;

    /* renamed from: X, reason: collision with root package name */
    public final int f531X;

    /* renamed from: Y, reason: collision with root package name */
    public final String f532Y;

    /* renamed from: Z, reason: collision with root package name */
    public final boolean f533Z;

    /* renamed from: a0, reason: collision with root package name */
    public final boolean f534a0;

    /* renamed from: b0, reason: collision with root package name */
    public final boolean f535b0;

    /* renamed from: c0, reason: collision with root package name */
    public final boolean f536c0;

    /* renamed from: d0, reason: collision with root package name */
    public final int f537d0;

    /* renamed from: e0, reason: collision with root package name */
    public final String f538e0;

    /* renamed from: f0, reason: collision with root package name */
    public final int f539f0;

    /* renamed from: g0, reason: collision with root package name */
    public final boolean f540g0;

    public c0(C c6) {
        this.f527H = c6.getClass().getName();
        this.f528L = c6.f366X;
        this.f529M = c6.f375g0;
        this.f530Q = c6.f383p0;
        this.f531X = c6.f384q0;
        this.f532Y = c6.f385r0;
        this.f533Z = c6.f387u0;
        this.f534a0 = c6.f373e0;
        this.f535b0 = c6.t0;
        this.f536c0 = c6.f386s0;
        this.f537d0 = c6.f354G0.ordinal();
        this.f538e0 = c6.f369a0;
        this.f539f0 = c6.f370b0;
        this.f540g0 = c6.f349B0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(RecognitionOptions.ITF);
        sb.append("FragmentState{");
        sb.append(this.f527H);
        sb.append(" (");
        sb.append(this.f528L);
        sb.append(")}:");
        if (this.f529M) {
            sb.append(" fromLayout");
        }
        int i6 = this.f531X;
        if (i6 != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i6));
        }
        String str = this.f532Y;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f533Z) {
            sb.append(" retainInstance");
        }
        if (this.f534a0) {
            sb.append(" removing");
        }
        if (this.f535b0) {
            sb.append(" detached");
        }
        if (this.f536c0) {
            sb.append(" hidden");
        }
        String str2 = this.f538e0;
        if (str2 != null) {
            sb.append(" targetWho=");
            sb.append(str2);
            sb.append(" targetRequestCode=");
            sb.append(this.f539f0);
        }
        if (this.f540g0) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f527H);
        parcel.writeString(this.f528L);
        parcel.writeInt(this.f529M ? 1 : 0);
        parcel.writeInt(this.f530Q);
        parcel.writeInt(this.f531X);
        parcel.writeString(this.f532Y);
        parcel.writeInt(this.f533Z ? 1 : 0);
        parcel.writeInt(this.f534a0 ? 1 : 0);
        parcel.writeInt(this.f535b0 ? 1 : 0);
        parcel.writeInt(this.f536c0 ? 1 : 0);
        parcel.writeInt(this.f537d0);
        parcel.writeString(this.f538e0);
        parcel.writeInt(this.f539f0);
        parcel.writeInt(this.f540g0 ? 1 : 0);
    }

    public c0(Parcel parcel) {
        this.f527H = parcel.readString();
        this.f528L = parcel.readString();
        this.f529M = parcel.readInt() != 0;
        this.f530Q = parcel.readInt();
        this.f531X = parcel.readInt();
        this.f532Y = parcel.readString();
        this.f533Z = parcel.readInt() != 0;
        this.f534a0 = parcel.readInt() != 0;
        this.f535b0 = parcel.readInt() != 0;
        this.f536c0 = parcel.readInt() != 0;
        this.f537d0 = parcel.readInt();
        this.f538e0 = parcel.readString();
        this.f539f0 = parcel.readInt();
        this.f540g0 = parcel.readInt() != 0;
    }
}
