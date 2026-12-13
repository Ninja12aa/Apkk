package x4;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* renamed from: x4.W, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1461W extends AbstractC1445F implements Set {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f17514c = 0;
    private static final long serialVersionUID = 912559;

    /* renamed from: b, reason: collision with root package name */
    public transient AbstractC1451L f17515b;

    public static int B(int i9) {
        int max = Math.max(i9, 2);
        if (max >= 751619276) {
            if (max < 1073741824) {
                return 1073741824;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int highestOneBit = Integer.highestOneBit(max - 1) << 1;
        while (highestOneBit * 0.7d < max) {
            highestOneBit <<= 1;
        }
        return highestOneBit;
    }

    public static AbstractC1461W C(int i9, Object... objArr) {
        if (i9 == 0) {
            return o0.f17581w;
        }
        if (i9 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new v0(obj);
        }
        int B8 = B(i9);
        Object[] objArr2 = new Object[B8];
        int i10 = B8 - 1;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < i9; i13++) {
            Object obj2 = objArr[i13];
            if (obj2 == null) {
                throw new NullPointerException(h.e.i(i13, "at index "));
            }
            int hashCode = obj2.hashCode();
            int q4 = AbstractC1484t.q(hashCode);
            while (true) {
                int i14 = q4 & i10;
                Object obj3 = objArr2[i14];
                if (obj3 == null) {
                    objArr[i12] = obj2;
                    objArr2[i14] = obj2;
                    i11 += hashCode;
                    i12++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                q4++;
            }
        }
        Arrays.fill(objArr, i12, i9, (Object) null);
        if (i12 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new v0(obj4);
        }
        if (B(i12) < B8 / 2) {
            return C(i12, objArr);
        }
        int length = objArr.length;
        if (i12 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i12);
        }
        return new o0(objArr, i11, objArr2, i10, i12);
    }

    public static AbstractC1461W D(Collection collection) {
        if ((collection instanceof AbstractC1461W) && !(collection instanceof SortedSet)) {
            AbstractC1461W abstractC1461W = (AbstractC1461W) collection;
            if (!abstractC1461W.z()) {
                return abstractC1461W;
            }
        }
        Object[] array = collection.toArray();
        return C(array.length, array);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public AbstractC1451L E() {
        Object[] array = toArray(AbstractC1445F.f17489a);
        C1448I c1448i = AbstractC1451L.f17499b;
        return AbstractC1451L.B(array.length, array);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC1461W) && (this instanceof o0)) {
            AbstractC1461W abstractC1461W = (AbstractC1461W) obj;
            abstractC1461W.getClass();
            if ((abstractC1461W instanceof o0) && hashCode() != obj.hashCode()) {
                return false;
            }
        }
        return AbstractC1484t.g(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return AbstractC1484t.k(this);
    }

    @Override // x4.AbstractC1445F
    public AbstractC1451L i() {
        AbstractC1451L abstractC1451L = this.f17515b;
        if (abstractC1451L != null) {
            return abstractC1451L;
        }
        AbstractC1451L E8 = E();
        this.f17515b = E8;
        return E8;
    }

    @Override // x4.AbstractC1445F
    public Object writeReplace() {
        return new C1460V(toArray(AbstractC1445F.f17489a));
    }
}
