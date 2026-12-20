package A1;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: VersionedParcelParcel.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f81d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f82e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f83f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f84g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f85h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f86i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f87j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f88k;

    public c(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new p080f0.a(), new p080f0.a(), new p080f0.a());
    }

    private c(Parcel parcel, int i10, int i11, String str, p080f0.a<String, Method> aVar, p080f0.a<String, Method> aVar2, p080f0.a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f81d = new SparseIntArray();
        this.f86i = -1;
        this.f88k = -1;
        this.f82e = parcel;
        this.f83f = i10;
        this.f84g = i11;
        this.f87j = i10;
        this.f85h = str;
    }

    @Override // A1.b
    public final c a() {
        Parcel parcel = this.f82e;
        int iDataPosition = parcel.dataPosition();
        int i10 = this.f87j;
        if (i10 == this.f83f) {
            i10 = this.f84g;
        }
        return new c(parcel, iDataPosition, i10, p246p8.a.h(this.f85h, "  ", new StringBuilder()), this.f78a, this.f79b, this.f80c);
    }

    @Override // A1.b
    public final boolean e() {
        return this.f82e.readInt() != 0;
    }

    @Override // A1.b
    public final byte[] f() {
        Parcel parcel = this.f82e;
        int i10 = parcel.readInt();
        if (i10 < 0) {
            return null;
        }
        byte[] bArr = new byte[i10];
        parcel.readByteArray(bArr);
        return bArr;
    }

    @Override // A1.b
    public final CharSequence g() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f82e);
    }

    @Override // A1.b
    public final boolean h(int i10) {
        while (this.f87j < this.f84g) {
            int i11 = this.f88k;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            int i12 = this.f87j;
            Parcel parcel = this.f82e;
            parcel.setDataPosition(i12);
            int i13 = parcel.readInt();
            this.f88k = parcel.readInt();
            this.f87j += i13;
        }
        return this.f88k == i10;
    }

    @Override // A1.b
    public final int i() {
        return this.f82e.readInt();
    }

    @Override // A1.b
    public final <T extends Parcelable> T k() {
        return (T) this.f82e.readParcelable(getClass().getClassLoader());
    }

    @Override // A1.b
    public final String l() {
        return this.f82e.readString();
    }

    @Override // A1.b
    public final void n(int i10) {
        w();
        this.f86i = i10;
        this.f81d.put(i10, this.f82e.dataPosition());
        r(0);
        r(i10);
    }

    @Override // A1.b
    public final void o(boolean z10) {
        this.f82e.writeInt(z10 ? 1 : 0);
    }

    @Override // A1.b
    public final void p(byte[] bArr) {
        Parcel parcel = this.f82e;
        if (bArr == null) {
            parcel.writeInt(-1);
        } else {
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
    }

    @Override // A1.b
    public final void q(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f82e, 0);
    }

    @Override // A1.b
    public final void r(int i10) {
        this.f82e.writeInt(i10);
    }

    @Override // A1.b
    public final void t(Parcelable parcelable) {
        this.f82e.writeParcelable(parcelable, 0);
    }

    @Override // A1.b
    public final void u(String str) {
        this.f82e.writeString(str);
    }

    public final void w() {
        int i10 = this.f86i;
        if (i10 >= 0) {
            int i11 = this.f81d.get(i10);
            Parcel parcel = this.f82e;
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i11);
            parcel.writeInt(iDataPosition - i11);
            parcel.setDataPosition(iDataPosition);
        }
    }
}
