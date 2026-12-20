package ge;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class c extends LinkedHashMap implements a {

    /* renamed from: a, reason: collision with root package name */
    private final int f28257a;

    public c() {
        this(50000);
    }

    @Override // ge.a
    public Object a(Object obj) {
        return get(obj);
    }

    @Override // ge.a
    public void b(Object obj, Object obj2) {
        put(obj, obj2);
    }

    @Override // ge.a
    public boolean contains(Object obj) {
        return containsKey(obj);
    }

    @Override // java.util.LinkedHashMap
    protected boolean removeEldestEntry(Map.Entry entry) {
        return size() > this.f28257a;
    }

    public c(int i10) {
        this.f28257a = i10;
    }
}
