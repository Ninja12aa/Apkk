package O2;

import B.AbstractC0025m0;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0333s implements Map.Entry {
    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (AbstractC0226h1.a(getKey(), entry.getKey()) && AbstractC0226h1.a(getValue(), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int hashCode;
        Object key = getKey();
        Object value = getValue();
        int i6 = 0;
        if (key == null) {
            hashCode = 0;
        } else {
            hashCode = key.hashCode();
        }
        if (value != null) {
            i6 = value.hashCode();
        }
        return hashCode ^ i6;
    }

    public final String toString() {
        return AbstractC0025m0.m(String.valueOf(getKey()), "=", String.valueOf(getValue()));
    }
}
