package J5;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class K5 extends D5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f3475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f3476e;

    static {
        new K5(null, new Object[0], 0);
    }

    private K5(Object obj, Object[] objArr, int i10) {
        this.f3475d = objArr;
        this.f3476e = i10;
    }

    public static K5 d(Object[] objArr) {
        objArr[0].getClass();
        objArr[1].getClass();
        return new K5(null, objArr, 1);
    }

    @Override // J5.D5
    public final J5 a() {
        return new J5(this.f3475d, 1, this.f3476e);
    }

    @Override // J5.D5
    public final H5 b() {
        return new H5(this, this.f3475d, 0, this.f3476e);
    }

    @Override // J5.D5
    public final I5 c() {
        return new I5(this, new J5(this.f3475d, 0, this.f3476e));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // J5.D5, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj != null && this.f3476e == 1) {
            Object[] objArr = this.f3475d;
            Object obj3 = objArr[0];
            obj3.getClass();
            if (obj3.equals(obj)) {
                obj2 = objArr[1];
                obj2.getClass();
            } else {
                obj2 = null;
            }
        } else {
            obj2 = null;
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f3476e;
    }
}
