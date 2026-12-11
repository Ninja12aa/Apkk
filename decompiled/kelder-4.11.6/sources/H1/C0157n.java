package H1;

import N1.AbstractC0166g;
import a5.AbstractC0617a;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.nio.charset.Charset;
import org.json.JSONException;
import org.json.JSONObject;
import x1.W;

/* renamed from: H1.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0157n implements Parcelable {
    public static final Parcelable.Creator<C0157n> CREATOR = new e3.H(19);

    /* renamed from: S, reason: collision with root package name */
    public final String f1967S;

    /* renamed from: T, reason: collision with root package name */
    public final String f1968T;

    /* renamed from: U, reason: collision with root package name */
    public final String f1969U;

    public C0157n(String encodedHeaderString) {
        kotlin.jvm.internal.l.f(encodedHeaderString, "encodedHeaderString");
        AbstractC0166g.l(encodedHeaderString, "encodedHeaderString");
        byte[] decodedBytes = Base64.decode(encodedHeaderString, 0);
        kotlin.jvm.internal.l.e(decodedBytes, "decodedBytes");
        Charset charset = AbstractC0617a.f5265a;
        try {
            JSONObject jSONObject = new JSONObject(new String(decodedBytes, charset));
            String alg = jSONObject.optString("alg");
            kotlin.jvm.internal.l.e(alg, "alg");
            boolean z2 = alg.length() > 0 && alg.equals("RS256");
            String optString = jSONObject.optString("kid");
            kotlin.jvm.internal.l.e(optString, "jsonObj.optString(\"kid\")");
            boolean z6 = optString.length() > 0;
            String optString2 = jSONObject.optString("typ");
            kotlin.jvm.internal.l.e(optString2, "jsonObj.optString(\"typ\")");
            boolean z7 = optString2.length() > 0;
            if (z2 && z6 && z7) {
                byte[] decodedBytes2 = Base64.decode(encodedHeaderString, 0);
                kotlin.jvm.internal.l.e(decodedBytes2, "decodedBytes");
                JSONObject jSONObject2 = new JSONObject(new String(decodedBytes2, charset));
                String string = jSONObject2.getString("alg");
                kotlin.jvm.internal.l.e(string, "jsonObj.getString(\"alg\")");
                this.f1967S = string;
                String string2 = jSONObject2.getString("typ");
                kotlin.jvm.internal.l.e(string2, "jsonObj.getString(\"typ\")");
                this.f1968T = string2;
                String string3 = jSONObject2.getString("kid");
                kotlin.jvm.internal.l.e(string3, "jsonObj.getString(\"kid\")");
                this.f1969U = string3;
                return;
            }
        } catch (JSONException unused) {
        }
        throw new IllegalArgumentException("Invalid Header");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0157n)) {
            return false;
        }
        C0157n c0157n = (C0157n) obj;
        return kotlin.jvm.internal.l.a(this.f1967S, c0157n.f1967S) && kotlin.jvm.internal.l.a(this.f1968T, c0157n.f1968T) && kotlin.jvm.internal.l.a(this.f1969U, c0157n.f1969U);
    }

    public final int hashCode() {
        return this.f1969U.hashCode() + W.a(W.a(527, this.f1967S, 31), this.f1968T, 31);
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("alg", this.f1967S);
        jSONObject.put("typ", this.f1968T);
        jSONObject.put("kid", this.f1969U);
        String jSONObject2 = jSONObject.toString();
        kotlin.jvm.internal.l.e(jSONObject2, "headerJsonObject.toString()");
        return jSONObject2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i5) {
        kotlin.jvm.internal.l.f(dest, "dest");
        dest.writeString(this.f1967S);
        dest.writeString(this.f1968T);
        dest.writeString(this.f1969U);
    }

    public C0157n(Parcel parcel) {
        String readString = parcel.readString();
        AbstractC0166g.n(readString, "alg");
        this.f1967S = readString;
        String readString2 = parcel.readString();
        AbstractC0166g.n(readString2, "typ");
        this.f1968T = readString2;
        String readString3 = parcel.readString();
        AbstractC0166g.n(readString3, "kid");
        this.f1969U = readString3;
    }
}
