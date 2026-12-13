package P2;

import kotlin.jvm.internal.k;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public String f5302a;

    /* renamed from: b, reason: collision with root package name */
    public String f5303b;

    /* renamed from: c, reason: collision with root package name */
    public Long f5304c;

    public a(String str) {
        Long valueOf = Long.valueOf(System.currentTimeMillis() / PipesIterator.DEFAULT_QUEUE_SIZE);
        this.f5304c = valueOf;
        this.f5303b = str;
        StringBuffer stringBuffer = new StringBuffer("error_log_");
        stringBuffer.append(valueOf.longValue());
        stringBuffer.append(".json");
        String stringBuffer2 = stringBuffer.toString();
        k.e(stringBuffer2, "StringBuffer()\n         …)\n            .toString()");
        this.f5302a = stringBuffer2;
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long l = this.f5304c;
            if (l != null) {
                jSONObject.put("timestamp", l);
            }
            jSONObject.put("error_message", this.f5303b);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return super.toString();
        }
        String jSONObject2 = jSONObject.toString();
        k.e(jSONObject2, "params.toString()");
        return jSONObject2;
    }
}
