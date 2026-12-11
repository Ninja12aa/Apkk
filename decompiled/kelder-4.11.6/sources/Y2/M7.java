package Y2;

import B.AbstractC0020i;

/* loaded from: classes.dex */
public final class M7 {

    /* renamed from: a, reason: collision with root package name */
    public final String f4546a;

    public M7(String str) {
        this.f4546a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof M7) {
            return this.f4546a.equals(((M7) obj).f4546a);
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f4546a.hashCode() ^ 1000003) * 1000003) ^ 1231) * 1000003) ^ 1;
    }

    public final String toString() {
        return AbstractC0020i.m(new StringBuilder("MLKitLoggingOptions{libraryName="), this.f4546a, ", enableFirelog=true, firelogEventType=1}");
    }
}
