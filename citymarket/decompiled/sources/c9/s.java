package c9;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class s {

    /* renamed from: b, reason: collision with root package name */
    public static final s f5877b = b((byte) 0);

    /* renamed from: a, reason: collision with root package name */
    private final byte f5878a;

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private byte f5879a;

        private b(byte b10) {
            this.f5879a = b10;
        }

        public s a() {
            return s.b(this.f5879a);
        }

        public b b(boolean z10) {
            this.f5879a = (byte) (z10 ? this.f5879a | 1 : this.f5879a & (-2));
            return this;
        }
    }

    private s(byte b10) {
        this.f5878a = b10;
    }

    public static b a() {
        return new b((byte) 0);
    }

    public static s b(byte b10) {
        return new s(b10);
    }

    private boolean c(int i10) {
        return (i10 & this.f5878a) != 0;
    }

    public boolean d() {
        return c(1);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof s) && this.f5878a == ((s) obj).f5878a;
    }

    public int hashCode() {
        return Arrays.hashCode(new byte[]{this.f5878a});
    }

    public String toString() {
        return "TraceOptions{sampled=" + d() + "}";
    }
}
