package B;

import android.os.Handler;
import android.util.SparseArray;
import java.util.concurrent.Executor;
import u.C1773m;

/* renamed from: B.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0036y {

    /* renamed from: l, reason: collision with root package name */
    public static final Object f307l = new Object();

    /* renamed from: m, reason: collision with root package name */
    public static final SparseArray f308m = new SparseArray();

    /* renamed from: a, reason: collision with root package name */
    public final C0009c0 f309a = new C0009c0(9);

    /* renamed from: b, reason: collision with root package name */
    public final Object f310b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final A f311c;

    /* renamed from: d, reason: collision with root package name */
    public final Executor f312d;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f313e;

    /* renamed from: f, reason: collision with root package name */
    public C1773m f314f;

    /* renamed from: g, reason: collision with root package name */
    public n2.g f315g;

    /* renamed from: h, reason: collision with root package name */
    public u.V f316h;

    /* renamed from: i, reason: collision with root package name */
    public final t0 f317i;
    public final androidx.concurrent.futures.n j;

    /* renamed from: k, reason: collision with root package name */
    public int f318k;

    /* JADX WARN: Removed duplicated region for block: B:110:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0223  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0036y(android.content.Context r9, U.f r10) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B.C0036y.<init>(android.content.Context, U.f):void");
    }

    public final C1773m a() {
        C1773m c1773m = this.f314f;
        if (c1773m != null) {
            return c1773m;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }
}
