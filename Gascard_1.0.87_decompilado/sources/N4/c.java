package N4;

import O2.AbstractC0176c1;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c extends AbstractC0176c1 {

    /* renamed from: L, reason: collision with root package name */
    public final b f2255L;

    /* renamed from: M, reason: collision with root package name */
    public final MethodCall f2256M;

    public c(MethodCall methodCall, MethodChannel.Result result) {
        this.f2256M = methodCall;
        this.f2255L = new b(result);
    }

    @Override // O2.AbstractC0176c1
    public final Object b(String str) {
        return this.f2256M.a(str);
    }

    @Override // O2.AbstractC0176c1
    public final String d() {
        return this.f2256M.f7810a;
    }

    @Override // O2.AbstractC0176c1
    public final d f() {
        return this.f2255L;
    }

    @Override // O2.AbstractC0176c1
    public final boolean g() {
        Object obj = this.f2256M.f7811b;
        if (obj == null) {
            return false;
        }
        if (obj instanceof Map) {
            return ((Map) obj).containsKey("transactionId");
        }
        if (obj instanceof JSONObject) {
            return ((JSONObject) obj).has("transactionId");
        }
        throw new ClassCastException();
    }
}
