package j$.util;

import java.util.Set;

/* loaded from: classes2.dex */
public class x extends o implements Set {
    private static final long serialVersionUID = -9215047833775013803L;

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        return obj == this || this.f12514a.equals(obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f12514a.hashCode();
    }
}
