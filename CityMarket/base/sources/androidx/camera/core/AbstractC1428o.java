package androidx.camera.core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: androidx.camera.core.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraEffect.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1428o {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final List<Integer> f13891h = Arrays.asList(1, 2, 3, 7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Executor f13895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x0 f13896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC1412a0 f13897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final D0.a<Throwable> f13898g;

    public AbstractC1428o(int i10, int i11, int i12, Executor executor, x0 x0Var, D0.a<Throwable> aVar) {
        Integer numValueOf = Integer.valueOf(i10);
        List<Integer> list = f13891h;
        boolean zContains = list.contains(numValueOf);
        Locale locale = Locale.US;
        String strA = W.x.a(i10);
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(W.x.a(it.next().intValue()));
        }
        D0.f.a(androidx.camera.camera2.pipe.internal.j.n("Effects target ", strA, " is not in the supported list ", "[" + String.join(", ", arrayList) + "]", "."), zContains);
        this.f13892a = i10;
        this.f13893b = i11;
        this.f13894c = i12;
        this.f13895d = executor;
        this.f13896e = x0Var;
        this.f13897f = null;
        this.f13898g = aVar;
    }

    public AbstractC1428o(int i10, int i11, Executor executor, x0 x0Var, D0.a<Throwable> aVar) {
        this(i10, 0, i11, executor, x0Var, aVar);
    }

    public AbstractC1428o(int i10, Executor executor, InterfaceC1412a0 interfaceC1412a0, D0.a<Throwable> aVar) {
        D0.f.a("Currently ImageProcessor can only target IMAGE_CAPTURE.", i10 == 4);
        this.f13892a = i10;
        this.f13894c = 0;
        this.f13893b = 0;
        this.f13895d = executor;
        this.f13896e = null;
        this.f13897f = interfaceC1412a0;
        this.f13898g = aVar;
    }

    public AbstractC1428o(int i10, Executor executor, x0 x0Var, D0.a<Throwable> aVar) {
        this(i10, 0, 0, executor, x0Var, aVar);
    }
}
