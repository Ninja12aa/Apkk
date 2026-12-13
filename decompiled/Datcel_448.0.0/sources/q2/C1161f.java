package q2;

import J2.AbstractC0082i;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;
import java.security.spec.InvalidKeySpecException;
import java.util.List;
import org.json.JSONObject;
import u7.AbstractC1330t;

/* renamed from: q2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1161f implements Parcelable {
    public static final Parcelable.Creator<C1161f> CREATOR = new o3.s(6);

    /* renamed from: a, reason: collision with root package name */
    public final String f15514a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15515b;

    /* renamed from: c, reason: collision with root package name */
    public final C1163h f15516c;

    /* renamed from: d, reason: collision with root package name */
    public final C1162g f15517d;

    /* renamed from: e, reason: collision with root package name */
    public final String f15518e;

    public C1161f(String str, String expectedNonce) {
        kotlin.jvm.internal.k.f(expectedNonce, "expectedNonce");
        AbstractC0082i.h(str, "token");
        AbstractC0082i.h(expectedNonce, "expectedNonce");
        boolean z8 = false;
        List O5 = P7.h.O(str, new String[]{"."}, 0, 6);
        if (O5.size() != 3) {
            throw new IllegalArgumentException("Invalid IdToken string");
        }
        String str2 = (String) O5.get(0);
        String str3 = (String) O5.get(1);
        String str4 = (String) O5.get(2);
        this.f15514a = str;
        this.f15515b = expectedNonce;
        C1163h c1163h = new C1163h(str2);
        this.f15516c = c1163h;
        this.f15517d = new C1162g(str3, expectedNonce);
        try {
            String k2 = P7.i.k(c1163h.f15541c);
            if (k2 != null) {
                z8 = P7.i.y(P7.i.j(k2), str2 + '.' + str3, str4);
            }
        } catch (IOException | InvalidKeySpecException unused) {
        }
        if (!z8) {
            throw new IllegalArgumentException("Invalid Signature");
        }
        this.f15518e = str4;
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("token_string", this.f15514a);
        jSONObject.put("expected_nonce", this.f15515b);
        C1163h c1163h = this.f15516c;
        c1163h.getClass();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("alg", c1163h.f15539a);
        jSONObject2.put("typ", c1163h.f15540b);
        jSONObject2.put("kid", c1163h.f15541c);
        jSONObject.put("header", jSONObject2);
        jSONObject.put("claims", this.f15517d.a());
        jSONObject.put("signature", this.f15518e);
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1161f)) {
            return false;
        }
        C1161f c1161f = (C1161f) obj;
        return kotlin.jvm.internal.k.a(this.f15514a, c1161f.f15514a) && kotlin.jvm.internal.k.a(this.f15515b, c1161f.f15515b) && kotlin.jvm.internal.k.a(this.f15516c, c1161f.f15516c) && kotlin.jvm.internal.k.a(this.f15517d, c1161f.f15517d) && kotlin.jvm.internal.k.a(this.f15518e, c1161f.f15518e);
    }

    public final int hashCode() {
        return this.f15518e.hashCode() + ((this.f15517d.hashCode() + ((this.f15516c.hashCode() + AbstractC1330t.a(AbstractC1330t.a(527, 31, this.f15514a), 31, this.f15515b)) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i9) {
        kotlin.jvm.internal.k.f(dest, "dest");
        dest.writeString(this.f15514a);
        dest.writeString(this.f15515b);
        dest.writeParcelable(this.f15516c, i9);
        dest.writeParcelable(this.f15517d, i9);
        dest.writeString(this.f15518e);
    }

    public C1161f(Parcel parcel) {
        String readString = parcel.readString();
        AbstractC0082i.j(readString, "token");
        this.f15514a = readString;
        String readString2 = parcel.readString();
        AbstractC0082i.j(readString2, "expectedNonce");
        this.f15515b = readString2;
        Parcelable readParcelable = parcel.readParcelable(C1163h.class.getClassLoader());
        if (readParcelable != null) {
            this.f15516c = (C1163h) readParcelable;
            Parcelable readParcelable2 = parcel.readParcelable(C1162g.class.getClassLoader());
            if (readParcelable2 != null) {
                this.f15517d = (C1162g) readParcelable2;
                String readString3 = parcel.readString();
                AbstractC0082i.j(readString3, "signature");
                this.f15518e = readString3;
                return;
            }
            throw new IllegalStateException("Required value was null.");
        }
        throw new IllegalStateException("Required value was null.");
    }
}
