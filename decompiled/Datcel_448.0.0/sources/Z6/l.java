package Z6;

import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes.dex */
public final class l implements n {

    /* renamed from: a, reason: collision with root package name */
    public static final l f8212a = new l();

    @Override // Z6.n
    public final ByteBuffer a(Object obj) {
        if (obj == null) {
            return null;
        }
        Object J8 = D2.e.J(obj);
        if (J8 instanceof String) {
            y yVar = y.f8226b;
            String quote = JSONObject.quote((String) J8);
            yVar.getClass();
            return y.d(quote);
        }
        y yVar2 = y.f8226b;
        String obj2 = J8.toString();
        yVar2.getClass();
        return y.d(obj2);
    }

    @Override // Z6.n
    public final Object b(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        try {
            y.f8226b.getClass();
            JSONTokener jSONTokener = new JSONTokener(y.c(byteBuffer));
            Object nextValue = jSONTokener.nextValue();
            if (jSONTokener.more()) {
                throw new IllegalArgumentException("Invalid JSON");
            }
            return nextValue;
        } catch (JSONException e9) {
            throw new IllegalArgumentException("Invalid JSON", e9);
        }
    }
}
