package L4;

import X2.E2;
import java.io.Serializable;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class c implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: S, reason: collision with root package name */
    public final Class f2366S;

    public c(Enum[] entries) {
        l.f(entries, "entries");
        Class<?> componentType = entries.getClass().getComponentType();
        l.c(componentType);
        this.f2366S = componentType;
    }

    private final Object readResolve() {
        Object[] enumConstants = this.f2366S.getEnumConstants();
        l.e(enumConstants, "getEnumConstants(...)");
        return E2.a((Enum[]) enumConstants);
    }
}
