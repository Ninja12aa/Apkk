package J5;

import com.google.android.gms.internal.mlkit_common.z8;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class J5 extends C5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f3470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f3471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f3472e;

    public J5(Object[] objArr, int i10, int i11) {
        this.f3470c = objArr;
        this.f3471d = i10;
        this.f3472e = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        z8.j(i10, this.f3472e);
        Object obj = this.f3470c[i10 + i10 + this.f3471d];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3472e;
    }
}
