package R2;

import J2.AbstractC0082i;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes.dex */
public final class o implements Parcelable {
    public static final Parcelable.Creator<o> CREATOR = new C0247a(7);

    /* renamed from: A, reason: collision with root package name */
    public boolean f5771A;

    /* renamed from: B, reason: collision with root package name */
    public final String f5772B;

    /* renamed from: C, reason: collision with root package name */
    public final String f5773C;

    /* renamed from: D, reason: collision with root package name */
    public final String f5774D;

    /* renamed from: E, reason: collision with root package name */
    public final int f5775E;

    /* renamed from: a, reason: collision with root package name */
    public final int f5776a;

    /* renamed from: b, reason: collision with root package name */
    public Set f5777b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5778c;

    /* renamed from: d, reason: collision with root package name */
    public final String f5779d;

    /* renamed from: e, reason: collision with root package name */
    public final String f5780e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f5781f;

    /* renamed from: t, reason: collision with root package name */
    public final String f5782t;

    /* renamed from: u, reason: collision with root package name */
    public final String f5783u;

    /* renamed from: v, reason: collision with root package name */
    public final String f5784v;

    /* renamed from: w, reason: collision with root package name */
    public String f5785w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f5786x;

    /* renamed from: y, reason: collision with root package name */
    public final int f5787y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f5788z;

    public o(int i9, Set set, String str, String str2, String str3, String str4, String str5, int i10) {
        h.e.m(i9, "loginBehavior");
        h.e.m(3, "defaultAudience");
        this.f5776a = i9;
        this.f5777b = set;
        this.f5778c = 3;
        this.f5783u = "rerequest";
        this.f5779d = str;
        this.f5780e = str2;
        this.f5787y = 1;
        if (str3 == null || str3.length() == 0) {
            String uuid = UUID.randomUUID().toString();
            kotlin.jvm.internal.k.e(uuid, "randomUUID().toString()");
            this.f5772B = uuid;
        } else {
            this.f5772B = str3;
        }
        this.f5773C = str4;
        this.f5774D = str5;
        this.f5775E = i10;
    }

    public final boolean a() {
        for (String str : this.f5777b) {
            w wVar = x.f5827c;
            if (str != null && (P7.p.D(str, "publish") || P7.p.D(str, "manage") || x.f5828d.contains(str))) {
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
    public final void writeToParcel(Parcel dest, int i9) {
        String str;
        kotlin.jvm.internal.k.f(dest, "dest");
        dest.writeString(B2.v.v(this.f5776a));
        dest.writeStringList(new ArrayList(this.f5777b));
        dest.writeString(B2.v.u(this.f5778c));
        dest.writeString(this.f5779d);
        dest.writeString(this.f5780e);
        dest.writeByte(this.f5781f ? (byte) 1 : (byte) 0);
        dest.writeString(this.f5782t);
        dest.writeString(this.f5783u);
        dest.writeString(this.f5784v);
        dest.writeString(this.f5785w);
        dest.writeByte(this.f5786x ? (byte) 1 : (byte) 0);
        int i10 = this.f5787y;
        if (i10 == 1) {
            str = "FACEBOOK";
        } else {
            if (i10 != 2) {
                throw null;
            }
            str = "INSTAGRAM";
        }
        dest.writeString(str);
        dest.writeByte(this.f5788z ? (byte) 1 : (byte) 0);
        dest.writeByte(this.f5771A ? (byte) 1 : (byte) 0);
        dest.writeString(this.f5772B);
        dest.writeString(this.f5773C);
        dest.writeString(this.f5774D);
        int i11 = this.f5775E;
        dest.writeString(i11 != 0 ? B2.v.t(i11) : null);
    }

    public o(Parcel parcel) {
        int i9;
        int i10;
        int i11;
        int i12;
        String readString = parcel.readString();
        AbstractC0082i.j(readString, "loginBehavior");
        if (readString == null) {
            throw new NullPointerException("Name is null");
        }
        if (readString.equals("NATIVE_WITH_FALLBACK")) {
            i9 = 1;
        } else if (readString.equals("NATIVE_ONLY")) {
            i9 = 2;
        } else if (readString.equals("KATANA_ONLY")) {
            i9 = 3;
        } else if (readString.equals("WEB_ONLY")) {
            i9 = 4;
        } else if (readString.equals("DIALOG_ONLY")) {
            i9 = 5;
        } else {
            if (!readString.equals("DEVICE_AUTH")) {
                throw new IllegalArgumentException("No enum constant com.facebook.login.LoginBehavior.".concat(readString));
            }
            i9 = 6;
        }
        this.f5776a = i9;
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        this.f5777b = new HashSet(arrayList);
        String readString2 = parcel.readString();
        if (readString2 == null) {
            i10 = 1;
        } else {
            if (readString2 == null) {
                throw new NullPointerException("Name is null");
            }
            if (readString2.equals("NONE")) {
                i10 = 1;
            } else if (readString2.equals("ONLY_ME")) {
                i10 = 2;
            } else if (readString2.equals("FRIENDS")) {
                i10 = 3;
            } else {
                if (!readString2.equals("EVERYONE")) {
                    throw new IllegalArgumentException("No enum constant com.facebook.login.DefaultAudience.".concat(readString2));
                }
                i10 = 4;
            }
        }
        this.f5778c = i10;
        String readString3 = parcel.readString();
        AbstractC0082i.j(readString3, "applicationId");
        this.f5779d = readString3;
        String readString4 = parcel.readString();
        AbstractC0082i.j(readString4, "authId");
        this.f5780e = readString4;
        int i13 = 0;
        this.f5781f = parcel.readByte() != 0;
        this.f5782t = parcel.readString();
        String readString5 = parcel.readString();
        AbstractC0082i.j(readString5, "authType");
        this.f5783u = readString5;
        this.f5784v = parcel.readString();
        this.f5785w = parcel.readString();
        this.f5786x = parcel.readByte() != 0;
        String readString6 = parcel.readString();
        if (readString6 == null) {
            i11 = 1;
        } else {
            if (readString6 == null) {
                throw new NullPointerException("Name is null");
            }
            if (readString6.equals("FACEBOOK")) {
                i11 = 1;
            } else {
                if (!readString6.equals("INSTAGRAM")) {
                    throw new IllegalArgumentException("No enum constant com.facebook.login.LoginTargetApp.".concat(readString6));
                }
                i11 = 2;
            }
        }
        this.f5787y = i11;
        this.f5788z = parcel.readByte() != 0;
        this.f5771A = parcel.readByte() != 0;
        String readString7 = parcel.readString();
        AbstractC0082i.j(readString7, "nonce");
        this.f5772B = readString7;
        this.f5773C = parcel.readString();
        this.f5774D = parcel.readString();
        String readString8 = parcel.readString();
        if (readString8 != null) {
            if (readString8 == null) {
                throw new NullPointerException("Name is null");
            }
            if (readString8.equals("S256")) {
                i12 = 1;
            } else {
                if (!readString8.equals("PLAIN")) {
                    throw new IllegalArgumentException("No enum constant com.facebook.login.CodeChallengeMethod.".concat(readString8));
                }
                i12 = 2;
            }
            i13 = i12;
        }
        this.f5775E = i13;
    }
}
