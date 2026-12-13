package q2;

import J2.AbstractC0082i;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.nio.charset.Charset;
import org.json.JSONException;
import org.json.JSONObject;
import u7.AbstractC1330t;

/* renamed from: q2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1163h implements Parcelable {
    public static final Parcelable.Creator<C1163h> CREATOR = new o3.s(8);

    /* renamed from: a, reason: collision with root package name */
    public final String f15539a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15540b;

    /* renamed from: c, reason: collision with root package name */
    public final String f15541c;

    public C1163h(String encodedHeaderString) {
        kotlin.jvm.internal.k.f(encodedHeaderString, "encodedHeaderString");
        AbstractC0082i.h(encodedHeaderString, "encodedHeaderString");
        byte[] decodedBytes = Base64.decode(encodedHeaderString, 0);
        kotlin.jvm.internal.k.e(decodedBytes, "decodedBytes");
        Charset charset = P7.a.f5348a;
        try {
            JSONObject jSONObject = new JSONObject(new String(decodedBytes, charset));
            String alg = jSONObject.optString("alg");
            kotlin.jvm.internal.k.e(alg, "alg");
            boolean z8 = alg.length() > 0 && alg.equals("RS256");
            String optString = jSONObject.optString("kid");
            kotlin.jvm.internal.k.e(optString, "jsonObj.optString(\"kid\")");
            boolean z9 = optString.length() > 0;
            String optString2 = jSONObject.optString("typ");
            kotlin.jvm.internal.k.e(optString2, "jsonObj.optString(\"typ\")");
            boolean z10 = optString2.length() > 0;
            if (z8 && z9 && z10) {
                byte[] decodedBytes2 = Base64.decode(encodedHeaderString, 0);
                kotlin.jvm.internal.k.e(decodedBytes2, "decodedBytes");
                JSONObject jSONObject2 = new JSONObject(new String(decodedBytes2, charset));
                String string = jSONObject2.getString("alg");
                kotlin.jvm.internal.k.e(string, "jsonObj.getString(\"alg\")");
                this.f15539a = string;
                String string2 = jSONObject2.getString("typ");
                kotlin.jvm.internal.k.e(string2, "jsonObj.getString(\"typ\")");
                this.f15540b = string2;
                String string3 = jSONObject2.getString("kid");
                kotlin.jvm.internal.k.e(string3, "jsonObj.getString(\"kid\")");
                this.f15541c = string3;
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
        if (!(obj instanceof C1163h)) {
            return false;
        }
        C1163h c1163h = (C1163h) obj;
        return kotlin.jvm.internal.k.a(this.f15539a, c1163h.f15539a) && kotlin.jvm.internal.k.a(this.f15540b, c1163h.f15540b) && kotlin.jvm.internal.k.a(this.f15541c, c1163h.f15541c);
    }

    public final int hashCode() {
        return this.f15541c.hashCode() + AbstractC1330t.a(AbstractC1330t.a(527, 31, this.f15539a), 31, this.f15540b);
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("alg", this.f15539a);
        jSONObject.put("typ", this.f15540b);
        jSONObject.put("kid", this.f15541c);
        String jSONObject2 = jSONObject.toString();
        kotlin.jvm.internal.k.e(jSONObject2, "headerJsonObject.toString()");
        return jSONObject2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i9) {
        kotlin.jvm.internal.k.f(dest, "dest");
        dest.writeString(this.f15539a);
        dest.writeString(this.f15540b);
        dest.writeString(this.f15541c);
    }

    public C1163h(Parcel parcel) {
        String readString = parcel.readString();
        AbstractC0082i.j(readString, "alg");
        this.f15539a = readString;
        String readString2 = parcel.readString();
        AbstractC0082i.j(readString2, "typ");
        this.f15540b = readString2;
        String readString3 = parcel.readString();
        AbstractC0082i.j(readString3, "kid");
        this.f15541c = readString3;
    }
}
