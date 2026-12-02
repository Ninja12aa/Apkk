package L2;

import O2.AbstractC0332r8;
import W2.F;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i extends AbstractC1868a {
    public static final Parcelable.Creator<i> CREATOR = new F(12);

    /* renamed from: H, reason: collision with root package name */
    public final int f1884H;

    /* renamed from: L, reason: collision with root package name */
    public final String f1885L;

    /* renamed from: M, reason: collision with root package name */
    public final String f1886M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f1887Q;

    /* renamed from: X, reason: collision with root package name */
    public final q f1888X;

    /* renamed from: Y, reason: collision with root package name */
    public final i f1889Y;

    static {
        Process.myUid();
        Process.myPid();
    }

    public i(int i6, String str, String str2, String str3, ArrayList arrayList, i iVar) {
        r rVar;
        G5.i.f("packageName", str);
        if (iVar != null && iVar.f1889Y != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f1884H = i6;
        this.f1885L = str;
        this.f1886M = str2;
        if (str3 == null) {
            if (iVar != null) {
                str3 = iVar.f1887Q;
            } else {
                str3 = null;
            }
        }
        this.f1887Q = str3;
        AbstractCollection abstractCollection = arrayList;
        if (arrayList == null) {
            AbstractCollection abstractCollection2 = iVar != null ? iVar.f1888X : null;
            abstractCollection = abstractCollection2;
            if (abstractCollection2 == null) {
                o oVar = q.f1912L;
                AbstractCollection abstractCollection3 = r.f1913X;
                G5.i.e("of(...)", abstractCollection3);
                abstractCollection = abstractCollection3;
            }
        }
        o oVar2 = q.f1912L;
        Object[] array = abstractCollection.toArray();
        int length = array.length;
        for (int i7 = 0; i7 < length; i7++) {
            if (array[i7] == null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i7).length() + 9);
                sb.append("at index ");
                sb.append(i7);
                throw new NullPointerException(sb.toString());
            }
        }
        if (length == 0) {
            rVar = r.f1913X;
        } else {
            rVar = new r(length, array);
        }
        G5.i.e("copyOf(...)", rVar);
        this.f1888X = rVar;
        this.f1889Y = iVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f1884H == iVar.f1884H && G5.i.a(this.f1885L, iVar.f1885L) && G5.i.a(this.f1886M, iVar.f1886M) && G5.i.a(this.f1887Q, iVar.f1887Q) && G5.i.a(this.f1889Y, iVar.f1889Y) && G5.i.a(this.f1888X, iVar.f1888X)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f1884H), this.f1885L, this.f1886M, this.f1887Q, this.f1889Y});
    }

    public final String toString() {
        int i6;
        String str = this.f1885L;
        int length = str.length() + 18;
        String str2 = this.f1886M;
        if (str2 != null) {
            i6 = str2.length();
        } else {
            i6 = 0;
        }
        StringBuilder sb = new StringBuilder(length + i6);
        sb.append(this.f1884H);
        sb.append("/");
        sb.append(str);
        if (str2 != null) {
            sb.append("[");
            if (O5.p.g(str2, str)) {
                sb.append((CharSequence) str2, str.length(), str2.length());
            } else {
                sb.append(str2);
            }
            sb.append("]");
        }
        String str3 = this.f1887Q;
        if (str3 != null) {
            sb.append("/");
            sb.append(Integer.toHexString(str3.hashCode()));
        }
        String sb2 = sb.toString();
        G5.i.e("toString(...)", sb2);
        return sb2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        G5.i.f("dest", parcel);
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f1884H);
        AbstractC0332r8.g(parcel, 3, this.f1885L);
        AbstractC0332r8.g(parcel, 4, this.f1886M);
        AbstractC0332r8.g(parcel, 6, this.f1887Q);
        AbstractC0332r8.f(parcel, 7, this.f1889Y, i6);
        AbstractC0332r8.j(parcel, 8, this.f1888X);
        AbstractC0332r8.m(parcel, l4);
    }
}
