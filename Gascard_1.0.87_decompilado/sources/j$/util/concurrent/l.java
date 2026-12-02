package j$.util.concurrent;

import java.util.Map;

/* loaded from: classes2.dex */
public class l implements Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    public final int f10841a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10842b;

    /* renamed from: c, reason: collision with root package name */
    public volatile Object f10843c;

    /* renamed from: d, reason: collision with root package name */
    public volatile l f10844d;

    public l(int i6, Object obj, Object obj2) {
        this.f10841a = i6;
        this.f10842b = obj;
        this.f10843c = obj2;
    }

    public l(int i6, Object obj, Object obj2, l lVar) {
        this(i6, obj, obj2);
        this.f10844d = lVar;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f10842b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f10843c;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f10842b.hashCode() ^ this.f10843c.hashCode();
    }

    public final String toString() {
        return j$.com.android.tools.r8.a.o(this.f10842b, this.f10843c);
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
        Object obj2 = this.f10842b;
        if (key != obj2 && !key.equals(obj2)) {
            return false;
        }
        Object obj3 = this.f10843c;
        return value == obj3 || value.equals(obj3);
    }

    public l a(Object obj, int i6) {
        Object obj2;
        l lVar = this;
        do {
            if (lVar.f10841a == i6 && ((obj2 = lVar.f10842b) == obj || (obj2 != null && obj.equals(obj2)))) {
                return lVar;
            }
            lVar = lVar.f10844d;
        } while (lVar != null);
        return null;
    }
}
