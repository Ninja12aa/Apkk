package androidx.datastore.preferences.protobuf;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ByteString.java */
/* JADX INFO: loaded from: classes.dex */
public class C1446h extends AbstractC1447i.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14714a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC1447i f14716c;

    public C1446h(AbstractC1447i abstractC1447i) {
        this.f14716c = abstractC1447i;
        this.f14715b = abstractC1447i.size();
    }

    public final byte c() {
        int i10 = this.f14714a;
        if (i10 >= this.f14715b) {
            throw new NoSuchElementException();
        }
        this.f14714a = i10 + 1;
        return this.f14716c.f(i10);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f14714a < this.f14715b;
    }
}
