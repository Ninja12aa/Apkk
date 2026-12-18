package io.branch.referral;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.branch.referral.Branch;
import io.branch.referral.Defines;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QueueOperationLogout.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0003H\u0016J\u0018\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0016H\u0016J\b\u0010\u001e\u001a\u00020\u0012H\u0016J\u0018\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u0016H\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006%"}, d2 = {"Lio/branch/referral/QueueOperationLogout;", "Lio/branch/referral/ServerRequest;", "context_", "Landroid/content/Context;", "requestPath", "Lio/branch/referral/Defines$RequestPath;", "callback_", "Lio/branch/referral/Branch$LogoutStatusListener;", "(Landroid/content/Context;Lio/branch/referral/Defines$RequestPath;Lio/branch/referral/Branch$LogoutStatusListener;)V", "getCallback_", "()Lio/branch/referral/Branch$LogoutStatusListener;", "setCallback_", "(Lio/branch/referral/Branch$LogoutStatusListener;)V", "getContext_", "()Landroid/content/Context;", "setContext_", "(Landroid/content/Context;)V", "clearCallbacks", "", "doFinalUpdateOnBackgroundThread", "doFinalUpdateOnMainThread", "handleErrors", "", "context", "handleFailure", "statusCode", "", "causeMsg", "", "isGetRequest", "onPreExecute", "onRequestSucceeded", "response", "Lio/branch/referral/ServerResponse;", "branch", "Lio/branch/referral/Branch;", "prepareExecuteWithoutTracking", "Branch-SDK_release"}, k = 1, mv = {1, 6, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes3.dex */
public final class QueueOperationLogout extends ServerRequest {
    private Branch.LogoutStatusListener callback_;
    private Context context_;

    @Override // io.branch.referral.ServerRequest
    public void clearCallbacks() {
    }

    @Override // io.branch.referral.ServerRequest
    public void doFinalUpdateOnBackgroundThread() {
    }

    @Override // io.branch.referral.ServerRequest
    public boolean handleErrors(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // io.branch.referral.ServerRequest
    public boolean isGetRequest() {
        return false;
    }

    @Override // io.branch.referral.ServerRequest
    public void onPreExecute() {
    }

    @Override // io.branch.referral.ServerRequest
    protected boolean prepareExecuteWithoutTracking() {
        return true;
    }

    public final Context getContext_() {
        return this.context_;
    }

    public final void setContext_(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context_ = context;
    }

    public final Branch.LogoutStatusListener getCallback_() {
        return this.callback_;
    }

    public final void setCallback_(Branch.LogoutStatusListener logoutStatusListener) {
        this.callback_ = logoutStatusListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueueOperationLogout(Context context_, Defines.RequestPath requestPath, Branch.LogoutStatusListener logoutStatusListener) {
        super(context_, requestPath);
        Intrinsics.checkNotNullParameter(context_, "context_");
        this.context_ = context_;
        this.callback_ = logoutStatusListener;
    }

    @Override // io.branch.referral.ServerRequest
    public void doFinalUpdateOnMainThread() {
        try {
            BranchLogger.v("doFinalUpdateOnMainThread " + this);
            PrefHelper prefHelper = PrefHelper.getInstance(this.context_);
            prefHelper.setIdentity(PrefHelper.NO_STRING_VALUE);
            BranchLogger.v("Identity set to: " + prefHelper.getIdentity());
            prefHelper.clearUserValues();
        } catch (Exception e) {
            BranchLogger.e("Caught Exception: doFinalUpdateOnMainThread " + this + ' ' + e.getMessage());
        }
    }

    @Override // io.branch.referral.ServerRequest
    public void onRequestSucceeded(ServerResponse response, Branch branch) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(branch, "branch");
        BranchLogger.v("QueueOperationLogout onRequestSucceeded " + this);
        Branch.LogoutStatusListener logoutStatusListener = this.callback_;
        if (logoutStatusListener != null) {
            Intrinsics.checkNotNull(logoutStatusListener);
            logoutStatusListener.onLogoutFinished(true, null);
        }
    }

    @Override // io.branch.referral.ServerRequest
    public void handleFailure(int statusCode, String causeMsg) {
        Intrinsics.checkNotNullParameter(causeMsg, "causeMsg");
        BranchLogger.v("QueueOperationLogout handleFailure " + this);
        if (this.callback_ != null) {
            BranchLogger.v("QueueOperationLogout handleFailure " + this);
            BranchError branchError = new BranchError("Error in logout method. Current identity value: " + this.prefHelper_.getIdentity() + ' ' + causeMsg, -1);
            Branch.LogoutStatusListener logoutStatusListener = this.callback_;
            Intrinsics.checkNotNull(logoutStatusListener);
            logoutStatusListener.onLogoutFinished(true, branchError);
        }
    }
}
