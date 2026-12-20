package com.huawei.agconnect.core.impl;

import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.core.Service;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ServiceRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f22513a = new HashMap();

    static {
        new HashMap();
        new HashMap();
    }

    public ServiceRepository(List<Service> list, Context context) {
        new HashMap();
        a(list);
    }

    public final void a(List list) {
        Log.d("AGC_ServiceRepository", "addService start");
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Service service = (Service) it.next();
            service.getClass();
            this.f22513a.put(service.f22505a, service);
        }
        Log.d("AGC_ServiceRepository", "addService end");
    }
}
