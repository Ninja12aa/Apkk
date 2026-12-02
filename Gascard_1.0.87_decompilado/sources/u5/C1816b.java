package u5;

import G5.i;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1816b implements Map.Entry, H5.a {

    /* renamed from: H, reason: collision with root package name */
    public final C1817c f13621H;

    /* renamed from: L, reason: collision with root package name */
    public final int f13622L;

    /* renamed from: M, reason: collision with root package name */
    public final int f13623M;

    public C1816b(C1817c c1817c, int i6) {
        i.f("map", c1817c);
        this.f13621H = c1817c;
        this.f13622L = i6;
        this.f13623M = c1817c.f13632a0;
    }

    public final void a() {
        if (this.f13621H.f13632a0 == this.f13623M) {
        } else {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (i.a(entry.getKey(), getKey()) && i.a(entry.getValue(), getValue())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        a();
        return this.f13621H.f13625H[this.f13622L];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        a();
        Object[] objArr = this.f13621H.f13626L;
        i.c(objArr);
        return objArr[this.f13622L];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int i6;
        Object key = getKey();
        int i7 = 0;
        if (key != null) {
            i6 = key.hashCode();
        } else {
            i6 = 0;
        }
        Object value = getValue();
        if (value != null) {
            i7 = value.hashCode();
        }
        return i6 ^ i7;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        a();
        C1817c c1817c = this.f13621H;
        c1817c.b();
        Object[] objArr = c1817c.f13626L;
        if (objArr == null) {
            int length = c1817c.f13625H.length;
            if (length >= 0) {
                objArr = new Object[length];
                c1817c.f13626L = objArr;
            } else {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
        }
        int i6 = this.f13622L;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
