package p114h3;

import java.util.List;

/* JADX INFO: compiled from: ListSizeAtLeast.java */
/* JADX INFO: loaded from: classes.dex */
public class a<T> implements b<List<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28649a;

    public a(int i10) {
        this.f28649a = i10;
    }

    @Override // p114h3.b
    public final boolean a(List list) {
        return list.size() >= this.f28649a;
    }
}
