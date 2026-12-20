package com.emarsys;

import android.app.Application;
import android.content.Context;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p161k2.e;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.EmptyList;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.H;
import p316te.L0;
import p316te.X;
import p335v1.b;
import p395ye.C3391d;

/* JADX INFO: compiled from: EmarsysSdkInitializer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u001a\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\u000e0\rH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/emarsys/EmarsysSdkInitializer;", "Landroidx/startup/Initializer;", "", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "setActivityJob", "Lkotlinx/coroutines/Job;", "create", "context", "Landroid/content/Context;", "dependencies", "", "Ljava/lang/Class;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EmarsysSdkInitializer implements b<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C3391d f16958a = H.a(CoroutineContext.Element.a.c(X.f36277a, C3279g.c()));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public L0 f16959b;

    @Override // p335v1.b
    @NotNull
    public final List<Class<? extends b<?>>> a() {
        return EmptyList.f31207a;
    }

    @Override // p335v1.b
    public final Unit b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new e(this));
        return Unit.f31176a;
    }
}
