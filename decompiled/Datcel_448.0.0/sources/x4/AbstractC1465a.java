package x4;

import java.util.Map;

/* renamed from: x4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1465a extends AbstractC1478n {
    private static final long serialVersionUID = 6588350623831699109L;

    public AbstractC1465a(Map map) {
        if (!map.isEmpty()) {
            throw new IllegalArgumentException();
        }
        this.f17574d = map;
    }

    @Override // x4.AbstractC1481q
    public final Map a() {
        Map map = this.f17592c;
        if (map != null) {
            return map;
        }
        Map d4 = d();
        this.f17592c = d4;
        return d4;
    }
}
