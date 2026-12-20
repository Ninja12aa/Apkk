package com.huawei.hms.adapter;

import android.content.Context;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes.dex */
public class InnerBinderAdapter extends BinderAdapter {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f22582j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static InnerBinderAdapter f22583k;

    private InnerBinderAdapter(Context context, String str, String str2) {
        super(context, str, str2);
    }

    public static BinderAdapter getInstance(Context context, String str, String str2) {
        InnerBinderAdapter innerBinderAdapter;
        HMSLog.i("InnerBinderAdapter", "InnerBinderAdapter getInstance.");
        synchronized (f22582j) {
            try {
                if (f22583k == null) {
                    f22583k = new InnerBinderAdapter(context, str, str2);
                }
                innerBinderAdapter = f22583k;
            } catch (Throwable th) {
                throw th;
            }
        }
        return innerBinderAdapter;
    }

    @Override // com.huawei.hms.adapter.BinderAdapter
    public final int c() {
        return 2001;
    }

    @Override // com.huawei.hms.adapter.BinderAdapter
    public final int d() {
        return 2002;
    }
}
