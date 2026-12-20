package p316te;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.C2986p;
import p203md.n;

/* JADX INFO: renamed from: te.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final /* synthetic */ class C3315y0 extends C2986p implements n<C3311w0, Object, Object, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3315y0 f36369a = new C3315y0();

    public C3315y0() {
        super(3, C3311w0.class, "onAwaitInternalProcessResFunc", "onAwaitInternalProcessResFunc(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }

    @Override // p203md.n
    public final Object a(C3311w0 c3311w0, Object obj, Object obj2) throws Throwable {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C3311w0.f36352a;
        c3311w0.getClass();
        if (obj2 instanceof C3308v) {
            throw ((C3308v) obj2).f36350a;
        }
        return obj2;
    }
}
