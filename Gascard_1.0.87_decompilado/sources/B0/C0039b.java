package B0;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0039b implements Parcelable {
    public static final Parcelable.Creator<C0039b> CREATOR = new W2.F(1);

    /* renamed from: H, reason: collision with root package name */
    public final int[] f511H;

    /* renamed from: L, reason: collision with root package name */
    public final ArrayList f512L;

    /* renamed from: M, reason: collision with root package name */
    public final int[] f513M;

    /* renamed from: Q, reason: collision with root package name */
    public final int[] f514Q;

    /* renamed from: X, reason: collision with root package name */
    public final int f515X;

    /* renamed from: Y, reason: collision with root package name */
    public final String f516Y;

    /* renamed from: Z, reason: collision with root package name */
    public final int f517Z;

    /* renamed from: a0, reason: collision with root package name */
    public final int f518a0;

    /* renamed from: b0, reason: collision with root package name */
    public final CharSequence f519b0;

    /* renamed from: c0, reason: collision with root package name */
    public final int f520c0;

    /* renamed from: d0, reason: collision with root package name */
    public final CharSequence f521d0;

    /* renamed from: e0, reason: collision with root package name */
    public final ArrayList f522e0;

    /* renamed from: f0, reason: collision with root package name */
    public final ArrayList f523f0;

    /* renamed from: g0, reason: collision with root package name */
    public final boolean f524g0;

    public C0039b(C0038a c0038a) {
        int size = c0038a.f488a.size();
        this.f511H = new int[size * 6];
        if (c0038a.f494g) {
            this.f512L = new ArrayList(size);
            this.f513M = new int[size];
            this.f514Q = new int[size];
            int i6 = 0;
            for (int i7 = 0; i7 < size; i7++) {
                g0 g0Var = (g0) c0038a.f488a.get(i7);
                int i8 = i6 + 1;
                this.f511H[i6] = g0Var.f561a;
                ArrayList arrayList = this.f512L;
                C c6 = g0Var.f562b;
                arrayList.add(c6 != null ? c6.f366X : null);
                int[] iArr = this.f511H;
                iArr[i8] = g0Var.f563c ? 1 : 0;
                iArr[i6 + 2] = g0Var.f564d;
                iArr[i6 + 3] = g0Var.f565e;
                int i9 = i6 + 5;
                iArr[i6 + 4] = g0Var.f566f;
                i6 += 6;
                iArr[i9] = g0Var.f567g;
                this.f513M[i7] = g0Var.f568h.ordinal();
                this.f514Q[i7] = g0Var.f569i.ordinal();
            }
            this.f515X = c0038a.f493f;
            this.f516Y = c0038a.f495h;
            this.f517Z = c0038a.f504r;
            this.f518a0 = c0038a.f496i;
            this.f519b0 = c0038a.j;
            this.f520c0 = c0038a.f497k;
            this.f521d0 = c0038a.f498l;
            this.f522e0 = c0038a.f499m;
            this.f523f0 = c0038a.f500n;
            this.f524g0 = c0038a.f501o;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeIntArray(this.f511H);
        parcel.writeStringList(this.f512L);
        parcel.writeIntArray(this.f513M);
        parcel.writeIntArray(this.f514Q);
        parcel.writeInt(this.f515X);
        parcel.writeString(this.f516Y);
        parcel.writeInt(this.f517Z);
        parcel.writeInt(this.f518a0);
        TextUtils.writeToParcel(this.f519b0, parcel, 0);
        parcel.writeInt(this.f520c0);
        TextUtils.writeToParcel(this.f521d0, parcel, 0);
        parcel.writeStringList(this.f522e0);
        parcel.writeStringList(this.f523f0);
        parcel.writeInt(this.f524g0 ? 1 : 0);
    }

    public C0039b(Parcel parcel) {
        this.f511H = parcel.createIntArray();
        this.f512L = parcel.createStringArrayList();
        this.f513M = parcel.createIntArray();
        this.f514Q = parcel.createIntArray();
        this.f515X = parcel.readInt();
        this.f516Y = parcel.readString();
        this.f517Z = parcel.readInt();
        this.f518a0 = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f519b0 = (CharSequence) creator.createFromParcel(parcel);
        this.f520c0 = parcel.readInt();
        this.f521d0 = (CharSequence) creator.createFromParcel(parcel);
        this.f522e0 = parcel.createStringArrayList();
        this.f523f0 = parcel.createStringArrayList();
        this.f524g0 = parcel.readInt() != 0;
    }
}
