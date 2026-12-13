package x4;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: x4.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1474j extends C1469e implements SortedMap {

    /* renamed from: e, reason: collision with root package name */
    public SortedSet f17555e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f17556f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1474j(f0 f0Var, SortedMap sortedMap) {
        super(f0Var, sortedMap);
        this.f17556f = f0Var;
    }

    public SortedSet b() {
        return new C1475k(this.f17556f, d());
    }

    @Override // x4.C1469e, java.util.AbstractMap, java.util.Map
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.f17555e;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet b9 = b();
        this.f17555e = b9;
        return b9;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return d().comparator();
    }

    public SortedMap d() {
        return (SortedMap) this.f17543c;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return d().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new C1474j(this.f17556f, d().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return d().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new C1474j(this.f17556f, d().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new C1474j(this.f17556f, d().tailMap(obj));
    }
}
