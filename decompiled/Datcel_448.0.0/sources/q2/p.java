package q2;

import J2.AbstractC0085l;
import J2.C0086m;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Set;
import q.C1124m;

/* loaded from: classes.dex */
public final class p implements Parcelable {

    /* renamed from: a, reason: collision with root package name */
    public final int f15554a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15555b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15556c;

    /* renamed from: d, reason: collision with root package name */
    public final String f15557d;

    /* renamed from: e, reason: collision with root package name */
    public final String f15558e;

    /* renamed from: f, reason: collision with root package name */
    public final String f15559f;

    /* renamed from: t, reason: collision with root package name */
    public final Object f15560t;

    /* renamed from: u, reason: collision with root package name */
    public final String f15561u;

    /* renamed from: v, reason: collision with root package name */
    public final m f15562v;

    /* renamed from: w, reason: collision with root package name */
    public static final C1124m f15553w = new C1124m();
    public static final Parcelable.Creator<p> CREATOR = new o3.s(9);

    /* JADX WARN: Code restructure failed: missing block: B:34:0x009e, code lost:
    
        if (r2.contains(java.lang.Integer.valueOf(r3)) != false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p(int i9, int i10, int i11, String str, String str2, String str3, String str4, Object obj, m mVar, boolean z8) {
        Set set;
        Set set2;
        this.f15554a = i9;
        this.f15555b = i10;
        this.f15556c = i11;
        this.f15557d = str;
        this.f15558e = str3;
        this.f15559f = str4;
        this.f15560t = obj;
        this.f15561u = str2;
        C1124m c1124m = f15553w;
        int i12 = 2;
        if (mVar != null) {
            this.f15562v = mVar;
        } else {
            this.f15562v = new u(this, a());
            C0086m m = c1124m.m();
            if (!z8) {
                HashMap hashMap = m.f3566a;
                if (hashMap == null || !hashMap.containsKey(Integer.valueOf(i10)) || ((set2 = (Set) hashMap.get(Integer.valueOf(i10))) != null && !set2.contains(Integer.valueOf(i11)))) {
                    HashMap hashMap2 = m.f3568c;
                    if (hashMap2 != null && hashMap2.containsKey(Integer.valueOf(i10)) && ((set = (Set) hashMap2.get(Integer.valueOf(i10))) == null || set.contains(Integer.valueOf(i11)))) {
                        i12 = 1;
                    } else {
                        HashMap hashMap3 = m.f3567b;
                        if (hashMap3 != null) {
                            if (hashMap3.containsKey(Integer.valueOf(i10))) {
                                Set set3 = (Set) hashMap3.get(Integer.valueOf(i10));
                                if (set3 != null) {
                                }
                            }
                        }
                    }
                }
            }
            i12 = 3;
        }
        c1124m.m();
        int i13 = AbstractC0085l.f3563a[B.j.d(i12)];
    }

    public final String a() {
        String str = this.f15561u;
        if (str != null) {
            return str;
        }
        m mVar = this.f15562v;
        if (mVar != null) {
            return mVar.getLocalizedMessage();
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String str = "{HttpStatus: " + this.f15554a + ", errorCode: " + this.f15555b + ", subErrorCode: " + this.f15556c + ", errorType: " + this.f15557d + ", errorMessage: " + a() + "}";
        kotlin.jvm.internal.k.e(str, "StringBuilder(\"{HttpStat…(\"}\")\n        .toString()");
        return str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i9) {
        kotlin.jvm.internal.k.f(out, "out");
        out.writeInt(this.f15554a);
        out.writeInt(this.f15555b);
        out.writeInt(this.f15556c);
        out.writeString(this.f15557d);
        out.writeString(a());
        out.writeString(this.f15558e);
        out.writeString(this.f15559f);
    }

    public p(Exception exc) {
        this(-1, -1, -1, null, null, null, null, null, exc instanceof m ? (m) exc : new m(exc), false);
    }

    public p(String str, int i9, String str2) {
        this(-1, i9, -1, str, str2, null, null, null, null, false);
    }
}
