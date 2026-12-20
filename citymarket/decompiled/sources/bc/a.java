package bc;

import java.util.AbstractList;
import lc.k;

/* loaded from: classes3.dex */
public final class a extends AbstractList implements lc.d {

    /* renamed from: c, reason: collision with root package name */
    public static final a f5300c = new a(new short[0], 0);

    /* renamed from: a, reason: collision with root package name */
    private final short[] f5301a;

    /* renamed from: b, reason: collision with root package name */
    private final int f5302b;

    public a(short[] sArr, int i10) {
        this.f5301a = sArr;
        this.f5302b = i10;
    }

    @Override // lc.d
    public short d(int i10) {
        if (i10 < 0 || i10 >= this.f5302b) {
            throw new k((short) 2, null);
        }
        return this.f5301a[i10];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof lc.d)) {
            return false;
        }
        lc.d dVar = (lc.d) obj;
        if (this.f5302b != dVar.getLength()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f5302b; i10++) {
            if (this.f5301a[i10] != dVar.d(i10)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        if (i10 >= 0 && i10 < this.f5302b) {
            return new Short(this.f5301a[i10]);
        }
        throw new IndexOutOfBoundsException("Index: " + i10);
    }

    @Override // lc.d
    public int getLength() {
        return this.f5302b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return getLength();
    }
}
