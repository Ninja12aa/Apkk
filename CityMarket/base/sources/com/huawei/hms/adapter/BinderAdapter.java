package com.huawei.hms.adapter;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.api.BindingFailedResolution;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Util;

/* JADX INFO: loaded from: classes.dex */
public class BinderAdapter implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BinderCallBack f22569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IBinder f22570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f22571f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f22572g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Handler f22573h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Handler f22574i = null;

    public interface BinderCallBack {
        void onBinderFailed(int i10);

        void onBinderFailed(int i10, Intent intent);

        void onNullBinding(ComponentName componentName);

        void onServiceConnected(ComponentName componentName, IBinder iBinder);

        void onServiceDisconnected(ComponentName componentName);

        void onTimedDisconnected();
    }

    public BinderAdapter(Context context, String str, String str2) {
        this.f22566a = context;
        this.f22567b = str;
        this.f22568c = str2;
    }

    public final void a() {
        synchronized (this.f22571f) {
            try {
                Handler handler = this.f22573h;
                if (handler != null) {
                    handler.removeMessages(c());
                    this.f22573h = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        HMSLog.e("BinderAdapter", "In connect, bind core service fail");
        try {
            ComponentName componentName = new ComponentName(this.f22566a.getApplicationInfo().packageName, "com.huawei.hms.activity.BridgeActivity");
            Intent intent = new Intent();
            intent.setComponent(componentName);
            intent.putExtra(BridgeActivity.EXTRA_DELEGATE_CLASS_NAME, BindingFailedResolution.class.getName());
            BinderCallBack binderCallBack = this.f22569d;
            if (binderCallBack != null) {
                binderCallBack.onBinderFailed(-1, intent);
            }
        } catch (RuntimeException e10) {
            HMSLog.e("BinderAdapter", "getBindFailPendingIntent failed " + e10.getMessage());
        }
    }

    public void binder(BinderCallBack binderCallBack) {
        if (binderCallBack == null) {
            return;
        }
        this.f22569d = binderCallBack;
        if (TextUtils.isEmpty(this.f22567b) || TextUtils.isEmpty(this.f22568c)) {
            b();
        }
        Intent intent = new Intent(this.f22567b);
        try {
            intent.setPackage(this.f22568c);
        } catch (IllegalArgumentException unused) {
            HMSLog.e("BinderAdapter", "IllegalArgumentException when bindCoreService intent.setPackage");
            b();
        }
        synchronized (this.f22571f) {
            try {
                if (!this.f22566a.bindService(intent, this, 1)) {
                    this.f22572g = true;
                    b();
                    return;
                }
                Handler handler = this.f22573h;
                if (handler != null) {
                    handler.removeMessages(c());
                } else {
                    this.f22573h = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.huawei.hms.adapter.BinderAdapter.1
                        @Override // android.os.Handler.Callback
                        public boolean handleMessage(Message message) {
                            if (message == null) {
                                return false;
                            }
                            int i10 = message.what;
                            BinderAdapter binderAdapter = BinderAdapter.this;
                            if (i10 != binderAdapter.c()) {
                                return false;
                            }
                            HMSLog.e("BinderAdapter", "In connect, bind core service time out");
                            BinderCallBack binderCallBack2 = binderAdapter.f22569d;
                            if (binderCallBack2 == null) {
                                return true;
                            }
                            binderCallBack2.onBinderFailed(-1);
                            return true;
                        }
                    });
                }
                this.f22573h.sendEmptyMessageDelayed(c(), 10000L);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int c() {
        return 0;
    }

    public int d() {
        return 0;
    }

    public String getServiceAction() {
        return this.f22567b;
    }

    public IBinder getServiceBinder() {
        return this.f22570e;
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        HMSLog.e("BinderAdapter", "Enter onNullBinding, than unBind.");
        if (this.f22572g) {
            this.f22572g = false;
            return;
        }
        unBind();
        a();
        BinderCallBack binderCallBack = this.f22569d;
        if (binderCallBack != null) {
            binderCallBack.onNullBinding(componentName);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HMSLog.i("BinderAdapter", "BinderAdapter Enter onServiceConnected.");
        this.f22570e = iBinder;
        a();
        BinderCallBack binderCallBack = this.f22569d;
        if (binderCallBack != null) {
            binderCallBack.onServiceConnected(componentName, iBinder);
        }
        Handler handler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.huawei.hms.adapter.BinderAdapter.2
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message == null) {
                    return false;
                }
                int i10 = message.what;
                BinderAdapter binderAdapter = BinderAdapter.this;
                if (i10 != binderAdapter.d()) {
                    return false;
                }
                HMSLog.i("BinderAdapter", "The serviceConnection has been bind for 1800s, need to unbind.");
                binderAdapter.unBind();
                BinderCallBack binderCallBack2 = binderAdapter.f22569d;
                if (binderCallBack2 == null) {
                    return true;
                }
                binderCallBack2.onTimedDisconnected();
                return true;
            }
        });
        this.f22574i = handler;
        handler.sendEmptyMessageDelayed(d(), 1800000L);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        HMSLog.i("BinderAdapter", "Enter onServiceDisconnected.");
        BinderCallBack binderCallBack = this.f22569d;
        if (binderCallBack != null) {
            binderCallBack.onServiceDisconnected(componentName);
        }
        HMSLog.d("BinderAdapter", "removeDelayDisconnectTask.");
        synchronized (BinderAdapter.class) {
            try {
                Handler handler = this.f22574i;
                if (handler != null) {
                    handler.removeMessages(d());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void unBind() {
        Util.unBindServiceCatchException(this.f22566a, this);
    }

    public void updateDelayTask() {
        HMSLog.d("BinderAdapter", "updateDelayTask.");
        synchronized (BinderAdapter.class) {
            try {
                Handler handler = this.f22574i;
                if (handler != null) {
                    handler.removeMessages(d());
                    this.f22574i.sendEmptyMessageDelayed(d(), 1800000L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
