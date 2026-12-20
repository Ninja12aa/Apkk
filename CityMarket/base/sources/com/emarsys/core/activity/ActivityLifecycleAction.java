package com.emarsys.core.activity;

import android.app.Activity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: ActivityLifecycleAction.kt */
/* JADX INFO: loaded from: classes.dex */
public interface ActivityLifecycleAction {

    /* JADX INFO: compiled from: ActivityLifecycleAction.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/emarsys/core/activity/ActivityLifecycleAction$ActivityLifecycle;", "", "priority", "", "<init>", "(Ljava/lang/String;II)V", "getPriority", "()I", "CREATE", "RESUME", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ActivityLifecycle {
        CREATE(0),
        RESUME(1000);

        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());
        private final int priority;

        ActivityLifecycle(int i10) {
            this.priority = i10;
        }

        @NotNull
        public static p092fd.a<ActivityLifecycle> getEntries() {
            return $ENTRIES;
        }

        public final int getPriority() {
            return this.priority;
        }
    }

    int a();

    void b(@Nullable Activity activity);

    @NotNull
    ActivityLifecycle c();

    boolean d();
}
