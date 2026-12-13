package K3;

import J3.Y;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.D;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class h extends AbstractC1390a {
    public static final Parcelable.Creator<h> CREATOR = new Y(18);

    /* renamed from: a, reason: collision with root package name */
    public final d f4087a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4088b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4089c;

    public h(d dVar, String str, String str2) {
        D.g(dVar);
        this.f4087a = dVar;
        this.f4089c = str;
        this.f4088b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        String str = this.f4089c;
        if (str == null) {
            if (hVar.f4089c != null) {
                return false;
            }
        } else if (!str.equals(hVar.f4089c)) {
            return false;
        }
        if (!this.f4087a.equals(hVar.f4087a)) {
            return false;
        }
        String str2 = hVar.f4088b;
        String str3 = this.f4088b;
        if (str3 == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str3.equals(str2)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        String str = this.f4089c;
        int hashCode = this.f4087a.hashCode() + (((str == null ? 0 : str.hashCode()) + 31) * 31);
        String str2 = this.f4088b;
        return (hashCode * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        d dVar = this.f4087a;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("keyHandle", Base64.encodeToString(dVar.f4077b, 11));
            f fVar = dVar.f4078c;
            if (fVar != f.UNKNOWN) {
                jSONObject.put("version", fVar.f4082a);
            }
            ArrayList arrayList = dVar.f4079d;
            if (arrayList != null) {
                jSONObject.put("transports", arrayList.toString());
            }
            String str = this.f4089c;
            if (str != null) {
                jSONObject.put("challenge", str);
            }
            String str2 = this.f4088b;
            if (str2 != null) {
                jSONObject.put("appId", str2);
            }
            return jSONObject.toString();
        } catch (JSONException e9) {
            throw new RuntimeException(e9);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.K(parcel, 2, this.f4087a, i9, false);
        p8.a.L(parcel, 3, this.f4089c, false);
        p8.a.L(parcel, 4, this.f4088b, false);
        p8.a.S(R8, parcel);
    }
}
