package W;

import androidx.camera.core.AbstractC1428o;
import androidx.camera.core.InterfaceC1412a0;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: InternalImageProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f8652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1412a0 f8653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D0.a<Throwable> f8654c;

    public k(AbstractC1428o abstractC1428o) {
        D0.f.b(abstractC1428o.f13892a == 4);
        this.f8652a = abstractC1428o.f13895d;
        InterfaceC1412a0 interfaceC1412a0 = abstractC1428o.f13897f;
        Objects.requireNonNull(interfaceC1412a0);
        this.f8653b = interfaceC1412a0;
        this.f8654c = abstractC1428o.f13898g;
    }
}
