package X2;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class Z4 implements Map, Serializable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f3762S;

    /* renamed from: T, reason: collision with root package name */
    public final transient Object[] f3763T;

    /* renamed from: U, reason: collision with root package name */
    public transient AbstractCollection f3764U;

    /* renamed from: V, reason: collision with root package name */
    public transient AbstractCollection f3765V;

    /* renamed from: W, reason: collision with root package name */
    public transient AbstractCollection f3766W;

    public /* synthetic */ Z4(int i5, Object[] objArr) {
        this.f3762S = i5;
        this.f3763T = objArr;
    }

    @Override // java.util.Map
    public final void clear() {
        switch (this.f3762S) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.f3762S) {
            case 0:
                if (get(obj) != null) {
                }
                break;
            default:
                if (get(obj) != null) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        switch (this.f3762S) {
            case 0:
                Y4 y42 = (Y4) this.f3766W;
                if (y42 == null) {
                    y42 = new Y4(1, this.f3763T);
                    this.f3766W = y42;
                }
                return y42.contains(obj);
            default:
                Y2.E e6 = (Y2.E) this.f3766W;
                if (e6 == null) {
                    e6 = new Y2.E(1, this.f3763T);
                    this.f3766W = e6;
                }
                return e6.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.f3762S) {
            case 0:
                W4 w42 = (W4) this.f3764U;
                if (w42 != null) {
                    return w42;
                }
                W4 w43 = new W4(this, this.f3763T);
                this.f3764U = w43;
                return w43;
            default:
                Y2.C c6 = (Y2.C) this.f3764U;
                if (c6 != null) {
                    return c6;
                }
                Y2.C c7 = new Y2.C(this, this.f3763T);
                this.f3764U = c7;
                return c7;
        }
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        switch (this.f3762S) {
            case 0:
                if (this != obj) {
                    if (obj instanceof Map) {
                        break;
                    }
                }
                break;
            default:
                if (this != obj) {
                    if (obj instanceof Map) {
                        break;
                    }
                }
                break;
        }
        return entrySet().equals(((Map) obj).entrySet());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object get(java.lang.Object r4) {
        /*
            r3 = this;
            int r0 = r3.f3762S
            switch(r0) {
                case 0: goto L23;
                default: goto L5;
            }
        L5:
            r0 = 0
            if (r4 != 0) goto La
        L8:
            r4 = r0
            goto L1e
        La:
            r1 = 0
            java.lang.Object[] r2 = r3.f3763T
            r1 = r2[r1]
            java.util.Objects.requireNonNull(r1)
            boolean r4 = r1.equals(r4)
            if (r4 == 0) goto L8
            r4 = 1
            r4 = r2[r4]
            java.util.Objects.requireNonNull(r4)
        L1e:
            if (r4 != 0) goto L21
            goto L22
        L21:
            r0 = r4
        L22:
            return r0
        L23:
            r0 = 0
            if (r4 != 0) goto L28
        L26:
            r4 = r0
            goto L3c
        L28:
            java.lang.Object[] r1 = r3.f3763T
            r2 = 0
            r2 = r1[r2]
            r2.getClass()
            boolean r4 = r2.equals(r4)
            if (r4 == 0) goto L26
            r4 = 1
            r4 = r1[r4]
            r4.getClass()
        L3c:
            if (r4 != 0) goto L3f
            goto L40
        L3f:
            r0 = r4
        L40:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X2.Z4.get(java.lang.Object):java.lang.Object");
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        switch (this.f3762S) {
            case 0:
                Object obj3 = get(obj);
                return obj3 != null ? obj3 : obj2;
            default:
                Object obj4 = get(obj);
                return obj4 != null ? obj4 : obj2;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        switch (this.f3762S) {
            case 0:
                W4 w42 = (W4) this.f3764U;
                if (w42 == null) {
                    w42 = new W4(this, this.f3763T);
                    this.f3764U = w42;
                }
                Iterator it = w42.iterator();
                int i5 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i5 += next != null ? next.hashCode() : 0;
                }
                return i5;
            default:
                Y2.C c6 = (Y2.C) this.f3764U;
                if (c6 == null) {
                    c6 = new Y2.C(this, this.f3763T);
                    this.f3764U = c6;
                }
                Iterator it2 = c6.iterator();
                int i6 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    i6 += next2 != null ? next2.hashCode() : 0;
                }
                return i6;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        switch (this.f3762S) {
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.f3762S) {
            case 0:
                X4 x42 = (X4) this.f3765V;
                if (x42 != null) {
                    return x42;
                }
                X4 x43 = new X4(this, new Y4(0, this.f3763T));
                this.f3765V = x43;
                return x43;
            default:
                Y2.D d4 = (Y2.D) this.f3765V;
                if (d4 != null) {
                    return d4;
                }
                Y2.D d6 = new Y2.D(this, new Y2.E(0, this.f3763T));
                this.f3765V = d6;
                return d6;
        }
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        switch (this.f3762S) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        switch (this.f3762S) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        switch (this.f3762S) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final int size() {
        switch (this.f3762S) {
        }
        return 1;
    }

    public final String toString() {
        switch (this.f3762S) {
            case 0:
                boolean z2 = true;
                StringBuilder sb = new StringBuilder((int) Math.min(1 * 8, 1073741824L));
                sb.append('{');
                Iterator it = ((W4) entrySet()).iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!z2) {
                        sb.append(", ");
                    }
                    sb.append(entry.getKey());
                    sb.append('=');
                    sb.append(entry.getValue());
                    z2 = false;
                }
                sb.append('}');
                return sb.toString();
            default:
                boolean z6 = true;
                StringBuilder sb2 = new StringBuilder((int) Math.min(1 * 8, 1073741824L));
                sb2.append('{');
                Iterator it2 = ((Y2.C) entrySet()).iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    if (!z6) {
                        sb2.append(", ");
                    }
                    sb2.append(entry2.getKey());
                    sb2.append('=');
                    sb2.append(entry2.getValue());
                    z6 = false;
                }
                sb2.append('}');
                return sb2.toString();
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        switch (this.f3762S) {
            case 0:
                Y4 y42 = (Y4) this.f3766W;
                if (y42 != null) {
                    return y42;
                }
                Y4 y43 = new Y4(1, this.f3763T);
                this.f3766W = y43;
                return y43;
            default:
                Y2.E e6 = (Y2.E) this.f3766W;
                if (e6 != null) {
                    return e6;
                }
                Y2.E e7 = new Y2.E(1, this.f3763T);
                this.f3766W = e7;
                return e7;
        }
    }
}
