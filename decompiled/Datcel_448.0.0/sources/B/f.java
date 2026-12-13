package B;

/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f205a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f206b;

    /* renamed from: c, reason: collision with root package name */
    public int f207c;

    public f(int i9) {
        this.f205a = 1;
        if (i9 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f206b = new Object[i9];
    }

    public Object a() {
        switch (this.f205a) {
            case 0:
                int i9 = this.f207c;
                if (i9 <= 0) {
                    return null;
                }
                int i10 = i9 - 1;
                Object[] objArr = this.f206b;
                Object obj = objArr[i10];
                objArr[i10] = null;
                this.f207c = i9 - 1;
                return obj;
            default:
                int i11 = this.f207c;
                if (i11 <= 0) {
                    return null;
                }
                int i12 = i11 - 1;
                Object[] objArr2 = this.f206b;
                Object obj2 = objArr2[i12];
                kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
                objArr2[i12] = null;
                this.f207c--;
                return obj2;
        }
    }

    public void b(c cVar) {
        int i9 = this.f207c;
        Object[] objArr = this.f206b;
        if (i9 < objArr.length) {
            objArr[i9] = cVar;
            this.f207c = i9 + 1;
        }
    }

    public boolean c(Object instance) {
        Object[] objArr;
        boolean z8;
        kotlin.jvm.internal.k.f(instance, "instance");
        int i9 = this.f207c;
        int i10 = 0;
        while (true) {
            objArr = this.f206b;
            if (i10 >= i9) {
                z8 = false;
                break;
            }
            if (objArr[i10] == instance) {
                z8 = true;
                break;
            }
            i10++;
        }
        if (z8) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i11 = this.f207c;
        if (i11 >= objArr.length) {
            return false;
        }
        objArr[i11] = instance;
        this.f207c = i11 + 1;
        return true;
    }

    public f() {
        this.f205a = 0;
        this.f206b = new Object[256];
    }
}
