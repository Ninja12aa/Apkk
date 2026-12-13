package Y4;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;
import v3.InterfaceC1391b;

/* renamed from: Y4.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0330h implements InterfaceC1391b {
    public static final Parcelable.Creator<C0330h> CREATOR = new C0325c(2);

    /* renamed from: a, reason: collision with root package name */
    public final long f7978a;

    /* renamed from: b, reason: collision with root package name */
    public final long f7979b;

    public C0330h(long j9, long j10) {
        this.f7978a = j9;
        this.f7979b = j10;
    }

    public static C0330h a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new C0330h(jSONObject.getLong("lastSignInTimestamp"), jSONObject.getLong("creationTimestamp"));
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 8);
        parcel.writeLong(this.f7978a);
        p8.a.Q(parcel, 2, 8);
        parcel.writeLong(this.f7979b);
        p8.a.S(R8, parcel);
    }
}
