package X4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.p002firebaseauthapi.zzaj;
import com.google.android.gms.internal.p002firebaseauthapi.zzam;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class J extends AbstractC1390a {
    public static final Parcelable.Creator<J> CREATOR = new I(2);

    /* renamed from: a, reason: collision with root package name */
    public final String f7503a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7504b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7505c;

    public J(String str, String str2, String str3) {
        this.f7503a = str;
        this.f7504b = str2;
        this.f7505c = str3;
    }

    public static final J h(JSONObject jSONObject) {
        return new J(jSONObject.getString("credentialId"), jSONObject.getString("name"), jSONObject.getString("displayName"));
    }

    public static zzaj i(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return zzaj.zza(new ArrayList());
        }
        zzam zzg = zzaj.zzg();
        for (int i9 = 0; i9 < jSONArray.length(); i9++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i9);
            zzg.zza(new J(jSONObject.getString("credentialId"), jSONObject.getString("name"), jSONObject.getString("displayName")));
        }
        return zzg.zza();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f7503a, false);
        p8.a.L(parcel, 2, this.f7504b, false);
        p8.a.L(parcel, 3, this.f7505c, false);
        p8.a.S(R8, parcel);
    }
}
