package G1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1087a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f1088b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1089c;

    public /* synthetic */ p(int i6, String str, boolean z3) {
        this.f1087a = i6;
        this.f1089c = str;
        this.f1088b = z3;
    }

    public String toString() {
        String str;
        switch (this.f1087a) {
            case 0:
                if (this.f1088b) {
                    str = "Applink";
                } else {
                    str = "Unclassified";
                }
                String str2 = this.f1089c;
                if (str2 != null) {
                    return str + '(' + str2 + ')';
                }
                return str;
            default:
                return super.toString();
        }
    }

    public p(String str, boolean z3) {
        this.f1087a = 1;
        this.f1088b = z3;
        this.f1089c = str;
    }
}
