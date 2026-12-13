package J5;

import J3.Y;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import v3.AbstractC1390a;
import x.C1427e;

/* loaded from: classes.dex */
public final class A extends AbstractC1390a {
    public static final Parcelable.Creator<A> CREATOR = new Y(11);

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f3825a;

    /* renamed from: b, reason: collision with root package name */
    public C1427e f3826b;

    /* renamed from: c, reason: collision with root package name */
    public z f3827c;

    public A(Bundle bundle) {
        this.f3825a = bundle;
    }

    public final Map h() {
        if (this.f3826b == null) {
            C1427e c1427e = new C1427e(0);
            Bundle bundle = this.f3825a;
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        c1427e.put(str, str2);
                    }
                }
            }
            this.f3826b = c1427e;
        }
        return this.f3826b;
    }

    public final String i() {
        Bundle bundle = this.f3825a;
        String string = bundle.getString("google.message_id");
        return string == null ? bundle.getString("message_id") : string;
    }

    public final z j() {
        if (this.f3827c == null) {
            Bundle bundle = this.f3825a;
            if (E0.x.B(bundle)) {
                this.f3827c = new z(new E0.x(bundle));
            }
        }
        return this.f3827c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.E(parcel, 2, this.f3825a, false);
        p8.a.S(R8, parcel);
    }
}
