package N;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.U;
import androidx.camera.core.h0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: ProcessingRequest.java */
/* JADX INFO: loaded from: classes.dex */
public class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f4733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final U.h f4734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final U.h f4735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f4736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4737f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4738g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Matrix f4739h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final N f4740i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f4741j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f4742k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ListenableFuture<Void> f4743l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4744m;

    public I(O.I i10, S s10, N n10, ListenableFuture<Void> listenableFuture) {
        this(i10, s10, n10, listenableFuture, 0);
    }

    public I(O.I i10, S s10, N n10, ListenableFuture<Void> listenableFuture, int i11) {
        this.f4744m = -1;
        this.f4732a = i11;
        this.f4733b = s10;
        this.f4734c = s10.g();
        this.f4735d = s10.i();
        this.f4738g = s10.e();
        this.f4737f = s10.h();
        this.f4736e = s10.c();
        this.f4739h = s10.j();
        this.f4740i = n10;
        this.f4741j = String.valueOf(i10.hashCode());
        this.f4742k = new ArrayList();
        List<androidx.camera.core.impl.j> listA = i10.a();
        Objects.requireNonNull(listA);
        for (androidx.camera.core.impl.j jVar : listA) {
            ArrayList arrayList = this.f4742k;
            jVar.getClass();
            arrayList.add(0);
        }
        this.f4743l = listenableFuture;
        h0.a("ProcessingRequest", "ProcessingRequest: mRequestId = " + this.f4732a + ", mTagBundleKey = " + this.f4741j);
    }

    public final void a(int i10) {
        if (this.f4744m != i10) {
            this.f4744m = i10;
            J j10 = (J) this.f4740i;
            j10.getClass();
            Q.q.a();
            if (j10.f4751g) {
                return;
            }
            S s10 = j10.f4745a;
            s10.a().execute(new F.E(s10, i10));
        }
    }
}
