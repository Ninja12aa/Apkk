package com.huawei.hms.api;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Fragment;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.camera.camera2.pipe.internal.j;
import com.huawei.hmf.tasks.Task;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.activity.EnableServiceActivity;
import com.huawei.hms.activity.ForegroundIntentBuilder;
import com.huawei.hms.activity.internal.BusResponseCallback;
import com.huawei.hms.activity.internal.BusResponseResult;
import com.huawei.hms.adapter.AvailableUtil;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.adapter.ui.UpdateAdapter;
import com.huawei.hms.common.ErrorDialogFragment;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.api.AvailabilityException;
import com.huawei.hms.common.api.HuaweiApiCallable;
import com.huawei.hms.common.internal.ConnectionErrorMessages;
import com.huawei.hms.common.internal.DialogRedirect;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.note.AppSpoofResolution;
import com.huawei.hms.update.note.DoNothingResolution;
import com.huawei.hms.update.note.NotInstalledHmsResolution;
import com.huawei.hms.update.ui.UpdateBean;
import com.huawei.hms.utils.Checker;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.ResourceLoaderUtil;
import com.huawei.hms.utils.UIUtil;
import com.huawei.hms.utils.Util;
import p214n8.e;

/* JADX INFO: compiled from: HuaweiApiAvailabilityImpl.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends HuaweiApiAvailability {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f22654a = new a();

    /* JADX INFO: renamed from: com.huawei.hms.api.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HuaweiApiAvailabilityImpl.java */
    public class C0278a implements BusResponseCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e[] f22655a;

        public C0278a(a aVar, e[] eVarArr) {
            this.f22655a = eVarArr;
        }

        @Override // com.huawei.hms.activity.internal.BusResponseCallback
        public final BusResponseResult innerError(Activity activity, int i10, String str) {
            HMSLog.e("HuaweiApiAvailabilityImpl", "Test foreground bus error: resultCode " + i10 + ", errMessage" + str);
            this.f22655a[0].a(new AvailabilityException());
            return null;
        }

        @Override // com.huawei.hms.activity.internal.BusResponseCallback
        public final BusResponseResult succeedReturn(Activity activity, int i10, Intent intent) {
            HMSLog.i("HuaweiApiAvailabilityImpl", "Test foreground bus success: resultCode " + i10 + ", data" + intent);
            return null;
        }
    }

    private a() {
    }

    public static UpdateBean a(Context context) {
        UpdateBean updateBean = new UpdateBean();
        updateBean.setHmsOrApkUpgrade(true);
        updateBean.setClientPackageName(HMSPackageManager.getInstance(context).getHMSPackageName());
        if (TextUtils.isEmpty(updateBean.getClientPackageName())) {
            updateBean.setClientPackageName("com.huawei.hwid");
        }
        updateBean.setClientVersionCode(HuaweiApiAvailability.getServicesVersionCode());
        updateBean.setClientAppId("C10132067");
        if (ResourceLoaderUtil.getmContext() == null) {
            ResourceLoaderUtil.setmContext(context);
        }
        try {
            updateBean.setClientAppName(ResourceLoaderUtil.getString("hms_update_title"));
        } catch (Exception e10) {
            p246p8.a.k(e10, new StringBuilder("getString has Exception:"), "HuaweiApiAvailabilityImpl");
        }
        return updateBean;
    }

    public static void b(Object obj) throws AvailabilityException {
        AvailabilityException availabilityException = new AvailabilityException();
        if ((obj instanceof HuaweiApi ? availabilityException.getConnectionResult((HuaweiApi<? extends Api.ApiOptions>) obj) : availabilityException.getConnectionResult((HuaweiApiCallable) obj)).getErrorCode() == 0) {
            return;
        }
        HMSLog.i("HuaweiApiAvailabilityImpl", "The service is unavailable: " + availabilityException.getMessage());
        throw availabilityException;
    }

    public static Intent c(Context context, int i10) {
        j.r(i10, "Enter getResolveErrorIntent, errorCode: ", "HuaweiApiAvailabilityImpl");
        if (i10 == 1 || i10 == 2) {
            return (Util.isAvailableLibExist(context) && AvailableUtil.isInstallerLibExist(context)) ? (Intent) UpdateAdapter.invokeMethod("com.huawei.hms.update.manager.UpdateManager", "getStartUpdateIntent", new Object[]{context, a(context.getApplicationContext())}) : BridgeActivity.getIntentStartBridgeActivity(context, NotInstalledHmsResolution.class.getName());
        }
        if (i10 == 6) {
            return BridgeActivity.getIntentStartBridgeActivity(context, BindingFailedResolution.class.getName());
        }
        if (i10 == 9 && Util.isAvailableLibExist(context)) {
            return BridgeActivity.getIntentStartBridgeActivity(context, AppSpoofResolution.class.getName());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013 A[Catch: AvailabilityException -> 0x000b, TRY_LEAVE, TryCatch #0 {AvailabilityException -> 0x000b, blocks: (B:4:0x0007, B:8:0x000f, B:10:0x0013), top: B:15:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x000f A[Catch: AvailabilityException -> 0x000b, TryCatch #0 {AvailabilityException -> 0x000b, blocks: (B:4:0x0007, B:8:0x000f, B:10:0x0013), top: B:15:0x0007 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:8:0x000f, please report this as an issue */
    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public final Task<Void> checkApiAccessible(HuaweiApi<?> huaweiApi, HuaweiApi<?>... huaweiApiArr) {
        int i10;
        e eVar = new e();
        if (huaweiApi != null) {
            try {
                b(huaweiApi);
                if (huaweiApiArr != null) {
                    for (HuaweiApi<?> huaweiApi2 : huaweiApiArr) {
                        b(huaweiApi2);
                    }
                }
            } catch (AvailabilityException e10) {
                HMSLog.i("HuaweiApiAvailabilityImpl", "checkApi has AvailabilityException " + e10.getMessage());
            }
        } else if (huaweiApiArr != null) {
            while (i10 < r4) {
                b(huaweiApi2);
            }
        }
        return eVar.f33671a;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013 A[Catch: AvailabilityException -> 0x000b, TRY_LEAVE, TryCatch #0 {AvailabilityException -> 0x000b, blocks: (B:4:0x0007, B:8:0x000f, B:10:0x0013), top: B:15:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x000f A[Catch: AvailabilityException -> 0x000b, TryCatch #0 {AvailabilityException -> 0x000b, blocks: (B:4:0x0007, B:8:0x000f, B:10:0x0013), top: B:15:0x0007 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:8:0x000f, please report this as an issue */
    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public final Task<Void> checkApiAccessible(HuaweiApiCallable huaweiApiCallable, HuaweiApiCallable... huaweiApiCallableArr) {
        int i10;
        e eVar = new e();
        if (huaweiApiCallable != null) {
            try {
                b(huaweiApiCallable);
                if (huaweiApiCallableArr != null) {
                    for (HuaweiApiCallable huaweiApiCallable2 : huaweiApiCallableArr) {
                        b(huaweiApiCallable2);
                    }
                }
            } catch (AvailabilityException e10) {
                HMSLog.i("HuaweiApiAvailabilityImpl", "HuaweiApiCallable checkApi has AvailabilityException " + e10.getMessage());
            }
        } else if (huaweiApiCallableArr != null) {
            while (i10 < r4) {
                b(huaweiApiCallable2);
            }
        }
        return eVar.f33671a;
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public final PendingIntent getErrPendingIntent(Context context, int i10, int i11) {
        HMSLog.i("HuaweiApiAvailabilityImpl", "Enter getResolveErrorPendingIntent, errorCode: " + i10 + " requestCode: " + i11);
        Intent intentC = c(context, i10);
        if (intentC != null) {
            return PendingIntent.getActivity(context, i11, intentC, 67108864);
        }
        return null;
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public final PendingIntent getErrPendingIntent(Context context, ConnectionResult connectionResult) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(connectionResult);
        int errorCode = connectionResult.getErrorCode();
        HMSLog.i("HuaweiApiAvailabilityImpl", "Enter getResolveErrorPendingIntent, errorCode: " + errorCode);
        Intent intentC = c(context, errorCode);
        if (intentC != null) {
            return PendingIntent.getActivity(context, 0, intentC, 67108864);
        }
        return null;
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public final Dialog getErrorDialog(Activity activity, int i10, int i11) {
        Checker.checkNonNull(activity, "activity must not be null.");
        HMSLog.i("HuaweiApiAvailabilityImpl", "Enter getErrorDialog, errorCode: " + i10);
        return getErrorDialog(activity, i10, i11, null);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public final Dialog getErrorDialog(Activity activity, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        Intent intentStartBridgeActivity;
        Checker.checkNonNull(activity, "activity must not be null.");
        HMSLog.i("HuaweiApiAvailabilityImpl", "Enter getErrorDialog, errorCode: " + i10);
        j.r(i10, "getErrorResolutionIntent, errorCode: ", "HuaweiApiAvailabilityImpl");
        if (i10 == 1 || i10 == 2) {
            intentStartBridgeActivity = (Util.isAvailableLibExist(activity) && AvailableUtil.isInstallerLibExist(activity)) ? (Intent) UpdateAdapter.invokeMethod("com.huawei.hms.update.manager.UpdateManager", "startUpdateIntent", new Object[]{activity}) : BridgeActivity.getIntentStartBridgeActivity(activity, DoNothingResolution.class.getName());
        } else if (i10 != 6) {
            intentStartBridgeActivity = (i10 == 9 && Util.isAvailableLibExist(activity)) ? BridgeActivity.getIntentStartBridgeActivity(activity, AppSpoofResolution.class.getName()) : null;
        } else {
            intentStartBridgeActivity = BridgeActivity.getIntentStartBridgeActivity(activity, BindingFailedResolution.class.getName());
        }
        DialogRedirect dialogRedirect = DialogRedirect.getInstance(activity, intentStartBridgeActivity, i11);
        if (i10 == 0) {
            return null;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity, UIUtil.getDialogThemeId(activity));
        builder.setMessage(ConnectionErrorMessages.getErrorMessage(activity, i10));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        builder.setPositiveButton(ConnectionErrorMessages.getErrorDialogButtonMessage(activity, i10), dialogRedirect);
        if (Util.isAvailableLibExist(activity) && AvailableUtil.isInstallerLibExist(activity)) {
            String errorTitle = ConnectionErrorMessages.getErrorTitle(activity, i10);
            if (errorTitle != null) {
                builder.setTitle(errorTitle);
            }
        } else {
            String errorTitle2 = ConnectionErrorMessages.getErrorTitle(activity, i10);
            if (errorTitle2 != null) {
                builder.setTitle(errorTitle2);
            }
        }
        return UIUtil.enableFocusedForButtonsInTV(builder.create());
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public final String getErrorString(int i10) {
        HMSLog.i("HuaweiApiAvailabilityImpl", "Enter getErrorString, errorCode: " + i10);
        return ConnectionResult.getErrorString(i10);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public final Task<Void> getHuaweiServicesReady(Activity activity) {
        Preconditions.checkNotNull(activity);
        e[] eVarArr = {new e()};
        Task task = eVarArr[0].f33671a;
        int iIsHuaweiMobileServicesAvailable = isHuaweiMobileServicesAvailable(activity.getApplicationContext(), 30000000);
        Intent resolveErrorIntent = getResolveErrorIntent(activity, iIsHuaweiMobileServicesAvailable);
        Intent intentStartBridgeActivity = BridgeActivity.getIntentStartBridgeActivity(activity, ResolutionDelegate.class.getName());
        if (resolveErrorIntent != null) {
            ForegroundIntentBuilder.registerResponseCallback(ResolutionDelegate.CALLBACK_METHOD, new C0278a(this, eVarArr));
            Bundle bundle = new Bundle();
            bundle.putParcelable(CommonCode.MapKey.HAS_RESOLUTION, resolveErrorIntent);
            intentStartBridgeActivity.putExtras(bundle);
            activity.startActivity(intentStartBridgeActivity);
        } else if (iIsHuaweiMobileServicesAvailable == 3) {
            Intent intent = new Intent();
            intent.setClass(activity, EnableServiceActivity.class);
            activity.startActivity(intent);
        } else if (iIsHuaweiMobileServicesAvailable == 0) {
            HMSLog.i("HuaweiApiAvailabilityImpl", "The HMS service is available.");
        } else {
            HMSLog.e("HuaweiApiAvailabilityImpl", "Framework can not solve the availability problem.");
            eVarArr[0].a(new AvailabilityException());
        }
        return task;
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public final Intent getResolveErrorIntent(Activity activity, int i10) {
        j.r(i10, "Enter getResolveErrorIntent, errorCode: ", "HuaweiApiAvailabilityImpl");
        if (activity == null) {
            return null;
        }
        if (i10 == 1 || i10 == 2) {
            return (Util.isAvailableLibExist(activity) && AvailableUtil.isInstallerLibExist(activity)) ? (Intent) UpdateAdapter.invokeMethod("com.huawei.hms.update.manager.UpdateManager", "getStartUpdateIntent", new Object[]{activity, a(activity.getApplicationContext())}) : BridgeActivity.getIntentStartBridgeActivity(activity, NotInstalledHmsResolution.class.getName());
        }
        if (i10 == 6) {
            return BridgeActivity.getIntentStartBridgeActivity(activity, BindingFailedResolution.class.getName());
        }
        if (i10 == 9 && Util.isAvailableLibExist(activity)) {
            return BridgeActivity.getIntentStartBridgeActivity(activity, AppSpoofResolution.class.getName());
        }
        return null;
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public final PendingIntent getResolveErrorPendingIntent(Activity activity, int i10) {
        j.r(i10, "Enter getResolveErrorPendingIntent, errorCode: ", "HuaweiApiAvailabilityImpl");
        Intent resolveErrorIntent = getResolveErrorIntent(activity, i10);
        if (resolveErrorIntent != null) {
            return PendingIntent.getActivity(activity, 0, resolveErrorIntent, 67108864);
        }
        return null;
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public final int isHuaweiMobileNoticeAvailable(Context context) {
        Checker.checkNonNull(context, "context must not be null.");
        PackageManagerHelper packageManagerHelper = new PackageManagerHelper(context);
        String hMSPackageNameForMultiService = HMSPackageManager.getInstance(context).getHMSPackageNameForMultiService();
        if (TextUtils.isEmpty(hMSPackageNameForMultiService)) {
            HMSLog.w("HuaweiApiAvailabilityImpl", "hmsPackageName is empty, Service is invalid.");
            return 1;
        }
        if (!PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(packageManagerHelper.getPackageStates(hMSPackageNameForMultiService))) {
            return HMSPackageManager.getInstance(context).isApkUpdateNecessary(20600000) ? 2 : 0;
        }
        HMSLog.w("HuaweiApiAvailabilityImpl", "hmsPackageName is not installed, Service is invalid.");
        return 1;
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public final int isHuaweiMobileServicesAvailable(Context context) {
        Checker.checkNonNull(context, "context must not be null.");
        return HuaweiMobileServicesUtil.isHuaweiMobileServicesAvailable(context, HuaweiApiAvailability.getServicesVersionCode());
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public final int isHuaweiMobileServicesAvailable(Context context, int i10) {
        Checker.checkNonNull(context, "context must not be null.");
        return HuaweiMobileServicesUtil.isHuaweiMobileServicesAvailable(context, i10);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public final boolean isUserResolvableError(int i10) {
        return isUserResolvableError(i10, null);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public final boolean isUserResolvableError(int i10, PendingIntent pendingIntent) {
        if (i10 == 0) {
            return false;
        }
        return pendingIntent != null || i10 == 1 || i10 == 2 || i10 == 6 || i10 == 9;
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public final void popupErrNotification(Context context, ConnectionResult connectionResult) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(connectionResult);
        showErrorNotification(context, connectionResult.getErrorCode());
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public final void resolveError(Activity activity, int i10, int i11) {
        resolveError(activity, i10, i11, null);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public final void resolveError(Activity activity, int i10, int i11, PendingIntent pendingIntent) {
        Checker.checkNonNull(activity, "activity must not be null.");
        if (pendingIntent != null) {
            j.r(i10, "Enter resolveError, param pendingIntent is not null. and.errorCode: ", "HuaweiApiAvailabilityImpl");
        } else {
            j.r(i10, "Enter resolveError, param pendingIntent is  null. get pendingIntent from error code.and.errorCode: ", "HuaweiApiAvailabilityImpl");
            pendingIntent = getResolveErrorPendingIntent(activity, i10);
        }
        if (pendingIntent != null) {
            j.r(i10, "In resolveError, start pendingIntent.errorCode: ", "HuaweiApiAvailabilityImpl");
            try {
                activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i11, null, 0, 0, 0);
            } catch (IntentSender.SendIntentException unused) {
                HMSLog.e("HuaweiApiAvailabilityImpl", "Enter resolveError, start pendingIntent failed.errorCode: " + i10);
            }
        }
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public final boolean showErrorDialogFragment(Activity activity, int i10, int i11) {
        return showErrorDialogFragment(activity, i10, i11, null);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public final boolean showErrorDialogFragment(Activity activity, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        Dialog errorDialog = getErrorDialog(activity, i10, i11, onCancelListener);
        if (errorDialog == null) {
            return false;
        }
        Checker.checkNonNull(activity, "activity must not be null.");
        ErrorDialogFragment.newInstance(errorDialog, onCancelListener).show(activity.getFragmentManager(), HuaweiMobileServicesUtil.HMS_ERROR_DIALOG);
        return true;
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public final boolean showErrorDialogFragment(Activity activity, int i10, Fragment fragment, int i11, DialogInterface.OnCancelListener onCancelListener) {
        return showErrorDialogFragment(activity, i10, i11, onCancelListener);
    }

    @Override // com.huawei.hms.api.HuaweiApiAvailability
    public final void showErrorNotification(Context context, int i10) {
        Checker.checkNonNull(context, "context must not be null.");
        HMSLog.i("HuaweiApiAvailabilityImpl", "Enter showErrorNotification, errorCode: " + i10);
        if (!(context instanceof Activity)) {
            HMSLog.i("HuaweiApiAvailabilityImpl", "context not instanceof Activity");
            return;
        }
        Dialog errorDialog = getErrorDialog((Activity) context, i10, 0);
        if (errorDialog == null) {
            HMSLog.i("HuaweiApiAvailabilityImpl", "showErrorNotification errorDialog can not be null");
        } else {
            errorDialog.show();
        }
    }
}
