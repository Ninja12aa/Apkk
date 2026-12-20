package wb;

import java.util.AbstractList;

/* loaded from: classes3.dex */
final class d extends AbstractList implements lc.e {

    /* renamed from: a, reason: collision with root package name */
    private final String[] f35514a;

    /* renamed from: b, reason: collision with root package name */
    private final int f35515b;

    /* renamed from: c, reason: collision with root package name */
    private final int f35516c;

    public d(String[] strArr, boolean z10) {
        this.f35514a = strArr;
        this.f35515b = strArr.length >> 1;
        this.f35516c = !z10 ? 1 : 0;
    }

    @Override // lc.e
    public boolean Y(String str) {
        if (str == null) {
            for (int i10 = 0; i10 < this.f35515b; i10++) {
                if (this.f35514a[(i10 << 1) + this.f35516c] == null) {
                    return true;
                }
            }
        } else {
            for (int i11 = 0; i11 < this.f35515b; i11++) {
                if (str.equals(this.f35514a[(i11 << 1) + this.f35516c])) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        if (i10 >= 0 && i10 < this.f35515b) {
            return this.f35514a[(i10 << 1) + this.f35516c];
        }
        throw new IndexOutOfBoundsException("Index: " + i10);
    }

    public int getLength() {
        return this.f35515b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return getLength();
    }
}
