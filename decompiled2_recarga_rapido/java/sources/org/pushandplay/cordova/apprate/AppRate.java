package org.pushandplay.cordova.apprate;

import android.app.Activity;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import androidx.appcompat.app.AppCompatActivity;
import com.facebook.internal.AnalyticsEvents;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.review.ReviewManagerFactory;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.LOG;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes2.dex */
public class AppRate extends CordovaPlugin {
    @Override // org.apache.cordova.CordovaPlugin
    public boolean execute(String str, JSONArray jSONArray, final CallbackContext callbackContext) throws JSONException {
        try {
            if (str.equals("isNativePromptAvailable")) {
                callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, true));
                return true;
            }
            if (str.equals("getAppVersion")) {
                callbackContext.success(this.cordova.getActivity().getPackageManager().getPackageInfo(this.cordova.getActivity().getPackageName(), 0).versionName);
                return true;
            }
            if (str.equals("getAppTitle")) {
                PackageManager packageManager = this.cordova.getActivity().getPackageManager();
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(this.cordova.getActivity().getApplicationContext().getApplicationInfo().packageName, 0);
                callbackContext.success((String) (applicationInfo != null ? packageManager.getApplicationLabel(applicationInfo) : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN));
                return true;
            }
            if (!str.equals("launchReview")) {
                return false;
            }
            final AppCompatActivity activity = this.cordova.getActivity();
            final ReviewManager create = ReviewManagerFactory.create(activity);
            create.requestReviewFlow().addOnCompleteListener(new OnCompleteListener() { // from class: org.pushandplay.cordova.apprate.AppRate$$ExternalSyntheticLambda1
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    AppRate.lambda$execute$1(ReviewManager.this, activity, callbackContext, task);
                }
            });
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            callbackContext.success("N/A");
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$execute$1(ReviewManager reviewManager, Activity activity, final CallbackContext callbackContext, final Task task) {
        if (task.isSuccessful()) {
            LOG.d("AppRate", "request review success");
            reviewManager.launchReviewFlow(activity, (ReviewInfo) task.getResult()).addOnCompleteListener(new OnCompleteListener() { // from class: org.pushandplay.cordova.apprate.AppRate$$ExternalSyntheticLambda0
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task2) {
                    AppRate.lambda$execute$0(Task.this, callbackContext, task2);
                }
            });
            return;
        }
        Exception exception = task.getException();
        LOG.d("AppRate", "Failed to launch review", exception);
        callbackContext.error("Failed to launch review flow - " + exception.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$execute$0(Task task, CallbackContext callbackContext, Task task2) {
        if (task.isSuccessful()) {
            LOG.d("AppRate", "launch review success");
            callbackContext.success();
            return;
        }
        Exception exception = task.getException();
        LOG.d("AppRate", "Failed to launch review", exception);
        callbackContext.error("Failed to launch review - " + exception.getMessage());
    }
}
