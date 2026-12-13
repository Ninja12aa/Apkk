package C7;

import java.io.Serializable;
import kotlin.jvm.internal.k;
import o4.AbstractC1032b;

/* loaded from: classes.dex */
public final class c implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Class f1193a;

    public c(Enum[] entries) {
        k.f(entries, "entries");
        Class<?> componentType = entries.getClass().getComponentType();
        k.c(componentType);
        this.f1193a = componentType;
    }

    private final Object readResolve() {
        Object[] enumConstants = this.f1193a.getEnumConstants();
        k.e(enumConstants, "getEnumConstants(...)");
        return AbstractC1032b.q((Enum[]) enumConstants);
    }
}
