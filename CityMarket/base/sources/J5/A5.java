package J5;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class A5 extends C2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C5 f3414c;

    public A5(C5 c10, int i10) {
        super(c10.size(), i10);
        this.f3414c = c10;
    }

    @Override // J5.C2
    public final Object a(int i10) {
        return this.f3414c.get(i10);
    }
}
