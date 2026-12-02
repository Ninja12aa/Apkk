package b4;

import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class a extends h {

    /* renamed from: a, reason: collision with root package name */
    private final String f5385a;

    /* renamed from: b, reason: collision with root package name */
    private final List f5386b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(String str, List list) {
        if (str != null) {
            this.f5385a = str;
            if (list != null) {
                this.f5386b = list;
                return;
            }
            throw new NullPointerException("Null usedDates");
        }
        throw new NullPointerException("Null userAgent");
    }

    @Override // b4.h
    public List b() {
        return this.f5386b;
    }

    @Override // b4.h
    public String c() {
        return this.f5385a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f5385a.equals(hVar.c()) && this.f5386b.equals(hVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f5385a.hashCode() ^ 1000003) * 1000003) ^ this.f5386b.hashCode();
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.f5385a + ", usedDates=" + this.f5386b + "}";
    }
}
