package F2;

/* loaded from: classes.dex */
public final class P {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1528a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1529b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f1530c;

    public /* synthetic */ P(int i5, String str, boolean z2) {
        this.f1528a = i5;
        this.f1529b = str;
        this.f1530c = z2;
    }

    public String toString() {
        switch (this.f1528a) {
            case 1:
                String str = this.f1529b;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
                sb.append("{");
                sb.append(str);
                sb.append("}");
                sb.append(this.f1530c);
                return sb.toString();
            default:
                return super.toString();
        }
    }
}
