package Tc;

/* JADX INFO: compiled from: OpenHashSet.java */
/* JADX INFO: loaded from: classes3.dex */
public final class i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public T[] f8206e;

    public i() {
        this(16, 0.75f);
    }

    public i(int i10) {
        this(i10, 0.75f);
    }

    public i(int i10, float f10) {
        this.f8202a = f10;
        int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(i10 - 1));
        this.f8203b = iNumberOfLeadingZeros - 1;
        this.f8205d = (int) (f10 * iNumberOfLeadingZeros);
        this.f8206e = (T[]) new Object[iNumberOfLeadingZeros];
    }

    public final void a(Gc.b bVar) {
        T t10;
        Object obj;
        Object[] objArr = this.f8206e;
        int i10 = this.f8203b;
        int iHashCode = bVar.hashCode() * (-1640531527);
        int i11 = (iHashCode ^ (iHashCode >>> 16)) & i10;
        Object obj2 = objArr[i11];
        if (obj2 != null) {
            if (obj2.equals(bVar)) {
                return;
            }
            do {
                i11 = (i11 + 1) & i10;
                obj = objArr[i11];
                if (obj == null) {
                }
            } while (!obj.equals(bVar));
            return;
        }
        objArr[i11] = bVar;
        int i12 = this.f8204c + 1;
        this.f8204c = i12;
        if (i12 < this.f8205d) {
            return;
        }
        T[] tArr = this.f8206e;
        int length = tArr.length;
        int i13 = length << 1;
        int i14 = i13 - 1;
        T[] tArr2 = (T[]) new Object[i13];
        while (true) {
            int i15 = i12 - 1;
            if (i12 == 0) {
                this.f8203b = i14;
                this.f8205d = (int) (i13 * this.f8202a);
                this.f8206e = tArr2;
                return;
            }
            do {
                length--;
                t10 = tArr[length];
            } while (t10 == null);
            int iHashCode2 = t10.hashCode() * (-1640531527);
            int i16 = (iHashCode2 ^ (iHashCode2 >>> 16)) & i14;
            if (tArr2[i16] != null) {
                do {
                    i16 = (i16 + 1) & i14;
                } while (tArr2[i16] != null);
            }
            tArr2[i16] = tArr[length];
            i12 = i15;
        }
    }

    public final void b(int i10, int i11, Object[] objArr) {
        int i12;
        Object obj;
        this.f8204c--;
        while (true) {
            int i13 = i10 + 1;
            while (true) {
                i12 = i13 & i11;
                obj = objArr[i12];
                if (obj != null) {
                    int iHashCode = obj.hashCode() * (-1640531527);
                    int i14 = (iHashCode ^ (iHashCode >>> 16)) & i11;
                    if (i10 > i12) {
                        if (i10 >= i14 && i14 > i12) {
                            break;
                        } else {
                            i13 = i12 + 1;
                        }
                    } else if (i10 >= i14 || i14 > i12) {
                        break;
                    } else {
                        i13 = i12 + 1;
                    }
                } else {
                    objArr[i10] = null;
                    return;
                }
            }
            objArr[i10] = obj;
            i10 = i12;
        }
    }
}
