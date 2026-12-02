package t1;

import M1.AbstractC0138j;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;
import java.security.spec.InvalidKeySpecException;
import java.util.List;
import n2.C1483f;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: t1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1701g implements Parcelable {
    public static final Parcelable.Creator<C1701g> CREATOR = new C1483f(7);

    /* renamed from: H, reason: collision with root package name */
    public final String f12947H;

    /* renamed from: L, reason: collision with root package name */
    public final String f12948L;

    /* renamed from: M, reason: collision with root package name */
    public final C1703i f12949M;

    /* renamed from: Q, reason: collision with root package name */
    public final C1702h f12950Q;

    /* renamed from: X, reason: collision with root package name */
    public final String f12951X;

    public C1701g(String str, String str2) {
        G5.i.f("expectedNonce", str2);
        AbstractC0138j.j(str, "token");
        AbstractC0138j.j(str2, "expectedNonce");
        boolean z3 = false;
        List q6 = O5.h.q(str, new String[]{"."}, 0, 6);
        if (q6.size() == 3) {
            String str3 = (String) q6.get(0);
            String str4 = (String) q6.get(1);
            String str5 = (String) q6.get(2);
            this.f12947H = str;
            this.f12948L = str2;
            C1703i c1703i = new C1703i(str3);
            this.f12949M = c1703i;
            this.f12950Q = new C1702h(str4, str2);
            try {
                String b6 = T1.b.b(c1703i.f12973M);
                if (b6 != null) {
                    z3 = T1.b.c(T1.b.a(b6), str3 + '.' + str4, str5);
                }
            } catch (IOException | InvalidKeySpecException unused) {
            }
            if (z3) {
                this.f12951X = str5;
                return;
            }
            throw new IllegalArgumentException("Invalid Signature");
        }
        throw new IllegalArgumentException("Invalid IdToken string");
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("token_string", this.f12947H);
        jSONObject.put("expected_nonce", this.f12948L);
        C1703i c1703i = this.f12949M;
        c1703i.getClass();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("alg", c1703i.f12971H);
        jSONObject2.put("typ", c1703i.f12972L);
        jSONObject2.put("kid", c1703i.f12973M);
        jSONObject.put("header", jSONObject2);
        jSONObject.put("claims", this.f12950Q.a());
        jSONObject.put("signature", this.f12951X);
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
        if (!(obj instanceof C1701g)) {
            return false;
        }
        C1701g c1701g = (C1701g) obj;
        if (G5.i.a(this.f12947H, c1701g.f12947H) && G5.i.a(this.f12948L, c1701g.f12948L) && G5.i.a(this.f12949M, c1701g.f12949M) && G5.i.a(this.f12950Q, c1701g.f12950Q) && G5.i.a(this.f12951X, c1701g.f12951X)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f12951X.hashCode() + ((this.f12950Q.hashCode() + ((this.f12949M.hashCode() + ((this.f12948L.hashCode() + ((this.f12947H.hashCode() + 527) * 31)) * 31)) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        G5.i.f("dest", parcel);
        parcel.writeString(this.f12947H);
        parcel.writeString(this.f12948L);
        parcel.writeParcelable(this.f12949M, i6);
        parcel.writeParcelable(this.f12950Q, i6);
        parcel.writeString(this.f12951X);
    }

    public C1701g(Parcel parcel) {
        String readString = parcel.readString();
        AbstractC0138j.l(readString, "token");
        this.f12947H = readString;
        String readString2 = parcel.readString();
        AbstractC0138j.l(readString2, "expectedNonce");
        this.f12948L = readString2;
        Parcelable readParcelable = parcel.readParcelable(C1703i.class.getClassLoader());
        if (readParcelable != null) {
            this.f12949M = (C1703i) readParcelable;
            Parcelable readParcelable2 = parcel.readParcelable(C1702h.class.getClassLoader());
            if (readParcelable2 != null) {
                this.f12950Q = (C1702h) readParcelable2;
                String readString3 = parcel.readString();
                AbstractC0138j.l(readString3, "signature");
                this.f12951X = readString3;
                return;
            }
            throw new IllegalStateException("Required value was null.");
        }
        throw new IllegalStateException("Required value was null.");
    }
}
