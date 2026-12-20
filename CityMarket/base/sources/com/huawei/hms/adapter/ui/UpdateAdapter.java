package com.huawei.hms.adapter.ui;

import B.l;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.camera.camera2.pipe.internal.j;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.adapter.AvailableUtil;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.adapter.sysobs.SystemManager;
import com.huawei.hms.availableupdate.UpdateAdapterMgr;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.kpms.KpmsConstant;
import com.huawei.hms.update.ui.UpdateBean;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class UpdateAdapter implements IBridgeActivityDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference<Activity> f22604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f22605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public UpdateBean f22607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f22608e = false;

    public static Object a(String str, String str2, Object[] objArr) throws IllegalAccessException, InstantiationException, ClassNotFoundException, InvocationTargetException {
        if (TextUtils.isEmpty(str)) {
            HMSLog.e("UpdateAdapter", "className is empty.");
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            HMSLog.e("UpdateAdapter", "methodName is empty.");
            return null;
        }
        if (objArr == null) {
            HMSLog.e("UpdateAdapter", "args is null.");
            return null;
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i10 = 0; i10 < objArr.length; i10++) {
            Object obj = objArr[i10];
            if (obj instanceof Activity) {
                clsArr[i10] = Activity.class;
            } else if (obj instanceof Context) {
                clsArr[i10] = Context.class;
            } else if (obj instanceof UpdateBean) {
                clsArr[i10] = UpdateBean.class;
            } else if (obj instanceof Integer) {
                clsArr[i10] = Integer.TYPE;
            } else if (obj instanceof Boolean) {
                clsArr[i10] = Boolean.TYPE;
            } else {
                HMSLog.e("UpdateAdapter", "not set args[" + i10 + "] type");
            }
        }
        Class<?> cls = Class.forName(str);
        return cls.getMethod(str2, clsArr).invoke(cls.getDeclaredConstructor(null).newInstance(null), objArr);
    }

    public static Object invokeMethod(String str, String str2, Object[] objArr) {
        try {
            return a(str, str2, objArr);
        } catch (Throwable th) {
            StringBuilder sbM = l.m("invoke ", str, ".", str2, " fail. ");
            sbM.append(th.getMessage());
            HMSLog.e("UpdateAdapter", sbM.toString());
            return null;
        }
    }

    public final void b() {
        Activity activityC = c();
        if (activityC == null || activityC.isFinishing()) {
            return;
        }
        activityC.finish();
    }

    public final Activity c() {
        WeakReference<Activity> weakReference = this.f22604a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final void d() {
        SystemManager.getInstance().notifyUpdateResult(8);
        b();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public int getRequestCode() {
        return 1001;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityCreate(Activity activity) {
        if (activity == null) {
            HMSLog.i("UpdateAdapter", "activity == null");
            d();
            return;
        }
        if (activity.isFinishing()) {
            HMSLog.i("UpdateAdapter", "activity is finishing");
            d();
            return;
        }
        this.f22605b = activity.getApplicationContext();
        this.f22604a = new WeakReference<>(activity);
        UpdateAdapterMgr.INST.onActivityCreate(c());
        Intent intent = activity.getIntent();
        if (intent == null) {
            d();
            return;
        }
        try {
            this.f22606c = intent.getIntExtra(CommonCode.MapKey.UPDATE_VERSION, 0);
        } catch (Throwable th) {
            HMSLog.e("UpdateAdapter", "get update_version:" + th.getMessage());
        }
        if (this.f22606c == 0) {
            d();
            return;
        }
        if (intent.hasExtra("installHMS")) {
            this.f22608e = true;
        }
        if (intent.getBooleanExtra(CommonCode.MapKey.NEW_UPDATE, false)) {
            HMSLog.i("UpdateAdapter", "4.0 framework HMSCore upgrade process");
            String hMSPackageName = HMSPackageManager.getInstance(activity.getApplicationContext()).getHMSPackageName();
            if (TextUtils.isEmpty(hMSPackageName)) {
                HMSLog.w("UpdateAdapter", "hmsPackageName is empty, update invalid.");
                d();
                return;
            }
            ComponentName componentName = new ComponentName(hMSPackageName, "com.huawei.hms.fwksdk.stub.UpdateStubActivity");
            Intent intent2 = new Intent();
            intent2.putExtra(KpmsConstant.CALLER_PACKAGE_NAME, activity.getApplicationContext().getPackageName());
            intent2.putExtra(KpmsConstant.UPDATE_PACKAGE_NAME, hMSPackageName);
            intent2.setComponent(componentName);
            activity.startActivityForResult(intent2, 1001);
            return;
        }
        try {
            if (AvailableUtil.isInstallerLibExist(this.f22605b)) {
                UpdateBean updateBean = (UpdateBean) a("com.huawei.hms.adapter.ui.InstallerAdapter", "setUpdateBean", new Object[]{activity, Integer.valueOf(this.f22606c), Boolean.valueOf(this.f22608e)});
                this.f22607d = updateBean;
                a("com.huawei.hms.adapter.ui.InstallerAdapter", "startUpdateHms", new Object[]{activity, updateBean, 1001});
                this.f22607d = null;
            }
        } catch (Throwable th2) {
            HMSLog.e("UpdateAdapter", "InstallerAdapter.startUpdateHms is failed. message：" + th2.getMessage());
            d();
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeActivityDestroy() {
        HMSLog.i("UpdateAdapter", "onBridgeActivityDestroy");
        UpdateAdapterMgr.INST.onActivityDestroy(c());
        this.f22604a = null;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0111  */
    /* JADX WARN: Code duplicated, block: B:59:0x0119  */
    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public boolean onBridgeActivityResult(int i10, int i11, Intent intent) {
        boolean z10;
        int intExtra;
        if (i10 != getRequestCode()) {
            this.f22607d = null;
            return false;
        }
        j.r(i11, "onBridgeActivityResult ", "UpdateAdapter");
        if (AvailableUtil.isInstallerLibExist(this.f22605b) && i11 == 1214) {
            HMSLog.i("UpdateAdapter", "Enter update escape route");
            Activity activityC = c();
            if (activityC == null) {
                HMSLog.e("UpdateAdapter", "bridgeActivity is null, update escape failed ");
                this.f22607d = null;
                return true;
            }
            invokeMethod("com.huawei.hms.update.manager.UpdateManager", "startUpdate", new Object[]{activityC, 1001, this.f22607d});
            this.f22607d = null;
        }
        int intExtra2 = -1;
        if (i11 == -1) {
            if (intent != null) {
                try {
                    intExtra = intent.getIntExtra(KpmsConstant.KIT_UPDATE_RESULT, 0);
                } catch (Throwable unused) {
                    HMSLog.w("UpdateAdapter", "get kit_update_result failed, throwable occur.");
                    intExtra = 0;
                }
                if (intExtra == 1) {
                    HMSLog.i("UpdateAdapter", "new framework update process,Error resolved successfully!");
                    SystemManager.getInstance().notifyUpdateResult(0);
                    this.f22607d = null;
                    b();
                    return true;
                }
                try {
                    intExtra2 = intent.getIntExtra(BridgeActivity.EXTRA_RESULT, -1);
                } catch (Throwable unused2) {
                    HMSLog.w("UpdateAdapter", "get extra_result failed, throwable occur.");
                }
                if (intExtra2 == 0) {
                    HMSLog.i("UpdateAdapter", "Error resolved successfully!");
                    SystemManager.getInstance().notifyUpdateResult(0);
                } else if (intExtra2 == 13) {
                    HMSLog.i("UpdateAdapter", "Resolve error process canceled by user!");
                    SystemManager.getInstance().notifyUpdateResult(13);
                } else if (intExtra2 == 8) {
                    HMSLog.i("UpdateAdapter", "Internal error occurred, recommended retry.");
                    SystemManager.getInstance().notifyUpdateResult(8);
                } else {
                    HMSLog.i("UpdateAdapter", "Other error codes.");
                    SystemManager.getInstance().notifyUpdateResult(intExtra2);
                }
            }
        } else if (i11 == 0) {
            HMSLog.i("UpdateAdapter", "Activity.RESULT_CANCELED");
            this.f22607d = null;
            Activity activityC2 = c();
            if (activityC2 == null) {
                return true;
            }
            String hMSPackageName = HMSPackageManager.getInstance(activityC2.getApplicationContext()).getHMSPackageName();
            if (TextUtils.isEmpty(hMSPackageName)) {
                hMSPackageName = "com.huawei.hwid";
            }
            if (this.f22608e) {
                HMSLog.i("UpdateAdapter", "Resolve error, process canceled by user clicking back button!");
                SystemManager.getInstance().notifyUpdateResult(13);
            } else {
                int i12 = this.f22606c;
                if (TextUtils.isEmpty(hMSPackageName) || i12 == 0) {
                    HMSLog.w("UpdateAdapter", "Please check your params, one of params is invalid.");
                } else {
                    PackageManagerHelper packageManagerHelper = new PackageManagerHelper(activityC2);
                    if (PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(packageManagerHelper.getPackageStates(hMSPackageName)) || packageManagerHelper.getPackageVersionCode(hMSPackageName) < i12) {
                        z10 = true;
                    }
                    if (z10) {
                        HMSLog.i("UpdateAdapter", "Resolve error, process canceled by user clicking back button!");
                        SystemManager.getInstance().notifyUpdateResult(13);
                    } else {
                        SystemManager.getInstance().notifyUpdateResult(0);
                    }
                }
                z10 = false;
                if (z10) {
                    HMSLog.i("UpdateAdapter", "Resolve error, process canceled by user clicking back button!");
                    SystemManager.getInstance().notifyUpdateResult(13);
                } else {
                    SystemManager.getInstance().notifyUpdateResult(0);
                }
            }
        } else if (i11 == 1) {
            SystemManager.getInstance().notifyUpdateResult(28);
        }
        b();
        return true;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onBridgeConfigurationChanged() {
        HMSLog.i("UpdateAdapter", "onBridgeConfigurationChanged");
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    public void onKeyUp(int i10, KeyEvent keyEvent) {
        HMSLog.i("UpdateAdapter", "On key up when resolve conn error");
    }
}
