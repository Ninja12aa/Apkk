package p259q5;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Arrays;
import p227o5.C3127d;
import p275r5.C3246o;

/* JADX INFO: renamed from: q5.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3192f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3183b f35115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3127d f35116b;

    public /* synthetic */ C3192f0(C3183b c3183b, C3127d c3127d, byte[] bArr) {
        this.f35115a = c3183b;
        this.f35116b = c3127d;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3192f0) {
            C3192f0 c3192f0 = (C3192f0) obj;
            if (C3246o.a(this.f35115a, c3192f0.f35115a) && C3246o.a(this.f35116b, c3192f0.f35116b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f35115a, this.f35116b});
    }

    public final String toString() {
        C3246o.a aVarB = C3246o.b(this);
        aVarB.a(this.f35115a, Constants.KEY);
        aVarB.a(this.f35116b, "feature");
        return aVarB.toString();
    }
}
