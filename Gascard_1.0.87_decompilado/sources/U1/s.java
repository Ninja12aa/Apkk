package U1;

import M1.AbstractC0138j;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s implements Parcelable {
    public static final Parcelable.Creator<s> CREATOR = new C0612b(7);

    /* renamed from: H, reason: collision with root package name */
    public final r f4373H;

    /* renamed from: L, reason: collision with root package name */
    public Set f4374L;

    /* renamed from: M, reason: collision with root package name */
    public final EnumC0615e f4375M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f4376Q;

    /* renamed from: X, reason: collision with root package name */
    public final String f4377X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f4378Y;

    /* renamed from: Z, reason: collision with root package name */
    public final String f4379Z;

    /* renamed from: a0, reason: collision with root package name */
    public final String f4380a0;

    /* renamed from: b0, reason: collision with root package name */
    public final String f4381b0;

    /* renamed from: c0, reason: collision with root package name */
    public String f4382c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f4383d0;

    /* renamed from: e0, reason: collision with root package name */
    public final J f4384e0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f4385f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f4386g0;
    public final String h0;

    /* renamed from: i0, reason: collision with root package name */
    public final String f4387i0;

    /* renamed from: j0, reason: collision with root package name */
    public final String f4388j0;

    /* renamed from: k0, reason: collision with root package name */
    public final EnumC0611a f4389k0;

    public s(r rVar, Set set, EnumC0615e enumC0615e, String str, String str2, J j, String str3, String str4, String str5, EnumC0611a enumC0611a) {
        G5.i.f("loginBehavior", rVar);
        G5.i.f("defaultAudience", enumC0615e);
        this.f4373H = rVar;
        this.f4374L = set;
        this.f4375M = enumC0615e;
        this.f4380a0 = "rerequest";
        this.f4376Q = str;
        this.f4377X = str2;
        this.f4384e0 = j == null ? J.FACEBOOK : j;
        if (str3 != null && str3.length() != 0) {
            this.h0 = str3;
        } else {
            String uuid = UUID.randomUUID().toString();
            G5.i.e("randomUUID().toString()", uuid);
            this.h0 = uuid;
        }
        this.f4387i0 = str4;
        this.f4388j0 = str5;
        this.f4389k0 = enumC0611a;
    }

    public final boolean a() {
        for (String str : this.f4374L) {
            D d6 = E.f4304e;
            if (str != null && (O5.p.g(str, "publish") || O5.p.g(str, "manage") || E.f4305f.contains(str))) {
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
    public final void writeToParcel(Parcel parcel, int i6) {
        String str;
        G5.i.f("dest", parcel);
        parcel.writeString(this.f4373H.name());
        parcel.writeStringList(new ArrayList(this.f4374L));
        parcel.writeString(this.f4375M.name());
        parcel.writeString(this.f4376Q);
        parcel.writeString(this.f4377X);
        parcel.writeByte(this.f4378Y ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f4379Z);
        parcel.writeString(this.f4380a0);
        parcel.writeString(this.f4381b0);
        parcel.writeString(this.f4382c0);
        parcel.writeByte(this.f4383d0 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f4384e0.name());
        parcel.writeByte(this.f4385f0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f4386g0 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.h0);
        parcel.writeString(this.f4387i0);
        parcel.writeString(this.f4388j0);
        EnumC0611a enumC0611a = this.f4389k0;
        if (enumC0611a != null) {
            str = enumC0611a.name();
        } else {
            str = null;
        }
        parcel.writeString(str);
    }

    public s(Parcel parcel) {
        EnumC0615e enumC0615e;
        J j;
        String readString = parcel.readString();
        AbstractC0138j.l(readString, "loginBehavior");
        this.f4373H = r.valueOf(readString);
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        this.f4374L = new HashSet(arrayList);
        String readString2 = parcel.readString();
        if (readString2 != null) {
            enumC0615e = EnumC0615e.valueOf(readString2);
        } else {
            enumC0615e = EnumC0615e.NONE;
        }
        this.f4375M = enumC0615e;
        String readString3 = parcel.readString();
        AbstractC0138j.l(readString3, "applicationId");
        this.f4376Q = readString3;
        String readString4 = parcel.readString();
        AbstractC0138j.l(readString4, "authId");
        this.f4377X = readString4;
        this.f4378Y = parcel.readByte() != 0;
        this.f4379Z = parcel.readString();
        String readString5 = parcel.readString();
        AbstractC0138j.l(readString5, "authType");
        this.f4380a0 = readString5;
        this.f4381b0 = parcel.readString();
        this.f4382c0 = parcel.readString();
        this.f4383d0 = parcel.readByte() != 0;
        String readString6 = parcel.readString();
        if (readString6 != null) {
            j = J.valueOf(readString6);
        } else {
            j = J.FACEBOOK;
        }
        this.f4384e0 = j;
        this.f4385f0 = parcel.readByte() != 0;
        this.f4386g0 = parcel.readByte() != 0;
        String readString7 = parcel.readString();
        AbstractC0138j.l(readString7, "nonce");
        this.h0 = readString7;
        this.f4387i0 = parcel.readString();
        this.f4388j0 = parcel.readString();
        String readString8 = parcel.readString();
        this.f4389k0 = readString8 != null ? EnumC0611a.valueOf(readString8) : null;
    }
}
