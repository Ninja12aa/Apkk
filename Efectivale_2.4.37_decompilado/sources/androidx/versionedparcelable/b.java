package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class b extends a {

    /* renamed from: d, reason: collision with root package name */
    private final SparseIntArray f4772d;

    /* renamed from: e, reason: collision with root package name */
    private final Parcel f4773e;

    /* renamed from: f, reason: collision with root package name */
    private final int f4774f;

    /* renamed from: g, reason: collision with root package name */
    private final int f4775g;

    /* renamed from: h, reason: collision with root package name */
    private final String f4776h;

    /* renamed from: i, reason: collision with root package name */
    private int f4777i;

    /* renamed from: j, reason: collision with root package name */
    private int f4778j;

    /* renamed from: k, reason: collision with root package name */
    private int f4779k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new k.a(), new k.a(), new k.a());
    }

    @Override // androidx.versionedparcelable.a
    public void A(byte[] bArr) {
        if (bArr != null) {
            this.f4773e.writeInt(bArr.length);
            this.f4773e.writeByteArray(bArr);
        } else {
            this.f4773e.writeInt(-1);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f4773e, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void E(int i6) {
        this.f4773e.writeInt(i6);
    }

    @Override // androidx.versionedparcelable.a
    public void G(Parcelable parcelable) {
        this.f4773e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void I(String str) {
        this.f4773e.writeString(str);
    }

    @Override // androidx.versionedparcelable.a
    public void a() {
        int i6 = this.f4777i;
        if (i6 >= 0) {
            int i7 = this.f4772d.get(i6);
            int dataPosition = this.f4773e.dataPosition();
            this.f4773e.setDataPosition(i7);
            this.f4773e.writeInt(dataPosition - i7);
            this.f4773e.setDataPosition(dataPosition);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected a b() {
        Parcel parcel = this.f4773e;
        int dataPosition = parcel.dataPosition();
        int i6 = this.f4778j;
        if (i6 == this.f4774f) {
            i6 = this.f4775g;
        }
        return new b(parcel, dataPosition, i6, this.f4776h + "  ", this.f4769a, this.f4770b, this.f4771c);
    }

    @Override // androidx.versionedparcelable.a
    public boolean g() {
        if (this.f4773e.readInt() != 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.versionedparcelable.a
    public byte[] i() {
        int readInt = this.f4773e.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f4773e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.a
    protected CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f4773e);
    }

    @Override // androidx.versionedparcelable.a
    public boolean m(int i6) {
        while (this.f4778j < this.f4775g) {
            int i7 = this.f4779k;
            if (i7 == i6) {
                return true;
            }
            if (String.valueOf(i7).compareTo(String.valueOf(i6)) > 0) {
                return false;
            }
            this.f4773e.setDataPosition(this.f4778j);
            int readInt = this.f4773e.readInt();
            this.f4779k = this.f4773e.readInt();
            this.f4778j += readInt;
        }
        if (this.f4779k != i6) {
            return false;
        }
        return true;
    }

    @Override // androidx.versionedparcelable.a
    public int o() {
        return this.f4773e.readInt();
    }

    @Override // androidx.versionedparcelable.a
    public Parcelable q() {
        return this.f4773e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.a
    public String s() {
        return this.f4773e.readString();
    }

    @Override // androidx.versionedparcelable.a
    public void w(int i6) {
        a();
        this.f4777i = i6;
        this.f4772d.put(i6, this.f4773e.dataPosition());
        E(0);
        E(i6);
    }

    @Override // androidx.versionedparcelable.a
    public void y(boolean z6) {
        this.f4773e.writeInt(z6 ? 1 : 0);
    }

    private b(Parcel parcel, int i6, int i7, String str, k.a aVar, k.a aVar2, k.a aVar3) {
        super(aVar, aVar2, aVar3);
        this.f4772d = new SparseIntArray();
        this.f4777i = -1;
        this.f4779k = -1;
        this.f4773e = parcel;
        this.f4774f = i6;
        this.f4775g = i7;
        this.f4778j = i6;
        this.f4776h = str;
    }
}
