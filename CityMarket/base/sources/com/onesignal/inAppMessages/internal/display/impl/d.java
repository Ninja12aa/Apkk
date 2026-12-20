package com.onesignal.inAppMessages.internal.display.impl;

import com.onesignal.common.threading.F;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p042ca.u;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: InAppMessageView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/onesignal/inAppMessages/internal/display/impl/d;", "Lcom/onesignal/inAppMessages/internal/display/impl/a$b;", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d implements com.onesignal.inAppMessages.internal.display.impl.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f25887a;

    /* JADX INFO: compiled from: InAppMessageView.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.inAppMessages.internal.display.impl.InAppMessageView$setUpDraggableLayout$1$onDismiss$1", f = "InAppMessageView.kt", l = {451}, m = "invokeSuspend")
    public static final class a extends i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c f25889b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, p045cd.b<? super a> bVar) {
            super(1, bVar);
            this.f25889b = cVar;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return new a(this.f25889b, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((a) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f25888a;
            if (i10 == 0) {
                q.b(obj);
                this.f25888a = 1;
                int i11 = c.f25861w;
                if (this.f25889b.g(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    public d(c cVar) {
        this.f25887a = cVar;
    }

    @Override // com.onesignal.inAppMessages.internal.display.impl.a.b
    public final void a() {
        this.f25887a.f25878p = true;
    }

    @Override // com.onesignal.inAppMessages.internal.display.impl.a.b
    public final void b() {
        this.f25887a.f25878p = false;
    }

    @Override // com.onesignal.inAppMessages.internal.display.impl.a.b
    public final void onDismiss() {
        c cVar = this.f25887a;
        u uVar = cVar.f25881s;
        if (uVar != null) {
            uVar.b();
        }
        F.g(new a(cVar, null));
    }
}
