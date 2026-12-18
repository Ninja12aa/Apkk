package j$.util;

import java.util.Set;

/* loaded from: classes2.dex */
public final class m extends i implements Set {
    private static final long serialVersionUID = 487447009682186044L;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        boolean equals;
        if (this == obj) {
            return true;
        }
        synchronized (this.f12481b) {
            equals = this.f12480a.equals(obj);
        }
        return equals;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int hashCode;
        synchronized (this.f12481b) {
            hashCode = this.f12480a.hashCode();
        }
        return hashCode;
    }
}
