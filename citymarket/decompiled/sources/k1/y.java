package k1;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    private final Object f30031a;

    /* renamed from: b, reason: collision with root package name */
    private final Throwable f30032b;

    public y(Object obj) {
        this.f30031a = obj;
        this.f30032b = null;
    }

    public Throwable a() {
        return this.f30032b;
    }

    public Object b() {
        return this.f30031a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        if (b() != null && b().equals(yVar.b())) {
            return true;
        }
        if (a() == null || yVar.a() == null) {
            return false;
        }
        return a().toString().equals(a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{b(), a()});
    }

    public y(Throwable th) {
        this.f30032b = th;
        this.f30031a = null;
    }
}
