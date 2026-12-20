package w8;

import aa.k;
import java.util.Comparator;
import m8.d;

/* loaded from: classes3.dex */
public final class a implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public static final a f35456a = new a();

    private a() {
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(d dVar, d dVar2) {
        k.g(dVar, "fpsRange1");
        k.g(dVar2, "fpsRange2");
        int h10 = k.h(dVar.d(), dVar2.d());
        return h10 != 0 ? h10 : k.h(dVar.c(), dVar2.c());
    }
}
