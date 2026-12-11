package n3;

import Y2.T;
import Y2.X;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class m extends AbstractC1651b implements Set {

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ int f11365U = 0;
    private static final long serialVersionUID = 912559;

    /* renamed from: T, reason: collision with root package name */
    public transient h f11366T;

    public static int o(int i5) {
        int max = Math.max(i5, 2);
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

    public static m p(int i5, Object... objArr) {
        if (i5 == 0) {
            return C1646C.f11334b0;
        }
        if (i5 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new C1648E(obj);
        }
        int o6 = o(i5);
        Object[] objArr2 = new Object[o6];
        int i6 = o6 - 1;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < i5; i9++) {
            Object obj2 = objArr[i9];
            if (obj2 == null) {
                throw new NullPointerException(android.support.v4.media.session.a.l(i9, "at index "));
            }
            int hashCode = obj2.hashCode();
            int a3 = T.a(hashCode);
            while (true) {
                int i10 = a3 & i6;
                Object obj3 = objArr2[i10];
                if (obj3 == null) {
                    objArr[i8] = obj2;
                    objArr2[i10] = obj2;
                    i7 += hashCode;
                    i8++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                a3++;
            }
        }
        Arrays.fill(objArr, i8, i5, (Object) null);
        if (i8 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new C1648E(obj4);
        }
        if (o(i8) < o6 / 2) {
            return p(i8, objArr);
        }
        int length = objArr.length;
        if (i8 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i8);
        }
        return new C1646C(i7, i6, i8, objArr, objArr2);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // n3.AbstractC1651b
    public h a() {
        h hVar = this.f11366T;
        if (hVar != null) {
            return hVar;
        }
        h q2 = q();
        this.f11366T = q2;
        return q2;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof m) && (this instanceof C1646C)) {
            m mVar = (m) obj;
            mVar.getClass();
            if (mVar instanceof C1646C) {
                if (((C1646C) this).f11336W != obj.hashCode()) {
                    return false;
                }
            }
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        try {
            if (size() == set.size()) {
                return containsAll(set);
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return X.a(this);
    }

    public h q() {
        Object[] array = toArray(AbstractC1651b.f11346S);
        C1653d c1653d = h.f11355T;
        return h.o(array.length, array);
    }

    @Override // n3.AbstractC1651b
    public Object writeReplace() {
        return new l(toArray(AbstractC1651b.f11346S));
    }
}
