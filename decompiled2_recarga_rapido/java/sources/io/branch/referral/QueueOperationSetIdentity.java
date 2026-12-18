package io.branch.referral;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.branch.referral.Branch;
import io.branch.referral.Defines;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: QueueOperationSetIdentity.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\b\u0010\u001a\u001a\u00020\u0018H\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0003H\u0016J\u0018\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0007H\u0016J\b\u0010\"\u001a\u00020\u001cH\u0016J\b\u0010#\u001a\u00020\u0018H\u0016J\u0018\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020\u001cH\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006*"}, d2 = {"Lio/branch/referral/QueueOperationSetIdentity;", "Lio/branch/referral/ServerRequest;", "context_", "Landroid/content/Context;", "requestPath", "Lio/branch/referral/Defines$RequestPath;", "userId_", "", "callback_", "Lio/branch/referral/Branch$BranchReferralInitListener;", "(Landroid/content/Context;Lio/branch/referral/Defines$RequestPath;Ljava/lang/String;Lio/branch/referral/Branch$BranchReferralInitListener;)V", "getCallback_", "()Lio/branch/referral/Branch$BranchReferralInitListener;", "setCallback_", "(Lio/branch/referral/Branch$BranchReferralInitListener;)V", "getContext_", "()Landroid/content/Context;", "setContext_", "(Landroid/content/Context;)V", "getUserId_", "()Ljava/lang/String;", "setUserId_", "(Ljava/lang/String;)V", "clearCallbacks", "", "doFinalUpdateOnBackgroundThread", "doFinalUpdateOnMainThread", "handleErrors", "", "context", "handleFailure", "statusCode", "", "causeMsg", "isGetRequest", "onPreExecute", "onRequestSucceeded", "response", "Lio/branch/referral/ServerResponse;", "branch", "Lio/branch/referral/Branch;", "prepareExecuteWithoutTracking", "Branch-SDK_release"}, k = 1, mv = {1, 6, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes3.dex */
public final class QueueOperationSetIdentity extends ServerRequest {
    private Branch.BranchReferralInitListener callback_;
    private Context context_;
    private String userId_;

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

    public final String getUserId_() {
        return this.userId_;
    }

    public final void setUserId_(String str) {
        this.userId_ = str;
    }

    public final Branch.BranchReferralInitListener getCallback_() {
        return this.callback_;
    }

    public final void setCallback_(Branch.BranchReferralInitListener branchReferralInitListener) {
        this.callback_ = branchReferralInitListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueueOperationSetIdentity(Context context_, Defines.RequestPath requestPath, String str, Branch.BranchReferralInitListener branchReferralInitListener) {
        super(context_, requestPath);
        Intrinsics.checkNotNullParameter(context_, "context_");
        this.context_ = context_;
        this.userId_ = str;
        this.callback_ = branchReferralInitListener;
    }

    @Override // io.branch.referral.ServerRequest
    public void doFinalUpdateOnMainThread() {
        try {
            BranchLogger.v("doFinalUpdateOnMainThread " + this);
            String str = this.userId_;
            if (str != null) {
                Branch.installDeveloperId = str;
                this.prefHelper_.setIdentity(this.userId_);
                BranchLogger.v("Identity is now set to: " + Branch.installDeveloperId);
            }
        } catch (Exception e) {
            BranchLogger.e("Caught Exception: doFinalUpdateOnMainThread " + this + ' ' + e.getMessage());
        }
    }

    @Override // io.branch.referral.ServerRequest
    public void onRequestSucceeded(ServerResponse response, Branch branch) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(branch, "branch");
        BranchLogger.v("onRequestSucceeded " + this);
        if (this.callback_ != null) {
            try {
                jSONObject = branch.getFirstReferringParams();
            } catch (Exception e) {
                BranchLogger.e("Caught exception " + this + " onRequestSucceeded: " + e.getMessage());
                jSONObject = null;
            }
            Branch.BranchReferralInitListener branchReferralInitListener = this.callback_;
            Intrinsics.checkNotNull(branchReferralInitListener);
            branchReferralInitListener.onInitFinished(jSONObject, null);
        }
    }

    @Override // io.branch.referral.ServerRequest
    public void handleFailure(int statusCode, String causeMsg) {
        Intrinsics.checkNotNullParameter(causeMsg, "causeMsg");
        BranchLogger.v("QueueOperationSetIdentity handleFailure " + this);
        if (this.callback_ != null) {
            BranchLogger.v("QueueOperationSetIdentity handleFailure " + this);
            BranchError branchError = new BranchError("Error in setIdentity method. Current identity value: " + this.prefHelper_.getIdentity() + ' ' + causeMsg, -1);
            Branch.BranchReferralInitListener branchReferralInitListener = this.callback_;
            Intrinsics.checkNotNull(branchReferralInitListener);
            branchReferralInitListener.onInitFinished(new JSONObject(), branchError);
        }
    }
}
