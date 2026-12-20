package J5;

import com.google.android.gms.internal.mlkit_common.z8;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class F5 extends C5 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final F5 f3451e = new F5(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f3452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f3453d;

    public F5(Object[] objArr, int i10) {
        this.f3452c = objArr;
        this.f3453d = i10;
    }

    @Override // J5.C5, J5.C4
    public final int b(Object[] objArr) {
        Object[] objArr2 = this.f3452c;
        int i10 = this.f3453d;
        System.arraycopy(objArr2, 0, objArr, 0, i10);
        return i10;
    }

    @Override // J5.C4
    public final int c() {
        return this.f3453d;
    }

    @Override // J5.C4
    public final int d() {
        return 0;
    }

    @Override // J5.C4
    public final Object[] f() {
        return this.f3452c;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        z8.j(i10, this.f3453d);
        Object obj = this.f3452c[i10];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3453d;
    }
}
