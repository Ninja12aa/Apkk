package X4;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzaag;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class z extends t {
    public static final Parcelable.Creator<z> CREATOR = new I(4);

    /* renamed from: a, reason: collision with root package name */
    public final String f7585a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7586b;

    /* renamed from: c, reason: collision with root package name */
    public final long f7587c;

    /* renamed from: d, reason: collision with root package name */
    public final String f7588d;

    public z(String str, String str2, long j9, String str3) {
        com.google.android.gms.common.internal.D.d(str);
        this.f7585a = str;
        this.f7586b = str2;
        this.f7587c = j9;
        com.google.android.gms.common.internal.D.d(str3);
        this.f7588d = str3;
    }

    public static z k(JSONObject jSONObject) {
        if (jSONObject.has("enrollmentTimestamp")) {
            return new z(jSONObject.optString("uid"), jSONObject.optString("displayName"), jSONObject.optLong("enrollmentTimestamp"), jSONObject.optString("phoneNumber"));
        }
        throw new IllegalArgumentException("An enrollment timestamp in seconds of UTC time since Unix epoch is required to build a PhoneMultiFactorInfo instance.");
    }

    @Override // X4.t
    public final String a() {
        return this.f7585a;
    }

    @Override // X4.t
    public final String f() {
        return this.f7586b;
    }

    @Override // X4.t
    public final long h() {
        return this.f7587c;
    }

    @Override // X4.t
    public final String i() {
        return "phone";
    }

    @Override // X4.t
    public final JSONObject j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("factorIdKey", "phone");
            jSONObject.putOpt("uid", this.f7585a);
            jSONObject.putOpt("displayName", this.f7586b);
            jSONObject.putOpt("enrollmentTimestamp", Long.valueOf(this.f7587c));
            jSONObject.putOpt("phoneNumber", this.f7588d);
            return jSONObject;
        } catch (JSONException e9) {
            Log.d("PhoneMultiFactorInfo", "Failed to jsonify this object");
            throw new zzaag(e9);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f7585a, false);
        p8.a.L(parcel, 2, this.f7586b, false);
        p8.a.Q(parcel, 3, 8);
        parcel.writeLong(this.f7587c);
        p8.a.L(parcel, 4, this.f7588d, false);
        p8.a.S(R8, parcel);
    }
}
