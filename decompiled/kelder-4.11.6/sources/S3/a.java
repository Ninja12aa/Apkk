package S3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1157r3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1055e4;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1142p3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1171t3;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final b f3041a;

    /* renamed from: b, reason: collision with root package name */
    public final C1055e4 f3042b;

    /* renamed from: c, reason: collision with root package name */
    public final C1171t3 f3043c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f3044d;

    public a(b bVar, C1055e4 c1055e4, C1171t3 c1171t3, boolean z2) {
        this.f3041a = bVar;
        this.f3042b = c1055e4;
        if (c1171t3 == null) {
            throw new NullPointerException("Null lineBoxParcels");
        }
        this.f3043c = c1171t3;
        this.f3044d = z2;
    }

    public static a a(b bVar) {
        C1142p3 c1142p3 = AbstractC1157r3.f7953T;
        C1171t3 c1171t3 = C1171t3.f7960W;
        return new a(bVar, new C1055e4(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, c1171t3), c1171t3, false);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f3041a.equals(aVar.f3041a) && this.f3042b.equals(aVar.f3042b) && this.f3043c.equals(aVar.f3043c) && this.f3044d == aVar.f3044d;
    }

    public final int hashCode() {
        return ((((((this.f3041a.hashCode() ^ 1000003) * 1000003) ^ this.f3042b.hashCode()) * 1000003) ^ this.f3043c.hashCode()) * 1000003) ^ (true != this.f3044d ? 1237 : 1231);
    }

    public final String toString() {
        return "VkpResults{status=" + this.f3041a.toString() + ", textParcel=" + this.f3042b.toString() + ", lineBoxParcels=" + this.f3043c.toString() + ", fromColdCall=" + this.f3044d + "}";
    }
}
