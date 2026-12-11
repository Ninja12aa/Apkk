package V1;

import B.AbstractC0020i;
import N1.AbstractC0166g;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class n implements Parcelable {
    public static final Parcelable.Creator<n> CREATOR = new U2.x(9);

    /* renamed from: S, reason: collision with root package name */
    public final int f3465S;

    /* renamed from: T, reason: collision with root package name */
    public HashSet f3466T;

    /* renamed from: U, reason: collision with root package name */
    public final int f3467U;

    /* renamed from: V, reason: collision with root package name */
    public final String f3468V;

    /* renamed from: W, reason: collision with root package name */
    public final String f3469W;

    /* renamed from: X, reason: collision with root package name */
    public final String f3470X;

    /* renamed from: Y, reason: collision with root package name */
    public final String f3471Y;

    /* renamed from: Z, reason: collision with root package name */
    public final boolean f3472Z;

    /* renamed from: a0, reason: collision with root package name */
    public final String f3473a0;

    /* renamed from: b0, reason: collision with root package name */
    public final String f3474b0;

    /* renamed from: c0, reason: collision with root package name */
    public final String f3475c0;

    /* renamed from: d0, reason: collision with root package name */
    public final String f3476d0;

    /* renamed from: e0, reason: collision with root package name */
    public final boolean f3477e0;

    /* renamed from: f0, reason: collision with root package name */
    public final int f3478f0;

    /* renamed from: g0, reason: collision with root package name */
    public final boolean f3479g0;

    /* renamed from: h0, reason: collision with root package name */
    public final boolean f3480h0;

    /* renamed from: i0, reason: collision with root package name */
    public final boolean f3481i0;

    /* renamed from: j0, reason: collision with root package name */
    public final String f3482j0;

    /* renamed from: k0, reason: collision with root package name */
    public final String f3483k0;

    /* renamed from: l0, reason: collision with root package name */
    public final String f3484l0;
    public final String m0;

    /* renamed from: n0, reason: collision with root package name */
    public final int f3485n0;

    public n(Parcel parcel) {
        int i5;
        int i6;
        int i7;
        int i8;
        String readString = parcel.readString();
        AbstractC0166g.n(readString, "loginBehavior");
        if (readString == null) {
            throw new NullPointerException("Name is null");
        }
        if (readString.equals("NATIVE_WITH_FALLBACK")) {
            i5 = 1;
        } else if (readString.equals("NATIVE_ONLY")) {
            i5 = 2;
        } else if (readString.equals("KATANA_ONLY")) {
            i5 = 3;
        } else if (readString.equals("WEB_ONLY")) {
            i5 = 4;
        } else if (readString.equals("DIALOG_ONLY")) {
            i5 = 5;
        } else {
            if (!readString.equals("DEVICE_AUTH")) {
                throw new IllegalArgumentException("No enum constant com.facebook.login.LoginBehavior.".concat(readString));
            }
            i5 = 6;
        }
        this.f3465S = i5;
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        this.f3466T = new HashSet(arrayList);
        String readString2 = parcel.readString();
        if (readString2 == null) {
            i6 = 1;
        } else {
            if (readString2 == null) {
                throw new NullPointerException("Name is null");
            }
            if (readString2.equals("NONE")) {
                i6 = 1;
            } else if (readString2.equals("ONLY_ME")) {
                i6 = 2;
            } else if (readString2.equals("FRIENDS")) {
                i6 = 3;
            } else {
                if (!readString2.equals("EVERYONE")) {
                    throw new IllegalArgumentException("No enum constant com.facebook.login.DefaultAudience.".concat(readString2));
                }
                i6 = 4;
            }
        }
        this.f3467U = i6;
        String readString3 = parcel.readString();
        AbstractC0166g.n(readString3, "applicationId");
        this.f3468V = readString3;
        this.f3469W = parcel.readString();
        this.f3470X = parcel.readString();
        String readString4 = parcel.readString();
        AbstractC0166g.n(readString4, "authId");
        this.f3471Y = readString4;
        int i9 = 0;
        this.f3472Z = parcel.readByte() != 0;
        this.f3473a0 = parcel.readString();
        String readString5 = parcel.readString();
        AbstractC0166g.n(readString5, "authType");
        this.f3474b0 = readString5;
        this.f3475c0 = parcel.readString();
        this.f3476d0 = parcel.readString();
        this.f3477e0 = parcel.readByte() != 0;
        String readString6 = parcel.readString();
        if (readString6 == null) {
            i7 = 1;
        } else {
            if (readString6 == null) {
                throw new NullPointerException("Name is null");
            }
            if (readString6.equals("FACEBOOK")) {
                i7 = 1;
            } else {
                if (!readString6.equals("INSTAGRAM")) {
                    throw new IllegalArgumentException("No enum constant com.facebook.login.LoginTargetApp.".concat(readString6));
                }
                i7 = 2;
            }
        }
        this.f3478f0 = i7;
        this.f3479g0 = parcel.readByte() != 0;
        this.f3480h0 = parcel.readByte() != 0;
        this.f3481i0 = parcel.readByte() != 0;
        this.f3482j0 = parcel.readString();
        String readString7 = parcel.readString();
        AbstractC0166g.n(readString7, "nonce");
        this.f3483k0 = readString7;
        this.f3484l0 = parcel.readString();
        this.m0 = parcel.readString();
        String readString8 = parcel.readString();
        if (readString8 != null) {
            if (readString8 == null) {
                throw new NullPointerException("Name is null");
            }
            if (readString8.equals("S256")) {
                i8 = 1;
            } else {
                if (!readString8.equals("PLAIN")) {
                    throw new IllegalArgumentException("No enum constant com.facebook.login.CodeChallengeMethod.".concat(readString8));
                }
                i8 = 2;
            }
            i9 = i8;
        }
        this.f3485n0 = i9;
    }

    public final boolean a() {
        Iterator it = this.f3466T.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Set set = s.f3514a;
            if (str != null && (a5.o.o(str, "publish") || a5.o.o(str, "manage") || s.f3514a.contains(str))) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i5) {
        String str;
        String str2;
        kotlin.jvm.internal.l.f(dest, "dest");
        dest.writeString(AbstractC0020i.s(this.f3465S));
        dest.writeStringList(new ArrayList(this.f3466T));
        int i6 = this.f3467U;
        if (i6 == 1) {
            str = "NONE";
        } else if (i6 == 2) {
            str = "ONLY_ME";
        } else if (i6 == 3) {
            str = "FRIENDS";
        } else {
            if (i6 != 4) {
                throw null;
            }
            str = "EVERYONE";
        }
        dest.writeString(str);
        dest.writeString(this.f3468V);
        dest.writeString(this.f3469W);
        dest.writeString(this.f3470X);
        dest.writeString(this.f3471Y);
        dest.writeByte(this.f3472Z ? (byte) 1 : (byte) 0);
        dest.writeString(this.f3473a0);
        dest.writeString(this.f3474b0);
        dest.writeString(this.f3475c0);
        dest.writeString(this.f3476d0);
        dest.writeByte(this.f3477e0 ? (byte) 1 : (byte) 0);
        int i7 = this.f3478f0;
        if (i7 == 1) {
            str2 = "FACEBOOK";
        } else {
            if (i7 != 2) {
                throw null;
            }
            str2 = "INSTAGRAM";
        }
        dest.writeString(str2);
        dest.writeByte(this.f3479g0 ? (byte) 1 : (byte) 0);
        dest.writeByte(this.f3480h0 ? (byte) 1 : (byte) 0);
        dest.writeByte(this.f3481i0 ? (byte) 1 : (byte) 0);
        dest.writeString(this.f3482j0);
        dest.writeString(this.f3483k0);
        dest.writeString(this.f3484l0);
        dest.writeString(this.m0);
        int i8 = this.f3485n0;
        dest.writeString(i8 != 0 ? AbstractC0020i.r(i8) : null);
    }
}
