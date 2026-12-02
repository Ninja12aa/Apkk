package w1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final String f13935a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13936b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13937c;

    public o(String str, String str2, String str3) {
        G5.i.f("cloudBridgeURL", str2);
        this.f13935a = str;
        this.f13936b = str2;
        this.f13937c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (G5.i.a(this.f13935a, oVar.f13935a) && G5.i.a(this.f13936b, oVar.f13936b) && G5.i.a(this.f13937c, oVar.f13937c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f13937c.hashCode() + ((this.f13936b.hashCode() + (this.f13935a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "CloudBridgeCredentials(datasetID=" + this.f13935a + ", cloudBridgeURL=" + this.f13936b + ", accessKey=" + this.f13937c + ')';
    }
}
