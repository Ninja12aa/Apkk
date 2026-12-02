package j$.util.concurrent;

import java.util.Map;

/* loaded from: classes2.dex */
public class l implements Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    public final int f12406a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12407b;

    /* renamed from: c, reason: collision with root package name */
    public volatile Object f12408c;

    /* renamed from: d, reason: collision with root package name */
    public volatile l f12409d;

    public l(int i6, Object obj, Object obj2) {
        this.f12406a = i6;
        this.f12407b = obj;
        this.f12408c = obj2;
    }

    public l(int i6, Object obj, Object obj2, l lVar) {
        this(i6, obj, obj2);
        this.f12409d = lVar;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f12407b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f12408c;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f12407b.hashCode() ^ this.f12408c.hashCode();
    }

    public final String toString() {
        return j$.com.android.tools.r8.a.G(this.f12407b, this.f12408c);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry;
        Object key;
        Object value;
        if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || (value = entry.getValue()) == null) {
            return false;
        }
        Object obj2 = this.f12407b;
        if (key != obj2 && !key.equals(obj2)) {
            return false;
        }
        Object obj3 = this.f12408c;
        return value == obj3 || value.equals(obj3);
    }

    public l a(int i6, Object obj) {
        Object obj2;
        l lVar = this;
        do {
            if (lVar.f12406a == i6 && ((obj2 = lVar.f12407b) == obj || (obj2 != null && obj.equals(obj2)))) {
                return lVar;
            }
            lVar = lVar.f12409d;
        } while (lVar != null);
        return null;
    }
}
