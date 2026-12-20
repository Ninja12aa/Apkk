package Tc;

/* JADX INFO: compiled from: AppendOnlyLinkedArrayList.java */
/* JADX INFO: loaded from: classes3.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f8192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f8193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8194d;

    public a(int i10) {
        this.f8191a = i10;
        Object[] objArr = new Object[i10 + 1];
        this.f8192b = objArr;
        this.f8193c = objArr;
    }

    public final void a(T t10) {
        int i10 = this.f8194d;
        int i11 = this.f8191a;
        if (i10 == i11) {
            Object[] objArr = new Object[i11 + 1];
            this.f8193c[i11] = objArr;
            this.f8193c = objArr;
            i10 = 0;
        }
        this.f8193c[i10] = t10;
        this.f8194d = i10 + 1;
    }
}
