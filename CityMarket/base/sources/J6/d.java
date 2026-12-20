package J6;

/* JADX INFO: compiled from: com.google.android.odml:image@@1.0.0-beta1 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f3807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Integer f3808b;

    public final e a() {
        Integer num = this.f3807a;
        if (num != null && this.f3808b != null) {
            return new e(num.intValue(), this.f3808b.intValue(), null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f3807a == null) {
            sb2.append(" imageFormat");
        }
        if (this.f3808b == null) {
            sb2.append(" storageType");
        }
        String strValueOf = String.valueOf(sb2);
        throw new IllegalStateException(p246p8.a.h("Missing required properties:", strValueOf, new StringBuilder(strValueOf.length() + 28)));
    }
}
