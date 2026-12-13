package Y4;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzaag;
import org.json.JSONException;
import org.json.JSONObject;
import v3.AbstractC1390a;

/* renamed from: Y4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0326d extends AbstractC1390a implements X4.E {
    public static final Parcelable.Creator<C0326d> CREATOR = new C0325c(0);

    /* renamed from: a, reason: collision with root package name */
    public String f7952a;

    /* renamed from: b, reason: collision with root package name */
    public String f7953b;

    /* renamed from: c, reason: collision with root package name */
    public String f7954c;

    /* renamed from: d, reason: collision with root package name */
    public String f7955d;

    /* renamed from: e, reason: collision with root package name */
    public Uri f7956e;

    /* renamed from: f, reason: collision with root package name */
    public String f7957f;

    /* renamed from: t, reason: collision with root package name */
    public String f7958t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f7959u;

    /* renamed from: v, reason: collision with root package name */
    public String f7960v;

    public C0326d(String str, String str2, String str3, String str4, String str5, String str6, boolean z8, String str7) {
        this.f7952a = str;
        this.f7953b = str2;
        this.f7957f = str3;
        this.f7958t = str4;
        this.f7954c = str5;
        this.f7955d = str6;
        if (!TextUtils.isEmpty(str6)) {
            this.f7956e = Uri.parse(str6);
        }
        this.f7959u = z8;
        this.f7960v = str7;
    }

    public static C0326d h(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new C0326d(jSONObject.optString("userId"), jSONObject.optString("providerId"), jSONObject.optString("email"), jSONObject.optString("phoneNumber"), jSONObject.optString("displayName"), jSONObject.optString("photoUrl"), jSONObject.optBoolean("isEmailVerified"), jSONObject.optString("rawUserInfo"));
        } catch (JSONException e9) {
            Log.d("DefaultAuthUserInfo", "Failed to unpack UserInfo from JSON");
            throw new zzaag(e9);
        }
    }

    @Override // X4.E
    public final String a() {
        return this.f7952a;
    }

    @Override // X4.E
    public final Uri b() {
        String str = this.f7955d;
        if (!TextUtils.isEmpty(str) && this.f7956e == null) {
            this.f7956e = Uri.parse(str);
        }
        return this.f7956e;
    }

    @Override // X4.E
    public final boolean c() {
        return this.f7959u;
    }

    @Override // X4.E
    public final String d() {
        return this.f7958t;
    }

    @Override // X4.E
    public final String e() {
        return this.f7957f;
    }

    @Override // X4.E
    public final String f() {
        return this.f7954c;
    }

    @Override // X4.E
    public final String g() {
        return this.f7953b;
    }

    public final String i() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("userId", this.f7952a);
            jSONObject.putOpt("providerId", this.f7953b);
            jSONObject.putOpt("displayName", this.f7954c);
            jSONObject.putOpt("photoUrl", this.f7955d);
            jSONObject.putOpt("email", this.f7957f);
            jSONObject.putOpt("phoneNumber", this.f7958t);
            jSONObject.putOpt("isEmailVerified", Boolean.valueOf(this.f7959u));
            jSONObject.putOpt("rawUserInfo", this.f7960v);
            return jSONObject.toString();
        } catch (JSONException e9) {
            Log.d("DefaultAuthUserInfo", "Failed to jsonify this object");
            throw new zzaag(e9);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f7952a, false);
        p8.a.L(parcel, 2, this.f7953b, false);
        p8.a.L(parcel, 3, this.f7954c, false);
        p8.a.L(parcel, 4, this.f7955d, false);
        p8.a.L(parcel, 5, this.f7957f, false);
        p8.a.L(parcel, 6, this.f7958t, false);
        p8.a.Q(parcel, 7, 4);
        parcel.writeInt(this.f7959u ? 1 : 0);
        p8.a.L(parcel, 8, this.f7960v, false);
        p8.a.S(R8, parcel);
    }
}
