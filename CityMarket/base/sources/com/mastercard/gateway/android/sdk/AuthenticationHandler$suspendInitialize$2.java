package com.mastercard.gateway.android.sdk;

import Re.j;
import Te.f;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import kotlin.Result;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;
import p316te.C3289l;
import p316te.G;
import p316te.InterfaceC3285j;

/* JADX INFO: compiled from: Authentication.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@e(c = "com.mastercard.gateway.android.sdk.AuthenticationHandler$suspendInitialize$2", f = "Authentication.kt", l = {452}, m = "invokeSuspend")
public final class AuthenticationHandler$suspendInitialize$2 extends i implements Function2<G, b<? super Unit>, Object> {
    final /* synthetic */ Re.e $configParams;
    final /* synthetic */ Application $context;
    final /* synthetic */ j $this_suspendInitialize;
    final /* synthetic */ f $uiCustomization;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticationHandler$suspendInitialize$2(Application application, j jVar, Re.e eVar, f fVar, b<? super AuthenticationHandler$suspendInitialize$2> bVar) {
        super(2, bVar);
        this.$context = application;
        this.$this_suspendInitialize = jVar;
        this.$configParams = eVar;
        this.$uiCustomization = fVar;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
        return new AuthenticationHandler$suspendInitialize$2(this.$context, this.$this_suspendInitialize, this.$configParams, this.$uiCustomization, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull G g10, @Nullable b<? super Unit> bVar) {
        return ((AuthenticationHandler$suspendInitialize$2) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            q.b(obj);
            Application application = this.$context;
            j jVar = this.$this_suspendInitialize;
            Re.e eVar = this.$configParams;
            f fVar = this.$uiCustomization;
            this.L$0 = application;
            this.L$1 = jVar;
            this.L$2 = eVar;
            this.L$3 = fVar;
            this.label = 1;
            final C3289l c3289l = new C3289l(p061dd.a.b(this), 1);
            c3289l.t();
            p112h1.a.a(application).b(new BroadcastReceiver() { // from class: com.mastercard.gateway.android.sdk.AuthenticationHandler$suspendInitialize$2$1$receiver$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(@NotNull Context context, @NotNull Intent intent) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(intent, "intent");
                    p112h1.a.a(context).d(this);
                    if (n.j(intent.getAction(), "com.usdk.android.threeds.THREEDS2_SERVICE_INITIALIZED", false)) {
                        if (intent.getBooleanExtra("success", false)) {
                            InterfaceC3285j<Unit> interfaceC3285j = c3289l;
                            Result.a aVar = Result.f10350b;
                            interfaceC3285j.resumeWith(Unit.f31176a);
                        } else {
                            String stringExtra = intent.getStringExtra("error_code");
                            String stringExtra2 = intent.getStringExtra("error_type");
                            InterfaceC3285j<Unit> interfaceC3285j2 = c3289l;
                            Result.a aVar2 = Result.f10350b;
                            interfaceC3285j2.resumeWith(q.a(new AuthenticationError.NotInitialized(androidx.camera.camera2.pipe.internal.j.m("Failed to initialize SDK, code: ", stringExtra, ", type: ", stringExtra2))));
                        }
                    }
                }
            }, new IntentFilter("com.usdk.android.threeds.THREEDS2_SERVICE_INITIALIZED"));
            jVar.a(application, eVar, fVar);
            Object objR = c3289l.r();
            if (objR == coroutineSingletons) {
                Intrinsics.checkNotNullParameter(this, "frame");
            }
            if (objR == coroutineSingletons) {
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
