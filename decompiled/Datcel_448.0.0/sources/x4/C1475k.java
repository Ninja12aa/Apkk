package x4;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: x4.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1475k extends C1470f implements SortedSet {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f0 f17558c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1475k(f0 f0Var, SortedMap sortedMap) {
        super(f0Var, sortedMap);
        this.f17558c = f0Var;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return i().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return i().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new C1475k(this.f17558c, i().headMap(obj));
    }

    public SortedMap i() {
        return (SortedMap) this.f17546a;
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return i().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new C1475k(this.f17558c, i().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new C1475k(this.f17558c, i().tailMap(obj));
    }
}
