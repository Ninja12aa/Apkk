package g1;

import B.AbstractC0020i;
import android.os.Parcel;
import android.util.SparseIntArray;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import h0.C1434e;

/* renamed from: g1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1344b extends AbstractC1343a {

    /* renamed from: d, reason: collision with root package name */
    public final SparseIntArray f8954d;

    /* renamed from: e, reason: collision with root package name */
    public final Parcel f8955e;

    /* renamed from: f, reason: collision with root package name */
    public final int f8956f;

    /* renamed from: g, reason: collision with root package name */
    public final int f8957g;

    /* renamed from: h, reason: collision with root package name */
    public final String f8958h;

    /* renamed from: i, reason: collision with root package name */
    public int f8959i;
    public int j;

    /* renamed from: k, reason: collision with root package name */
    public int f8960k;

    public C1344b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, new C1434e(0), new C1434e(0), new C1434e(0));
    }

    @Override // g1.AbstractC1343a
    public final C1344b a() {
        Parcel parcel = this.f8955e;
        int dataPosition = parcel.dataPosition();
        int i5 = this.j;
        if (i5 == this.f8956f) {
            i5 = this.f8957g;
        }
        return new C1344b(parcel, dataPosition, i5, AbstractC0020i.m(new StringBuilder(), this.f8958h, "  "), this.f8951a, this.f8952b, this.f8953c);
    }

    @Override // g1.AbstractC1343a
    public final boolean e(int i5) {
        while (this.j < this.f8957g) {
            int i6 = this.f8960k;
            if (i6 == i5) {
                return true;
            }
            if (String.valueOf(i6).compareTo(String.valueOf(i5)) > 0) {
                return false;
            }
            int i7 = this.j;
            Parcel parcel = this.f8955e;
            parcel.setDataPosition(i7);
            int readInt = parcel.readInt();
            this.f8960k = parcel.readInt();
            this.j += readInt;
        }
        return this.f8960k == i5;
    }

    @Override // g1.AbstractC1343a
    public final void i(int i5) {
        int i6 = this.f8959i;
        SparseIntArray sparseIntArray = this.f8954d;
        Parcel parcel = this.f8955e;
        if (i6 >= 0) {
            int i7 = sparseIntArray.get(i6);
            int dataPosition = parcel.dataPosition();
            parcel.setDataPosition(i7);
            parcel.writeInt(dataPosition - i7);
            parcel.setDataPosition(dataPosition);
        }
        this.f8959i = i5;
        sparseIntArray.put(i5, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i5);
    }

    public C1344b(Parcel parcel, int i5, int i6, String str, C1434e c1434e, C1434e c1434e2, C1434e c1434e3) {
        super(c1434e, c1434e2, c1434e3);
        this.f8954d = new SparseIntArray();
        this.f8959i = -1;
        this.f8960k = -1;
        this.f8955e = parcel;
        this.f8956f = i5;
        this.f8957g = i6;
        this.j = i5;
        this.f8958h = str;
    }
}
