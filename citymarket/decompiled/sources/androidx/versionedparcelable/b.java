package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;

/* loaded from: classes.dex */
class b extends a {

    /* renamed from: d, reason: collision with root package name */
    private final SparseIntArray f4895d;

    /* renamed from: e, reason: collision with root package name */
    private final Parcel f4896e;

    /* renamed from: f, reason: collision with root package name */
    private final int f4897f;

    /* renamed from: g, reason: collision with root package name */
    private final int f4898g;

    /* renamed from: h, reason: collision with root package name */
    private final String f4899h;

    /* renamed from: i, reason: collision with root package name */
    private int f4900i;

    /* renamed from: j, reason: collision with root package name */
    private int f4901j;

    /* renamed from: k, reason: collision with root package name */
    private int f4902k;

    b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new androidx.collection.a(), new androidx.collection.a(), new androidx.collection.a());
    }

    @Override // androidx.versionedparcelable.a
    public void A(byte[] bArr) {
        if (bArr == null) {
            this.f4896e.writeInt(-1);
        } else {
            this.f4896e.writeInt(bArr.length);
            this.f4896e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f4896e, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void E(int i10) {
        this.f4896e.writeInt(i10);
    }

    @Override // androidx.versionedparcelable.a
    public void G(Parcelable parcelable) {
        this.f4896e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void I(String str) {
        this.f4896e.writeString(str);
    }

    @Override // androidx.versionedparcelable.a
    public void a() {
        int i10 = this.f4900i;
        if (i10 >= 0) {
            int i11 = this.f4895d.get(i10);
            int dataPosition = this.f4896e.dataPosition();
            this.f4896e.setDataPosition(i11);
            this.f4896e.writeInt(dataPosition - i11);
            this.f4896e.setDataPosition(dataPosition);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected a b() {
        Parcel parcel = this.f4896e;
        int dataPosition = parcel.dataPosition();
        int i10 = this.f4901j;
        if (i10 == this.f4897f) {
            i10 = this.f4898g;
        }
        return new b(parcel, dataPosition, i10, this.f4899h + "  ", this.f4892a, this.f4893b, this.f4894c);
    }

    @Override // androidx.versionedparcelable.a
    public boolean g() {
        return this.f4896e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.a
    public byte[] i() {
        int readInt = this.f4896e.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f4896e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.a
    protected CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f4896e);
    }

    @Override // androidx.versionedparcelable.a
    public boolean m(int i10) {
        while (this.f4901j < this.f4898g) {
            int i11 = this.f4902k;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            this.f4896e.setDataPosition(this.f4901j);
            int readInt = this.f4896e.readInt();
            this.f4902k = this.f4896e.readInt();
            this.f4901j += readInt;
        }
        return this.f4902k == i10;
    }

    @Override // androidx.versionedparcelable.a
    public int o() {
        return this.f4896e.readInt();
    }

    @Override // androidx.versionedparcelable.a
    public Parcelable q() {
        return this.f4896e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.a
    public String s() {
        return this.f4896e.readString();
    }

    @Override // androidx.versionedparcelable.a
    public void w(int i10) {
        a();
        this.f4900i = i10;
        this.f4895d.put(i10, this.f4896e.dataPosition());
        E(0);
        E(i10);
    }

    @Override // androidx.versionedparcelable.a
    public void y(boolean z10) {
        this.f4896e.writeInt(z10 ? 1 : 0);
    }

    private b(Parcel parcel, int i10, int i11, String str, androidx.collection.a aVar, androidx.collection.a aVar2, androidx.collection.a aVar3) {
        super(aVar, aVar2, aVar3);
        this.f4895d = new SparseIntArray();
        this.f4900i = -1;
        this.f4902k = -1;
        this.f4896e = parcel;
        this.f4897f = i10;
        this.f4898g = i11;
        this.f4901j = i10;
        this.f4899h = str;
    }
}
