package p316te;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: renamed from: te.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0000\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\r\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u000b\u001a\u00020\bH\u0003R\u0014\u0010\u0007\u001a\u00020\b8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\bX\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0011"}, d2 = {"Lkotlinx/coroutines/JobImpl;", "Lkotlinx/coroutines/JobSupport;", "Lkotlinx/coroutines/CompletableJob;", "parent", "Lkotlinx/coroutines/Job;", "<init>", "(Lkotlinx/coroutines/Job;)V", "onCancelComplete", "", "getOnCancelComplete$kotlinx_coroutines_core", "()Z", "handlesException", "getHandlesException$kotlinx_coroutines_core", "complete", "completeExceptionally", Constants.EXCEPTION, "", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class C3305t0 extends C3311w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f36343c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3305t0(@Nullable InterfaceC3301r0 interfaceC3301r0) {
        super(true);
        boolean z10 = true;
        T(interfaceC3301r0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C3311w0.f36353b;
        InterfaceC3297p interfaceC3297p = (InterfaceC3297p) atomicReferenceFieldUpdater.get(this);
        C3299q c3299q = interfaceC3297p instanceof C3299q ? (C3299q) interfaceC3297p : null;
        if (c3299q == null) {
            z10 = false;
            break;
        }
        C3311w0 c3311w0I = c3299q.i();
        while (!c3311w0I.getF36343c()) {
            InterfaceC3297p interfaceC3297p2 = (InterfaceC3297p) atomicReferenceFieldUpdater.get(c3311w0I);
            C3299q c3299q2 = interfaceC3297p2 instanceof C3299q ? (C3299q) interfaceC3297p2 : null;
            if (c3299q2 == null) {
                z10 = false;
                break;
            }
            c3311w0I = c3299q2.i();
        }
        this.f36343c = z10;
    }

    @Override // p316te.C3311w0
    /* JADX INFO: renamed from: N, reason: from getter */
    public final boolean getF36343c() {
        return this.f36343c;
    }

    @Override // p316te.C3311w0
    public final boolean O() {
        return true;
    }
}
