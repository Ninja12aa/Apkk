package com.easytrip.user.core.data;

import android.content.Context;
import com.easytrip.user.core.util.PersistData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReviewAppManager.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/easytrip/user/core/data/ReviewAppManager;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "persistData", "Lcom/easytrip/user/core/util/PersistData;", "clearPreferencesReviewApp", "", "getCounterReviewApp", "", "persistCounteReview", "counterReview", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ReviewAppManager {
    private final Context context;
    private final PersistData persistData;

    public ReviewAppManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.persistData = new PersistData(context);
    }

    public final Context getContext() {
        return this.context;
    }

    public final void persistCounteReview(int counterReview) {
        PersistData persistData = this.persistData;
        persistData.setPreferencesCounterReviewApp("counter_review_app", persistData.getPreferencesCounterReviewApp("counter_review_app") + counterReview);
    }

    public final int getCounterReviewApp() {
        return this.persistData.getPreferencesCounterReviewApp("counter_review_app");
    }

    public final void clearPreferencesReviewApp() {
        this.persistData.clearPreferencesReviewApp();
    }
}
