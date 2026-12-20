package p000a0;

import B.q;
import D0.f;
import R.d;
import R.g;
import W7.e;
import androidx.camera.core.impl.h;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.utils.executor.a;
import androidx.camera.core.impl.utils.executor.b;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: VirtualCameraControl.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f10493d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d.a f10494c;

    public j(h hVar, d.a aVar) {
        super(hVar);
        this.f10494c = aVar;
    }

    @Override // androidx.camera.core.impl.k, androidx.camera.core.impl.h
    public final ListenableFuture g(int i10, int i11, List list) {
        f.a("Only support one capture config.", list.size() == 1);
        ListenableFuture listenableFutureM = this.f13750b.m(i10);
        d dVar = listenableFutureM instanceof d ? (d) listenableFutureM : new d(listenableFutureM);
        q qVar = new q(listenableFutureM, 15);
        b bVarA = a.a();
        dVar.getClass();
        return new R.k(new ArrayList(Collections.singletonList(g.f(g.f(g.f(dVar, qVar, bVarA), new e(2, this, list), a.a()), new R.e(listenableFutureM), a.a()))), true, a.a());
    }
}
