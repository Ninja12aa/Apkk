package com.emarsys.core.activity;

import Cc.g;
import android.app.Activity;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.emarsys.core.activity.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ActivityLifecycleActionRegistry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ \u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\bH\u0016J\b\u0010\u001c\u001a\u00020\u0014H\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/emarsys/core/activity/ActivityLifecycleActionRegistry;", "", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "currentActivityProvider", "Lcom/emarsys/core/provider/activity/CurrentActivityProvider;", "lifecycleActions", "", "Lcom/emarsys/core/activity/ActivityLifecycleAction;", "<init>", "(Lcom/emarsys/core/handler/ConcurrentHandlerHolder;Lcom/emarsys/core/provider/activity/CurrentActivityProvider;Ljava/util/List;)V", "getConcurrentHandlerHolder", "()Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "getCurrentActivityProvider", "()Lcom/emarsys/core/provider/activity/CurrentActivityProvider;", "getLifecycleActions", "()Ljava/util/List;", "triggerOnActivityActions", "getTriggerOnActivityActions", "execute", "", "activity", "Landroid/app/Activity;", "lifecycles", "", "Lcom/emarsys/core/activity/ActivityLifecycleAction$ActivityLifecycle;", "addTriggerOnActivityAction", "activityLifecycleAction", "executePendingOnActivityActions", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ActivityLifecycleActionRegistry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final J2.a f16961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final N2.a f16962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<ActivityLifecycleAction> f16963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ArrayList f16964d;

    /* JADX INFO: renamed from: com.emarsys.core.activity.a$a */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            ActivityLifecycleAction activityLifecycleAction = (ActivityLifecycleAction) t10;
            Intrinsics.checkNotNullParameter(activityLifecycleAction, "<this>");
            Integer numValueOf = Integer.valueOf(activityLifecycleAction.getF16262i().getPriority() + activityLifecycleAction.getF16260g());
            ActivityLifecycleAction activityLifecycleAction2 = (ActivityLifecycleAction) t11;
            Intrinsics.checkNotNullParameter(activityLifecycleAction2, "<this>");
            return p029bd.a.a(numValueOf, Integer.valueOf(activityLifecycleAction2.getF16262i().getPriority() + activityLifecycleAction2.getF16260g()));
        }
    }

    public ActivityLifecycleActionRegistry(@NotNull J2.a concurrentHandlerHolder, @NotNull N2.a currentActivityProvider, @NotNull List<ActivityLifecycleAction> lifecycleActions) {
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        Intrinsics.checkNotNullParameter(currentActivityProvider, "currentActivityProvider");
        Intrinsics.checkNotNullParameter(lifecycleActions, "lifecycleActions");
        this.f16961a = concurrentHandlerHolder;
        this.f16962b = currentActivityProvider;
        this.f16963c = lifecycleActions;
        this.f16964d = new ArrayList();
    }

    public /* synthetic */ ActivityLifecycleActionRegistry(J2.a aVar, N2.a aVar2, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, aVar2, (i10 & 4) != 0 ? new ArrayList() : list);
    }

    public final void a(@Nullable Activity activity, @NotNull List<? extends ActivityLifecycleAction.ActivityLifecycle> lifecycles) {
        Intrinsics.checkNotNullParameter(lifecycles, "lifecycles");
        this.f16961a.a(new g(10, this, lifecycles, activity));
    }
}
