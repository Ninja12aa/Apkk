package X4;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzaag;
import com.google.android.gms.internal.p002firebaseauthapi.zzair;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class C extends t {
    public static final Parcelable.Creator<C> CREATOR = new I(6);

    /* renamed from: a, reason: collision with root package name */
    public final String f7481a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7482b;

    /* renamed from: c, reason: collision with root package name */
    public final long f7483c;

    /* renamed from: d, reason: collision with root package name */
    public final zzair f7484d;

    public C(String str, String str2, long j9, zzair zzairVar) {
        com.google.android.gms.common.internal.D.d(str);
        this.f7481a = str;
        this.f7482b = str2;
        this.f7483c = j9;
        com.google.android.gms.common.internal.D.h(zzairVar, "totpInfo cannot be null.");
        this.f7484d = zzairVar;
    }

    public static C k(JSONObject jSONObject) {
        if (!jSONObject.has("enrollmentTimestamp")) {
            throw new IllegalArgumentException("An enrollment timestamp in seconds of UTC time since Unix epoch is required to build a TotpMultiFactorInfo instance.");
        }
        long optLong = jSONObject.optLong("enrollmentTimestamp");
        if (jSONObject.opt("totpInfo") == null) {
            throw new IllegalArgumentException("A totpInfo is required to build a TotpMultiFactorInfo instance.");
        }
        return new C(jSONObject.optString("uid"), jSONObject.optString("displayName"), optLong, new zzair());
    }

    @Override // X4.t
    public final String a() {
        return this.f7481a;
    }

    @Override // X4.t
    public final String f() {
        return this.f7482b;
    }

    @Override // X4.t
    public final long h() {
        return this.f7483c;
    }

    @Override // X4.t
    public final String i() {
        return "totp";
    }

    @Override // X4.t
    public final JSONObject j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("factorIdKey", "totp");
            jSONObject.putOpt("uid", this.f7481a);
            jSONObject.putOpt("displayName", this.f7482b);
            jSONObject.putOpt("enrollmentTimestamp", Long.valueOf(this.f7483c));
            jSONObject.putOpt("totpInfo", this.f7484d);
            return jSONObject;
        } catch (JSONException e9) {
            Log.d("TotpMultiFactorInfo", "Failed to jsonify this object");
            throw new zzaag(e9);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f7481a, false);
        p8.a.L(parcel, 2, this.f7482b, false);
        p8.a.Q(parcel, 3, 8);
        parcel.writeLong(this.f7483c);
        p8.a.K(parcel, 4, this.f7484d, i9, false);
        p8.a.S(R8, parcel);
    }
}
