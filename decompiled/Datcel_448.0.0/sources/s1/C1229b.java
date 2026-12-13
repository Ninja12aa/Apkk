package s1;

import a1.n;
import androidx.lifecycle.G;
import java.util.ArrayDeque;
import org.apache.tika.fork.ForkServer;

/* renamed from: s1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1229b {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f15856a = new byte[8];

    /* renamed from: b, reason: collision with root package name */
    public final ArrayDeque f15857b = new ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    public final C1232e f15858c = new C1232e();

    /* renamed from: d, reason: collision with root package name */
    public G f15859d;

    /* renamed from: e, reason: collision with root package name */
    public int f15860e;

    /* renamed from: f, reason: collision with root package name */
    public int f15861f;

    /* renamed from: g, reason: collision with root package name */
    public long f15862g;

    public final long a(n nVar, int i9) {
        nVar.d(this.f15856a, 0, i9, false);
        long j9 = 0;
        for (int i10 = 0; i10 < i9; i10++) {
            j9 = (j9 << 8) | (r0[i10] & ForkServer.ERROR);
        }
        return j9;
    }
}
