package O3;

import O2.AbstractC0332r8;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class w extends AbstractC1868a {
    public static final Parcelable.Creator<w> CREATOR = new W2.F(14);

    /* renamed from: H, reason: collision with root package name */
    public final Bundle f3280H;

    /* renamed from: L, reason: collision with root package name */
    public Y.f f3281L;

    /* renamed from: M, reason: collision with root package name */
    public v f3282M;

    public w(Bundle bundle) {
        this.f3280H = bundle;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [Y.f, Y.k] */
    public final Map b() {
        if (this.f3281L == null) {
            ?? kVar = new Y.k(0);
            Bundle bundle = this.f3280H;
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        kVar.put(str, str2);
                    }
                }
            }
            this.f3281L = kVar;
        }
        return this.f3281L;
    }

    public final String c() {
        Bundle bundle = this.f3280H;
        String string = bundle.getString("google.message_id");
        if (string == null) {
            return bundle.getString("message_id");
        }
        return string;
    }

    public final v d() {
        if (this.f3282M == null) {
            Bundle bundle = this.f3280H;
            if (Q3.c.z(bundle)) {
                this.f3282M = new v(new Q3.c(bundle));
            }
        }
        return this.f3282M;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.a(parcel, 2, this.f3280H);
        AbstractC0332r8.m(parcel, l4);
    }
}
