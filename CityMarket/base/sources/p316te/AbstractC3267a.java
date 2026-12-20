package p316te;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p174kotlin.Metadata;
import p174kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: te.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractCoroutine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u00042\u00020\u0005B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\tH\u0014J\b\u0010\u001e\u001a\u00020\u001fH\u0014J\u0012\u0010 \u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\"H\u0004J\u0019\u0010#\u001a\u00020\u00172\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000%¢\u0006\u0002\u0010\u0019J\u0012\u0010&\u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010\"H\u0014J\u0015\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u001cH\u0000¢\u0006\u0002\b)J\r\u0010*\u001a\u00020\u001fH\u0010¢\u0006\u0002\b+JJ\u0010,\u001a\u00020\u0017\"\u0004\b\u0001\u0010-2\u0006\u0010,\u001a\u00020.2\u0006\u0010/\u001a\u0002H-2'\u00100\u001a#\b\u0001\u0012\u0004\u0012\u0002H-\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\"01¢\u0006\u0002\b2¢\u0006\u0002\u00103R\u0017\u0010\r\u001a\u00020\u0007¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u00064"}, d2 = {"Lkotlinx/coroutines/AbstractCoroutine;", "T", "Lkotlinx/coroutines/JobSupport;", "Lkotlinx/coroutines/Job;", "Lkotlin/coroutines/Continuation;", "Lkotlinx/coroutines/CoroutineScope;", "parentContext", "Lkotlin/coroutines/CoroutineContext;", "initParentJob", "", "active", "<init>", "(Lkotlin/coroutines/CoroutineContext;ZZ)V", "context", "getContext$annotations", "()V", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "getCoroutineContext", "isActive", "()Z", "onCompleted", "", "value", "(Ljava/lang/Object;)V", "onCancelled", "cause", "", "handled", "cancellationExceptionMessage", "", "onCompletionInternal", "state", "", "resumeWith", "result", "Lkotlin/Result;", "afterResume", "handleOnCompletionException", Constants.EXCEPTION, "handleOnCompletionException$kotlinx_coroutines_core", "nameString", "nameString$kotlinx_coroutines_core", "start", "R", "Lkotlinx/coroutines/CoroutineStart;", "receiver", "block", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/CoroutineStart;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AbstractC3267a<T> extends C3311w0 implements b<T>, G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final CoroutineContext f36282c;

    public AbstractC3267a(@NotNull CoroutineContext coroutineContext, boolean z10, boolean z11) {
        super(z11);
        if (z10) {
            T((InterfaceC3301r0) coroutineContext.j(InterfaceC3301r0.f36340i3));
        }
        this.f36282c = coroutineContext.k(this);
    }

    @Override // p316te.C3311w0
    @NotNull
    public final String C() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // p316te.C3311w0
    public final void R(@NotNull C3310w c3310w) {
        E.a(c3310w, this.f36282c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p316te.C3311w0
    public final void c0(@Nullable Object obj) {
        if (!(obj instanceof C3308v)) {
            r0(obj);
        } else {
            C3308v c3308v = (C3308v) obj;
            p0(c3308v.f36350a, C3308v.f36349b.get(c3308v) == 1);
        }
    }

    @Override // p045cd.b
    @NotNull
    /* JADX INFO: renamed from: getContext, reason: from getter */
    public final CoroutineContext getF36282c() {
        return this.f36282c;
    }

    public void p0(@NotNull Throwable th, boolean z10) {
    }

    @Override // p316te.G
    @NotNull
    /* JADX INFO: renamed from: r */
    public final CoroutineContext getF26649a() {
        return this.f36282c;
    }

    public void r0(T t10) {
    }

    @Override // p045cd.b
    public final void resumeWith(@NotNull Object result) {
        Throwable thB = Result.b(result);
        if (thB != null) {
            result = new C3308v(thB, false, 2, null);
        }
        Object objX = X(result);
        if (objX == C3317z0.f36373b) {
            return;
        }
        x(objX);
    }
}
