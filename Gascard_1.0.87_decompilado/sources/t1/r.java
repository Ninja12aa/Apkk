package t1;

import M1.AbstractC0141m;
import M1.C0142n;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import java.util.Set;
import n2.C1483f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class r implements Parcelable {

    /* renamed from: H, reason: collision with root package name */
    public final int f12987H;

    /* renamed from: L, reason: collision with root package name */
    public final int f12988L;

    /* renamed from: M, reason: collision with root package name */
    public final int f12989M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f12990Q;

    /* renamed from: X, reason: collision with root package name */
    public final String f12991X;

    /* renamed from: Y, reason: collision with root package name */
    public final String f12992Y;

    /* renamed from: Z, reason: collision with root package name */
    public final Object f12993Z;

    /* renamed from: a0, reason: collision with root package name */
    public final String f12994a0;

    /* renamed from: b0, reason: collision with root package name */
    public final n f12995b0;

    /* renamed from: c0, reason: collision with root package name */
    public static final n1.h f12986c0 = new n1.h(16);
    public static final Parcelable.Creator<r> CREATOR = new C1483f(10);

    public r(int i6, int i7, int i8, String str, String str2, String str3, String str4, Object obj, n nVar, boolean z3) {
        q qVar;
        Set set;
        Set set2;
        Set set3;
        this.f12987H = i6;
        this.f12988L = i7;
        this.f12989M = i8;
        this.f12990Q = str;
        this.f12991X = str3;
        this.f12992Y = str4;
        this.f12993Z = obj;
        this.f12994a0 = str2;
        n1.h hVar = f12986c0;
        if (nVar != null) {
            this.f12995b0 = nVar;
            qVar = q.OTHER;
        } else {
            this.f12995b0 = new u(this, a());
            C0142n l4 = hVar.l();
            Map map = l4.f2086b;
            Map map2 = l4.f2087c;
            Map map3 = l4.f2085a;
            if (z3) {
                qVar = q.TRANSIENT;
            } else if (map3 != null && map3.containsKey(Integer.valueOf(i7)) && ((set3 = (Set) map3.get(Integer.valueOf(i7))) == null || set3.contains(Integer.valueOf(i8)))) {
                qVar = q.OTHER;
            } else if (map2 != null && map2.containsKey(Integer.valueOf(i7)) && ((set2 = (Set) map2.get(Integer.valueOf(i7))) == null || set2.contains(Integer.valueOf(i8)))) {
                qVar = q.LOGIN_RECOVERABLE;
            } else if (map != null && map.containsKey(Integer.valueOf(i7)) && ((set = (Set) map.get(Integer.valueOf(i7))) == null || set.contains(Integer.valueOf(i8)))) {
                qVar = q.TRANSIENT;
            } else {
                qVar = q.OTHER;
            }
        }
        hVar.l();
        if (qVar == null) {
            return;
        }
        int i9 = AbstractC0141m.f2082a[qVar.ordinal()];
    }

    public final String a() {
        String str = this.f12994a0;
        if (str == null) {
            n nVar = this.f12995b0;
            if (nVar != null) {
                return nVar.getLocalizedMessage();
            }
            return null;
        }
        return str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String str = "{HttpStatus: " + this.f12987H + ", errorCode: " + this.f12988L + ", subErrorCode: " + this.f12989M + ", errorType: " + this.f12990Q + ", errorMessage: " + a() + "}";
        G5.i.e("StringBuilder(\"{HttpStat…(\"}\")\n        .toString()", str);
        return str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        G5.i.f("out", parcel);
        parcel.writeInt(this.f12987H);
        parcel.writeInt(this.f12988L);
        parcel.writeInt(this.f12989M);
        parcel.writeString(this.f12990Q);
        parcel.writeString(a());
        parcel.writeString(this.f12991X);
        parcel.writeString(this.f12992Y);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [t1.n] */
    /* JADX WARN: Type inference failed for: r10v2 */
    public r(Exception exc) {
        this(-1, -1, -1, null, null, null, null, null, exc instanceof n ? (n) exc : new RuntimeException(exc), false);
    }

    public r(String str, int i6, String str2) {
        this(-1, i6, -1, str, str2, null, null, null, null, false);
    }
}
