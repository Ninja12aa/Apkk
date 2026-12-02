package g5;

import O2.J6;
import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: g5.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1016j implements InterfaceC1018l {

    /* renamed from: a, reason: collision with root package name */
    public static final C1016j f7645a = new Object();

    @Override // g5.InterfaceC1018l
    public final ByteBuffer a(Object obj) {
        if (obj == null) {
            return null;
        }
        Object a6 = J6.a(obj);
        if (a6 instanceof String) {
            C1026t c1026t = C1026t.f7652b;
            String quote = JSONObject.quote((String) a6);
            c1026t.getClass();
            return C1026t.d(quote);
        }
        C1026t c1026t2 = C1026t.f7652b;
        String obj2 = a6.toString();
        c1026t2.getClass();
        return C1026t.d(obj2);
    }

    @Override // g5.InterfaceC1018l
    public final Object b(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        try {
            C1026t.f7652b.getClass();
            JSONTokener jSONTokener = new JSONTokener(C1026t.c(byteBuffer));
            Object nextValue = jSONTokener.nextValue();
            if (!jSONTokener.more()) {
                return nextValue;
            }
            throw new IllegalArgumentException("Invalid JSON");
        } catch (JSONException e5) {
            throw new IllegalArgumentException("Invalid JSON", e5);
        }
    }
}
