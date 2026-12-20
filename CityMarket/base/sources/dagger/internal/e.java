package dagger.internal;

import java.util.ArrayList;

/* JADX INFO: compiled from: SetBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f26583a;

    private e(int i10) {
        this.f26583a = new ArrayList(i10);
    }

    public static e b() {
        return new e(9);
    }

    public final void a(Object obj) {
        ArrayList arrayList = this.f26583a;
        if (obj == null) {
            throw new NullPointerException("Set contributions cannot be null");
        }
        arrayList.add(obj);
    }
}
