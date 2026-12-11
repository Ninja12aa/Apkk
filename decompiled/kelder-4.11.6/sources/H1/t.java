package H1;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class t implements Parcelable {

    /* renamed from: S, reason: collision with root package name */
    public final int f1976S;

    /* renamed from: T, reason: collision with root package name */
    public final int f1977T;

    /* renamed from: U, reason: collision with root package name */
    public final int f1978U;

    /* renamed from: V, reason: collision with root package name */
    public final String f1979V;

    /* renamed from: W, reason: collision with root package name */
    public final String f1980W;

    /* renamed from: X, reason: collision with root package name */
    public final String f1981X;

    /* renamed from: Y, reason: collision with root package name */
    public final Object f1982Y;

    /* renamed from: Z, reason: collision with root package name */
    public final String f1983Z;

    /* renamed from: a0, reason: collision with root package name */
    public final q f1984a0;

    /* renamed from: b0, reason: collision with root package name */
    public static final L3.a f1975b0 = new L3.a(5);
    public static final Parcelable.Creator<t> CREATOR = new e3.H(20);

    /* JADX WARN: Code restructure failed: missing block: B:34:0x009e, code lost:
    
        if (r2.contains(java.lang.Integer.valueOf(r3)) != false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public t(int r1, int r2, int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.Object r8, H1.q r9, boolean r10) {
        /*
            r0 = this;
            r0.<init>()
            r0.f1976S = r1
            r0.f1977T = r2
            r0.f1978U = r3
            r0.f1979V = r4
            r0.f1980W = r6
            r0.f1981X = r7
            r0.f1982Y = r8
            r0.f1983Z = r5
            L3.a r1 = H1.t.f1975b0
            r4 = 2
            if (r9 == 0) goto L1c
            r0.f1984a0 = r9
            goto La1
        L1c:
            H1.y r5 = new H1.y
            java.lang.String r6 = r0.a()
            r5.<init>(r0, r6)
            r0.f1984a0 = r5
            N1.k r5 = r1.o()
            r6 = 3
            if (r10 == 0) goto L31
        L2e:
            r4 = r6
            goto La1
        L31:
            java.util.HashMap r7 = r5.f2651a
            if (r7 == 0) goto L56
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            boolean r8 = r7.containsKey(r8)
            if (r8 == 0) goto L56
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            java.lang.Object r7 = r7.get(r8)
            java.util.Set r7 = (java.util.Set) r7
            if (r7 == 0) goto La1
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            boolean r7 = r7.contains(r8)
            if (r7 == 0) goto L56
            goto La1
        L56:
            java.util.HashMap r7 = r5.f2653c
            if (r7 == 0) goto L7c
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            boolean r8 = r7.containsKey(r8)
            if (r8 == 0) goto L7c
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            java.lang.Object r7 = r7.get(r8)
            java.util.Set r7 = (java.util.Set) r7
            if (r7 == 0) goto L7a
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            boolean r7 = r7.contains(r8)
            if (r7 == 0) goto L7c
        L7a:
            r4 = 1
            goto La1
        L7c:
            java.util.HashMap r5 = r5.f2652b
            if (r5 == 0) goto La1
            java.lang.Integer r7 = java.lang.Integer.valueOf(r2)
            boolean r7 = r5.containsKey(r7)
            if (r7 == 0) goto La1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r2 = r5.get(r2)
            java.util.Set r2 = (java.util.Set) r2
            if (r2 == 0) goto L2e
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto La1
            goto L2e
        La1:
            r1.o()
            int[] r1 = N1.AbstractC0169j.f2648a
            int r2 = u.AbstractC1781v.j(r4)
            r1 = r1[r2]
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H1.t.<init>(int, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Object, H1.q, boolean):void");
    }

    public final String a() {
        String str = this.f1983Z;
        if (str != null) {
            return str;
        }
        q qVar = this.f1984a0;
        if (qVar != null) {
            return qVar.getLocalizedMessage();
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String str = "{HttpStatus: " + this.f1976S + ", errorCode: " + this.f1977T + ", subErrorCode: " + this.f1978U + ", errorType: " + this.f1979V + ", errorMessage: " + a() + "}";
        kotlin.jvm.internal.l.e(str, "StringBuilder(\"{HttpStat…(\"}\")\n        .toString()");
        return str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i5) {
        kotlin.jvm.internal.l.f(out, "out");
        out.writeInt(this.f1976S);
        out.writeInt(this.f1977T);
        out.writeInt(this.f1978U);
        out.writeString(this.f1979V);
        out.writeString(a());
        out.writeString(this.f1980W);
        out.writeString(this.f1981X);
    }

    public t(Exception exc) {
        this(-1, -1, -1, null, null, null, null, null, exc instanceof q ? (q) exc : new q(exc), false);
    }

    public t(int i5, String str, String str2) {
        this(-1, i5, -1, str, str2, null, null, null, null, false);
    }
}
