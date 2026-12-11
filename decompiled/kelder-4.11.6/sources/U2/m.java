package U2;

import B.AbstractC0020i;
import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class m extends G2.a {
    public static final Parcelable.Creator<m> CREATOR = new x(0);

    /* renamed from: S, reason: collision with root package name */
    public final int f3157S;

    /* renamed from: T, reason: collision with root package name */
    public final String f3158T;

    /* renamed from: U, reason: collision with root package name */
    public final String f3159U;

    /* renamed from: V, reason: collision with root package name */
    public final String f3160V;

    /* renamed from: W, reason: collision with root package name */
    public final v f3161W;

    /* renamed from: X, reason: collision with root package name */
    public final m f3162X;

    static {
        Process.myUid();
        Process.myPid();
    }

    public m(int i5, String packageName, String str, String str2, ArrayList arrayList, m mVar) {
        kotlin.jvm.internal.l.f(packageName, "packageName");
        if (mVar != null && mVar.f3162X != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f3157S = i5;
        this.f3158T = packageName;
        this.f3159U = str;
        this.f3160V = str2 == null ? mVar != null ? mVar.f3160V : null : str2;
        AbstractCollection abstractCollection = arrayList;
        if (arrayList == null) {
            AbstractCollection abstractCollection2 = mVar != null ? mVar.f3161W : null;
            abstractCollection = abstractCollection2;
            if (abstractCollection2 == null) {
                t tVar = v.f3187T;
                AbstractCollection abstractCollection3 = w.f3188W;
                kotlin.jvm.internal.l.e(abstractCollection3, "of(...)");
                abstractCollection = abstractCollection3;
            }
        }
        t tVar2 = v.f3187T;
        Object[] array = abstractCollection.toArray();
        int length = array.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (array[i6] == null) {
                throw new NullPointerException(AbstractC0020i.l(new StringBuilder(String.valueOf(i6).length() + 9), "at index ", i6));
            }
        }
        w wVar = length == 0 ? w.f3188W : new w(length, array);
        kotlin.jvm.internal.l.e(wVar, "copyOf(...)");
        this.f3161W = wVar;
        this.f3162X = mVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f3157S == mVar.f3157S && kotlin.jvm.internal.l.a(this.f3158T, mVar.f3158T) && kotlin.jvm.internal.l.a(this.f3159U, mVar.f3159U) && kotlin.jvm.internal.l.a(this.f3160V, mVar.f3160V) && kotlin.jvm.internal.l.a(this.f3162X, mVar.f3162X) && kotlin.jvm.internal.l.a(this.f3161W, mVar.f3161W);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3157S), this.f3158T, this.f3159U, this.f3160V, this.f3162X});
    }

    public final String toString() {
        String str = this.f3158T;
        int length = str.length() + 18;
        String str2 = this.f3159U;
        StringBuilder sb = new StringBuilder(length + (str2 != null ? str2.length() : 0));
        sb.append(this.f3157S);
        sb.append("/");
        sb.append(str);
        if (str2 != null) {
            sb.append("[");
            if (a5.o.o(str2, str)) {
                sb.append((CharSequence) str2, str.length(), str2.length());
            } else {
                sb.append(str2);
            }
            sb.append("]");
        }
        String str3 = this.f3160V;
        if (str3 != null) {
            sb.append("/");
            sb.append(Integer.toHexString(str3.hashCode()));
        }
        String sb2 = sb.toString();
        kotlin.jvm.internal.l.e(sb2, "toString(...)");
        return sb2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i5) {
        kotlin.jvm.internal.l.f(dest, "dest");
        int l6 = AbstractC0359z.l(dest, 20293);
        AbstractC0359z.k(dest, 1, 4);
        dest.writeInt(this.f3157S);
        AbstractC0359z.h(dest, 3, this.f3158T);
        AbstractC0359z.h(dest, 4, this.f3159U);
        AbstractC0359z.h(dest, 6, this.f3160V);
        AbstractC0359z.g(dest, 7, this.f3162X, i5);
        AbstractC0359z.j(dest, 8, this.f3161W);
        AbstractC0359z.m(dest, l6);
    }
}
