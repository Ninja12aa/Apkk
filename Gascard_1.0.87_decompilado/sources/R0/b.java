package R0;

import B.AbstractC0025m0;
import Y.f;
import Y.k;
import android.os.Parcel;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b extends a {

    /* renamed from: d, reason: collision with root package name */
    public final SparseIntArray f3913d;

    /* renamed from: e, reason: collision with root package name */
    public final Parcel f3914e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3915f;

    /* renamed from: g, reason: collision with root package name */
    public final int f3916g;

    /* renamed from: h, reason: collision with root package name */
    public final String f3917h;

    /* renamed from: i, reason: collision with root package name */
    public int f3918i;
    public int j;

    /* renamed from: k, reason: collision with root package name */
    public int f3919k;

    /* JADX WARN: Type inference failed for: r5v0, types: [Y.f, Y.k] */
    /* JADX WARN: Type inference failed for: r6v0, types: [Y.f, Y.k] */
    /* JADX WARN: Type inference failed for: r7v0, types: [Y.f, Y.k] */
    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new k(0), new k(0), new k(0));
    }

    @Override // R0.a
    public final b a() {
        Parcel parcel = this.f3914e;
        int dataPosition = parcel.dataPosition();
        int i6 = this.j;
        if (i6 == this.f3915f) {
            i6 = this.f3916g;
        }
        return new b(parcel, dataPosition, i6, AbstractC0025m0.o(new StringBuilder(), this.f3917h, "  "), this.f3910a, this.f3911b, this.f3912c);
    }

    @Override // R0.a
    public final boolean e(int i6) {
        while (this.j < this.f3916g) {
            int i7 = this.f3919k;
            if (i7 != i6) {
                if (String.valueOf(i7).compareTo(String.valueOf(i6)) <= 0) {
                    int i8 = this.j;
                    Parcel parcel = this.f3914e;
                    parcel.setDataPosition(i8);
                    int readInt = parcel.readInt();
                    this.f3919k = parcel.readInt();
                    this.j += readInt;
                } else {
                    return false;
                }
            } else {
                return true;
            }
        }
        if (this.f3919k == i6) {
            return true;
        }
        return false;
    }

    @Override // R0.a
    public final void i(int i6) {
        int i7 = this.f3918i;
        SparseIntArray sparseIntArray = this.f3913d;
        Parcel parcel = this.f3914e;
        if (i7 >= 0) {
            int i8 = sparseIntArray.get(i7);
            int dataPosition = parcel.dataPosition();
            parcel.setDataPosition(i8);
            parcel.writeInt(dataPosition - i8);
            parcel.setDataPosition(dataPosition);
        }
        this.f3918i = i6;
        sparseIntArray.put(i6, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i6);
    }

    public b(Parcel parcel, int i6, int i7, String str, f fVar, f fVar2, f fVar3) {
        super(fVar, fVar2, fVar3);
        this.f3913d = new SparseIntArray();
        this.f3918i = -1;
        this.f3919k = -1;
        this.f3914e = parcel;
        this.f3915f = i6;
        this.f3916g = i7;
        this.j = i6;
        this.f3917h = str;
    }
}
