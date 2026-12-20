package e3;

import com.genexus.android.websockets.WebSocketClient;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.UUID;
import java.util.Vector;

/* loaded from: classes.dex */
public class e implements g0, Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final r3.k f27097a;

    public e(x3.l lVar) {
        this.f27097a = new r3.k(lVar);
    }

    @Override // e3.g0
    public boolean W() {
        return false;
    }

    @Override // e3.g0
    public Object a(String str) {
        return this.f27097a.a(str);
    }

    @Override // e3.g0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Vector m0() {
        return null;
    }

    @Override // e3.g0
    public g0 e() {
        return null;
    }

    @Override // e3.g0
    public int getLength() {
        return this.f27097a.y("Length");
    }

    @Override // e3.g0
    public String getName() {
        return getType();
    }

    @Override // e3.g0
    public String getType() {
        return (String) this.f27097a.a("Type");
    }

    @Override // e3.g0
    public int l() {
        return this.f27097a.y("Decimals");
    }

    @Override // e3.g0
    public boolean n(Object obj) {
        BigDecimal d10;
        if (((obj instanceof r3.l) && ((r3.l) obj).size() == 0) || obj == null) {
            return true;
        }
        if (!"numeric".equalsIgnoreCase(getType()) || l() == 0 || (d10 = u3.g0.f34473r.d(obj.toString())) == null || d10.floatValue() != 0.0f) {
            return obj.toString().equals(v0(false).toString());
        }
        return true;
    }

    @Override // e3.g0
    public Object v0(boolean z10) {
        String type = getType();
        return type != null ? !z10 ? (type.equalsIgnoreCase("datetime") || type.equalsIgnoreCase("dtime") || type.equalsIgnoreCase("time")) ? "0000-00-00T00:00:00" : type.equalsIgnoreCase("date") ? "0000-00-00" : type.equalsIgnoreCase("boolean") ? "false" : type.equalsIgnoreCase("guid") ? new UUID(0L, 0L).toString() : type.equals("numeric") ? WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED : "" : new r3.l(this) : "";
    }
}
