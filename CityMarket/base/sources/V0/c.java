package V0;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Table.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f8417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8419d;

    public c() {
        if (d.f8420a == null) {
            d.f8420a = new e();
        }
    }

    public final int a(int i10) {
        if (i10 < this.f8419d) {
            return this.f8417b.getShort(this.f8418c + i10);
        }
        return 0;
    }
}
