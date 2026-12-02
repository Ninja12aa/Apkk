package t1;

import M1.AbstractC0138j;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.nio.charset.Charset;
import n2.C1483f;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: t1.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1703i implements Parcelable {
    public static final Parcelable.Creator<C1703i> CREATOR = new C1483f(9);

    /* renamed from: H, reason: collision with root package name */
    public final String f12971H;

    /* renamed from: L, reason: collision with root package name */
    public final String f12972L;

    /* renamed from: M, reason: collision with root package name */
    public final String f12973M;

    public C1703i(String str) {
        G5.i.f("encodedHeaderString", str);
        AbstractC0138j.j(str, "encodedHeaderString");
        byte[] decode = Base64.decode(str, 0);
        G5.i.e("decodedBytes", decode);
        Charset charset = O5.a.f3301a;
        try {
            JSONObject jSONObject = new JSONObject(new String(decode, charset));
            String optString = jSONObject.optString("alg");
            G5.i.e("alg", optString);
            boolean z3 = optString.length() > 0 && optString.equals("RS256");
            String optString2 = jSONObject.optString("kid");
            G5.i.e("jsonObj.optString(\"kid\")", optString2);
            boolean z4 = optString2.length() > 0;
            String optString3 = jSONObject.optString("typ");
            G5.i.e("jsonObj.optString(\"typ\")", optString3);
            boolean z6 = optString3.length() > 0;
            if (z3 && z4 && z6) {
                byte[] decode2 = Base64.decode(str, 0);
                G5.i.e("decodedBytes", decode2);
                JSONObject jSONObject2 = new JSONObject(new String(decode2, charset));
                String string = jSONObject2.getString("alg");
                G5.i.e("jsonObj.getString(\"alg\")", string);
                this.f12971H = string;
                String string2 = jSONObject2.getString("typ");
                G5.i.e("jsonObj.getString(\"typ\")", string2);
                this.f12972L = string2;
                String string3 = jSONObject2.getString("kid");
                G5.i.e("jsonObj.getString(\"kid\")", string3);
                this.f12973M = string3;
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
        if (!(obj instanceof C1703i)) {
            return false;
        }
        C1703i c1703i = (C1703i) obj;
        if (G5.i.a(this.f12971H, c1703i.f12971H) && G5.i.a(this.f12972L, c1703i.f12972L) && G5.i.a(this.f12973M, c1703i.f12973M)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f12973M.hashCode() + ((this.f12972L.hashCode() + ((this.f12971H.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("alg", this.f12971H);
        jSONObject.put("typ", this.f12972L);
        jSONObject.put("kid", this.f12973M);
        String jSONObject2 = jSONObject.toString();
        G5.i.e("headerJsonObject.toString()", jSONObject2);
        return jSONObject2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        G5.i.f("dest", parcel);
        parcel.writeString(this.f12971H);
        parcel.writeString(this.f12972L);
        parcel.writeString(this.f12973M);
    }

    public C1703i(Parcel parcel) {
        String readString = parcel.readString();
        AbstractC0138j.l(readString, "alg");
        this.f12971H = readString;
        String readString2 = parcel.readString();
        AbstractC0138j.l(readString2, "typ");
        this.f12972L = readString2;
        String readString3 = parcel.readString();
        AbstractC0138j.l(readString3, "kid");
        this.f12973M = readString3;
    }
}
