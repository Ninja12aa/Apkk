package J6;

/* JADX INFO: compiled from: com.google.android.odml:image@@1.0.0-beta1 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3810b;

    public /* synthetic */ e(int i10, int i11, c cVar) {
        this.f3809a = i10;
        this.f3810b = i11;
    }

    @Override // J6.a
    public final int a() {
        return this.f3809a;
    }

    @Override // J6.a
    public final int b() {
        return this.f3810b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f3809a == aVar.a() && this.f3810b == aVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f3809a ^ 1000003) * 1000003) ^ this.f3810b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(65);
        sb2.append("ImageProperties{imageFormat=");
        sb2.append(this.f3809a);
        sb2.append(", storageType=");
        sb2.append(this.f3810b);
        sb2.append("}");
        return sb2.toString();
    }
}
