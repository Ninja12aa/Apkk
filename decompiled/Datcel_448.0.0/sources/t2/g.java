package t2;

import kotlin.jvm.internal.k;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f16212a;

    /* renamed from: b, reason: collision with root package name */
    public final String f16213b;

    /* renamed from: c, reason: collision with root package name */
    public final String f16214c;

    public g(String str, String cloudBridgeURL, String str2) {
        k.f(cloudBridgeURL, "cloudBridgeURL");
        this.f16212a = str;
        this.f16213b = cloudBridgeURL;
        this.f16214c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return k.a(this.f16212a, gVar.f16212a) && k.a(this.f16213b, gVar.f16213b) && k.a(this.f16214c, gVar.f16214c);
    }

    public final int hashCode() {
        return this.f16214c.hashCode() + AbstractC1330t.a(this.f16212a.hashCode() * 31, 31, this.f16213b);
    }

    public final String toString() {
        return "CloudBridgeCredentials(datasetID=" + this.f16212a + ", cloudBridgeURL=" + this.f16213b + ", accessKey=" + this.f16214c + ')';
    }
}
