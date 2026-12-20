package p143j0;

/* JADX INFO: compiled from: Pools.java */
/* JADX INFO: loaded from: classes.dex */
public class b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f30517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30518b;

    public b(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f30517a = new Object[i10];
    }

    public final T a() {
        int i10 = this.f30518b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object[] objArr = this.f30517a;
        T t10 = (T) objArr[i11];
        objArr[i11] = null;
        this.f30518b = i10 - 1;
        return t10;
    }

    public final void b(androidx.constraintlayout.solver.b bVar) {
        int i10 = this.f30518b;
        Object[] objArr = this.f30517a;
        if (i10 < objArr.length) {
            objArr[i10] = bVar;
            this.f30518b = i10 + 1;
        }
    }
}
