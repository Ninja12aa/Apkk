package p067e3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p051d3.b;
import p224o2.c;

/* JADX INFO: compiled from: ListChunker.java */
/* JADX INFO: loaded from: classes.dex */
public class a<T> implements c<List<T>, List<List<T>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26665a;

    public a(int i10) {
        if (Integer.valueOf(i10).intValue() < 1) {
            throw new IllegalArgumentException("Chunk size must be greater than 0!");
        }
        this.f26665a = i10;
    }

    @Override // p224o2.c
    public final Object a(Object obj) {
        List list = (List) obj;
        b.b(list, "Shards must not be null!");
        b.a("Shards must not be empty!", list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b.b(it.next(), "Shard elements must not be null!");
        }
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = this.f26665a;
            int i12 = i10 + i11;
            if (i12 >= size) {
                i11 = size - i10;
            }
            arrayList.add(list.subList(i10, i11 + i10));
            i10 = i12;
        }
        return arrayList;
    }
}
