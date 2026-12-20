package p107gc;

import java.io.Serializable;
import net.jcip.annotations.Immutable;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class T1 implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T1 f27982b = new T1("DEF");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27983a;

    public T1(String str) {
        if (str == null) {
            throw new IllegalArgumentException("The compression algorithm name must not be null");
        }
        this.f27983a = str;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof T1)) {
            if (this.f27983a.equals(obj.toString())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f27983a.hashCode();
    }

    public final String toString() {
        return this.f27983a;
    }
}
