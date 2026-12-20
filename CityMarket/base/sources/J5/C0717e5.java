package J5;

/* JADX INFO: renamed from: J5.e5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0717e5 extends AbstractC0745i5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3547c;

    public /* synthetic */ C0717e5(String str, boolean z10, int i10, C0703c5 c0703c5) {
        this.f3545a = str;
        this.f3546b = z10;
        this.f3547c = i10;
    }

    @Override // J5.AbstractC0745i5
    public final int a() {
        return this.f3547c;
    }

    @Override // J5.AbstractC0745i5
    public final String b() {
        return this.f3545a;
    }

    @Override // J5.AbstractC0745i5
    public final boolean c() {
        return this.f3546b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0745i5) {
            AbstractC0745i5 abstractC0745i5 = (AbstractC0745i5) obj;
            if (this.f3545a.equals(abstractC0745i5.b()) && this.f3546b == abstractC0745i5.c() && this.f3547c == abstractC0745i5.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f3545a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f3546b ? 1237 : 1231)) * 1000003) ^ this.f3547c;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MLKitLoggingOptions{libraryName=");
        sb2.append(this.f3545a);
        sb2.append(", enableFirelog=");
        sb2.append(this.f3546b);
        sb2.append(", firelogEventType=");
        return p183l7.h.g(sb2, this.f3547c, "}");
    }
}
