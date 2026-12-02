package U3;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o extends AbstractMap implements Serializable {

    /* renamed from: b0, reason: collision with root package name */
    public static final A4.c f4471b0 = new A4.c(2);

    /* renamed from: L, reason: collision with root package name */
    public final boolean f4473L;

    /* renamed from: M, reason: collision with root package name */
    public n f4474M;

    /* renamed from: Y, reason: collision with root package name */
    public final n f4477Y;

    /* renamed from: Z, reason: collision with root package name */
    public m f4478Z;

    /* renamed from: a0, reason: collision with root package name */
    public m f4479a0;

    /* renamed from: Q, reason: collision with root package name */
    public int f4475Q = 0;

    /* renamed from: X, reason: collision with root package name */
    public int f4476X = 0;

    /* renamed from: H, reason: collision with root package name */
    public final Comparator f4472H = f4471b0;

    public o(boolean z3) {
        this.f4473L = z3;
        this.f4477Y = new n(z3);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private Object writeReplace() {
        return new LinkedHashMap(this);
    }

    public final n a(Object obj, boolean z3) {
        int i6;
        n nVar;
        Comparable comparable;
        n nVar2;
        n nVar3 = this.f4474M;
        A4.c cVar = f4471b0;
        Comparator comparator = this.f4472H;
        if (nVar3 != null) {
            if (comparator == cVar) {
                comparable = (Comparable) obj;
            } else {
                comparable = null;
            }
            while (true) {
                Object obj2 = nVar3.f4467Y;
                if (comparable != null) {
                    i6 = comparable.compareTo(obj2);
                } else {
                    i6 = comparator.compare(obj, obj2);
                }
                if (i6 == 0) {
                    return nVar3;
                }
                if (i6 < 0) {
                    nVar2 = nVar3.f4463L;
                } else {
                    nVar2 = nVar3.f4464M;
                }
                if (nVar2 == null) {
                    break;
                }
                nVar3 = nVar2;
            }
        } else {
            i6 = 0;
        }
        n nVar4 = nVar3;
        if (!z3) {
            return null;
        }
        n nVar5 = this.f4477Y;
        if (nVar4 == null) {
            if (comparator == cVar && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            nVar = new n(this.f4473L, nVar4, obj, nVar5, nVar5.f4466X);
            this.f4474M = nVar;
        } else {
            nVar = new n(this.f4473L, nVar4, obj, nVar5, nVar5.f4466X);
            if (i6 < 0) {
                nVar4.f4463L = nVar;
            } else {
                nVar4.f4464M = nVar;
            }
            b(nVar4, true);
        }
        this.f4475Q++;
        this.f4476X++;
        return nVar;
    }

    public final void b(n nVar, boolean z3) {
        int i6;
        int i7;
        int i8;
        int i9;
        while (nVar != null) {
            n nVar2 = nVar.f4463L;
            n nVar3 = nVar.f4464M;
            int i10 = 0;
            if (nVar2 != null) {
                i6 = nVar2.f4470b0;
            } else {
                i6 = 0;
            }
            if (nVar3 != null) {
                i7 = nVar3.f4470b0;
            } else {
                i7 = 0;
            }
            int i11 = i6 - i7;
            if (i11 == -2) {
                n nVar4 = nVar3.f4463L;
                n nVar5 = nVar3.f4464M;
                if (nVar5 != null) {
                    i9 = nVar5.f4470b0;
                } else {
                    i9 = 0;
                }
                if (nVar4 != null) {
                    i10 = nVar4.f4470b0;
                }
                int i12 = i10 - i9;
                if (i12 != -1 && (i12 != 0 || z3)) {
                    f(nVar3);
                    e(nVar);
                } else {
                    e(nVar);
                }
                if (z3) {
                    return;
                }
            } else if (i11 == 2) {
                n nVar6 = nVar2.f4463L;
                n nVar7 = nVar2.f4464M;
                if (nVar7 != null) {
                    i8 = nVar7.f4470b0;
                } else {
                    i8 = 0;
                }
                if (nVar6 != null) {
                    i10 = nVar6.f4470b0;
                }
                int i13 = i10 - i8;
                if (i13 != 1 && (i13 != 0 || z3)) {
                    e(nVar2);
                    f(nVar);
                } else {
                    f(nVar);
                }
                if (z3) {
                    return;
                }
            } else if (i11 == 0) {
                nVar.f4470b0 = i6 + 1;
                if (z3) {
                    return;
                }
            } else {
                nVar.f4470b0 = Math.max(i6, i7) + 1;
                if (!z3) {
                    return;
                }
            }
            nVar = nVar.f4462H;
        }
    }

    public final void c(n nVar, boolean z3) {
        n nVar2;
        n nVar3;
        int i6;
        if (z3) {
            n nVar4 = nVar.f4466X;
            nVar4.f4465Q = nVar.f4465Q;
            nVar.f4465Q.f4466X = nVar4;
        }
        n nVar5 = nVar.f4463L;
        n nVar6 = nVar.f4464M;
        n nVar7 = nVar.f4462H;
        int i7 = 0;
        if (nVar5 != null && nVar6 != null) {
            if (nVar5.f4470b0 > nVar6.f4470b0) {
                n nVar8 = nVar5.f4464M;
                while (true) {
                    n nVar9 = nVar8;
                    nVar3 = nVar5;
                    nVar5 = nVar9;
                    if (nVar5 == null) {
                        break;
                    } else {
                        nVar8 = nVar5.f4464M;
                    }
                }
            } else {
                n nVar10 = nVar6.f4463L;
                while (true) {
                    nVar2 = nVar6;
                    nVar6 = nVar10;
                    if (nVar6 == null) {
                        break;
                    } else {
                        nVar10 = nVar6.f4463L;
                    }
                }
                nVar3 = nVar2;
            }
            c(nVar3, false);
            n nVar11 = nVar.f4463L;
            if (nVar11 != null) {
                i6 = nVar11.f4470b0;
                nVar3.f4463L = nVar11;
                nVar11.f4462H = nVar3;
                nVar.f4463L = null;
            } else {
                i6 = 0;
            }
            n nVar12 = nVar.f4464M;
            if (nVar12 != null) {
                i7 = nVar12.f4470b0;
                nVar3.f4464M = nVar12;
                nVar12.f4462H = nVar3;
                nVar.f4464M = null;
            }
            nVar3.f4470b0 = Math.max(i6, i7) + 1;
            d(nVar, nVar3);
            return;
        }
        if (nVar5 != null) {
            d(nVar, nVar5);
            nVar.f4463L = null;
        } else if (nVar6 != null) {
            d(nVar, nVar6);
            nVar.f4464M = null;
        } else {
            d(nVar, null);
        }
        b(nVar7, false);
        this.f4475Q--;
        this.f4476X++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f4474M = null;
        this.f4475Q = 0;
        this.f4476X++;
        n nVar = this.f4477Y;
        nVar.f4466X = nVar;
        nVar.f4465Q = nVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        n nVar = null;
        if (obj != null) {
            try {
                nVar = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        if (nVar == null) {
            return false;
        }
        return true;
    }

    public final void d(n nVar, n nVar2) {
        n nVar3 = nVar.f4462H;
        nVar.f4462H = null;
        if (nVar2 != null) {
            nVar2.f4462H = nVar3;
        }
        if (nVar3 != null) {
            if (nVar3.f4463L == nVar) {
                nVar3.f4463L = nVar2;
                return;
            } else {
                nVar3.f4464M = nVar2;
                return;
            }
        }
        this.f4474M = nVar2;
    }

    public final void e(n nVar) {
        int i6;
        int i7;
        n nVar2 = nVar.f4463L;
        n nVar3 = nVar.f4464M;
        n nVar4 = nVar3.f4463L;
        n nVar5 = nVar3.f4464M;
        nVar.f4464M = nVar4;
        if (nVar4 != null) {
            nVar4.f4462H = nVar;
        }
        d(nVar, nVar3);
        nVar3.f4463L = nVar;
        nVar.f4462H = nVar3;
        int i8 = 0;
        if (nVar2 != null) {
            i6 = nVar2.f4470b0;
        } else {
            i6 = 0;
        }
        if (nVar4 != null) {
            i7 = nVar4.f4470b0;
        } else {
            i7 = 0;
        }
        int max = Math.max(i6, i7) + 1;
        nVar.f4470b0 = max;
        if (nVar5 != null) {
            i8 = nVar5.f4470b0;
        }
        nVar3.f4470b0 = Math.max(max, i8) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        m mVar = this.f4478Z;
        if (mVar != null) {
            return mVar;
        }
        m mVar2 = new m(this, 0);
        this.f4478Z = mVar2;
        return mVar2;
    }

    public final void f(n nVar) {
        int i6;
        int i7;
        n nVar2 = nVar.f4463L;
        n nVar3 = nVar.f4464M;
        n nVar4 = nVar2.f4463L;
        n nVar5 = nVar2.f4464M;
        nVar.f4463L = nVar5;
        if (nVar5 != null) {
            nVar5.f4462H = nVar;
        }
        d(nVar, nVar2);
        nVar2.f4464M = nVar;
        nVar.f4462H = nVar2;
        int i8 = 0;
        if (nVar3 != null) {
            i6 = nVar3.f4470b0;
        } else {
            i6 = 0;
        }
        if (nVar5 != null) {
            i7 = nVar5.f4470b0;
        } else {
            i7 = 0;
        }
        int max = Math.max(i6, i7) + 1;
        nVar.f4470b0 = max;
        if (nVar4 != null) {
            i8 = nVar4.f4470b0;
        }
        nVar2.f4470b0 = Math.max(max, i8) + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        n nVar;
        if (obj != null) {
            try {
                nVar = a(obj, false);
            } catch (ClassCastException unused) {
            }
            if (nVar != null) {
                return null;
            }
            return nVar.f4469a0;
        }
        nVar = null;
        if (nVar != null) {
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        m mVar = this.f4479a0;
        if (mVar != null) {
            return mVar;
        }
        m mVar2 = new m(this, 1);
        this.f4479a0 = mVar2;
        return mVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj != null) {
            if (obj2 == null && !this.f4473L) {
                throw new NullPointerException("value == null");
            }
            n a6 = a(obj, true);
            Object obj3 = a6.f4469a0;
            a6.f4469a0 = obj2;
            return obj3;
        }
        throw new NullPointerException("key == null");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0015 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object remove(Object obj) {
        n nVar;
        if (obj != null) {
            try {
                nVar = a(obj, false);
            } catch (ClassCastException unused) {
            }
            if (nVar != null) {
                c(nVar, true);
            }
            if (nVar != null) {
                return null;
            }
            return nVar.f4469a0;
        }
        nVar = null;
        if (nVar != null) {
        }
        if (nVar != null) {
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f4475Q;
    }
}
