package n1;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private int f13889a = 1;

    public a a(Object obj) {
        int hashCode;
        int i6 = this.f13889a * 31;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        this.f13889a = i6 + hashCode;
        return this;
    }

    public int b() {
        return this.f13889a;
    }

    public final a c(boolean z6) {
        this.f13889a = (this.f13889a * 31) + (z6 ? 1 : 0);
        return this;
    }
}
