package com.huawei.hms.adapter;

import android.content.Context;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.common.internal.Objects;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes.dex */
public class OuterBinderAdapter extends BinderAdapter {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f22584j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static OuterBinderAdapter f22585k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f22586l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f22587m;

    private OuterBinderAdapter(Context context, String str, String str2) {
        super(context, str, str2);
    }

    public static BinderAdapter getInstance(Context context, String str, String str2) {
        OuterBinderAdapter outerBinderAdapter;
        HMSLog.i("OuterBinderAdapter", "OuterBinderAdapter getInstance.");
        synchronized (f22584j) {
            try {
                if (f22585k == null) {
                    f22586l = str;
                    f22587m = str2;
                    f22585k = new OuterBinderAdapter(context, str, str2);
                } else if (!Objects.equal(f22586l, str) || !Objects.equal(f22587m, str2)) {
                    HMSLog.i("OuterBinderAdapter", "OuterBinderAdapter getInstance refresh adapter");
                    f22586l = str;
                    f22587m = str2;
                    f22585k.unBind();
                    f22585k = new OuterBinderAdapter(context, str, str2);
                }
                outerBinderAdapter = f22585k;
            } catch (Throwable th) {
                throw th;
            }
        }
        return outerBinderAdapter;
    }

    @Override // com.huawei.hms.adapter.BinderAdapter
    public final int c() {
        return 1001;
    }

    @Override // com.huawei.hms.adapter.BinderAdapter
    public final int d() {
        return CommonCode.BusInterceptor.PRIVACY_CANCEL;
    }
}
