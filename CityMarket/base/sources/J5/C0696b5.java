package J5;

/* JADX INFO: renamed from: J5.b5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0696b5 extends AbstractC0738h5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f3530d;

    public final C0717e5 a() {
        String str;
        if (this.f3530d == 3 && (str = this.f3527a) != null) {
            return new C0717e5(str, this.f3528b, this.f3529c, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f3527a == null) {
            sb2.append(" libraryName");
        }
        if ((this.f3530d & 1) == 0) {
            sb2.append(" enableFirelog");
        }
        if ((this.f3530d & 2) == 0) {
            sb2.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}
