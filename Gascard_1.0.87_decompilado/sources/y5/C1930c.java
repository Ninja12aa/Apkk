package y5;

import G5.i;
import P2.AbstractC0522q;
import java.io.Serializable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: y5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1930c implements Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final Class f14140H;

    public C1930c(Enum[] enumArr) {
        i.f("entries", enumArr);
        Class<?> componentType = enumArr.getClass().getComponentType();
        i.c(componentType);
        this.f14140H = componentType;
    }

    private final Object readResolve() {
        Object[] enumConstants = this.f14140H.getEnumConstants();
        i.e("getEnumConstants(...)", enumConstants);
        return AbstractC0522q.a((Enum[]) enumConstants);
    }
}
