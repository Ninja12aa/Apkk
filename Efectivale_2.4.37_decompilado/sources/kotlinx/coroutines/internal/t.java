package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.ThreadContextElement;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final CoroutineContext f13449a;

    /* renamed from: b, reason: collision with root package name */
    private final Object[] f13450b;

    /* renamed from: c, reason: collision with root package name */
    private final ThreadContextElement[] f13451c;

    /* renamed from: d, reason: collision with root package name */
    private int f13452d;

    public t(CoroutineContext coroutineContext, int i6) {
        this.f13449a = coroutineContext;
        this.f13450b = new Object[i6];
        this.f13451c = new ThreadContextElement[i6];
    }

    public final void a(ThreadContextElement threadContextElement, Object obj) {
        Object[] objArr = this.f13450b;
        int i6 = this.f13452d;
        objArr[i6] = obj;
        ThreadContextElement[] threadContextElementArr = this.f13451c;
        this.f13452d = i6 + 1;
        threadContextElementArr[i6] = threadContextElement;
    }

    public final void b(CoroutineContext coroutineContext) {
        int length = this.f13451c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i6 = length - 1;
            ThreadContextElement threadContextElement = this.f13451c[length];
            s5.h.c(threadContextElement);
            threadContextElement.T(coroutineContext, this.f13450b[length]);
            if (i6 >= 0) {
                length = i6;
            } else {
                return;
            }
        }
    }
}
