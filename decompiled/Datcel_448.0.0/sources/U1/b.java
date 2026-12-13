package U1;

import B2.v;
import android.os.Parcel;
import android.util.SparseIntArray;
import org.apache.tika.utils.StringUtils;
import x.C1427e;

/* loaded from: classes.dex */
public final class b extends a {

    /* renamed from: d, reason: collision with root package name */
    public final SparseIntArray f6751d;

    /* renamed from: e, reason: collision with root package name */
    public final Parcel f6752e;

    /* renamed from: f, reason: collision with root package name */
    public final int f6753f;

    /* renamed from: g, reason: collision with root package name */
    public final int f6754g;

    /* renamed from: h, reason: collision with root package name */
    public final String f6755h;

    /* renamed from: i, reason: collision with root package name */
    public int f6756i;

    /* renamed from: j, reason: collision with root package name */
    public int f6757j;

    /* renamed from: k, reason: collision with root package name */
    public int f6758k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), StringUtils.EMPTY, new C1427e(0), new C1427e(0), new C1427e(0));
    }

    @Override // U1.a
    public final b a() {
        Parcel parcel = this.f6752e;
        int dataPosition = parcel.dataPosition();
        int i9 = this.f6757j;
        if (i9 == this.f6753f) {
            i9 = this.f6754g;
        }
        return new b(parcel, dataPosition, i9, v.n(new StringBuilder(), this.f6755h, "  "), this.f6748a, this.f6749b, this.f6750c);
    }

    @Override // U1.a
    public final boolean e(int i9) {
        while (this.f6757j < this.f6754g) {
            int i10 = this.f6758k;
            if (i10 == i9) {
                return true;
            }
            if (String.valueOf(i10).compareTo(String.valueOf(i9)) > 0) {
                return false;
            }
            int i11 = this.f6757j;
            Parcel parcel = this.f6752e;
            parcel.setDataPosition(i11);
            int readInt = parcel.readInt();
            this.f6758k = parcel.readInt();
            this.f6757j += readInt;
        }
        return this.f6758k == i9;
    }

    @Override // U1.a
    public final void i(int i9) {
        int i10 = this.f6756i;
        SparseIntArray sparseIntArray = this.f6751d;
        Parcel parcel = this.f6752e;
        if (i10 >= 0) {
            int i11 = sparseIntArray.get(i10);
            int dataPosition = parcel.dataPosition();
            parcel.setDataPosition(i11);
            parcel.writeInt(dataPosition - i11);
            parcel.setDataPosition(dataPosition);
        }
        this.f6756i = i9;
        sparseIntArray.put(i9, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i9);
    }

    public b(Parcel parcel, int i9, int i10, String str, C1427e c1427e, C1427e c1427e2, C1427e c1427e3) {
        super(c1427e, c1427e2, c1427e3);
        this.f6751d = new SparseIntArray();
        this.f6756i = -1;
        this.f6758k = -1;
        this.f6752e = parcel;
        this.f6753f = i9;
        this.f6754g = i10;
        this.f6757j = i9;
        this.f6755h = str;
    }
}
