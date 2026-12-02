package n1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private int f13892a = 1;

    public a a(Object obj) {
        int hashCode;
        int i6 = this.f13892a * 31;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        this.f13892a = i6 + hashCode;
        return this;
    }

    public int b() {
        return this.f13892a;
    }

    public final a c(boolean z6) {
        this.f13892a = (this.f13892a * 31) + (z6 ? 1 : 0);
        return this;
    }
}
