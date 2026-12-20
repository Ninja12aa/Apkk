package com.huawei.agconnect.core.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.huawei.agconnect.core.ServiceDiscovery;
import com.huawei.agconnect.core.ServiceRegistrar;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ServiceRegistrarParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22512a;

    public static class ValueComparator implements Comparator<Map.Entry<String, Integer>>, Serializable {
        private ValueComparator() {
        }

        @Override // java.util.Comparator
        public final int compare(Map.Entry<String, Integer> entry, Map.Entry<String, Integer> entry2) {
            return entry.getValue().intValue() - entry2.getValue().intValue();
        }
    }

    public ServiceRegistrarParser(Context context) {
        this.f22512a = context;
    }

    public final ArrayList a() {
        Bundle bundle;
        StringBuilder sb2;
        String string;
        ServiceRegistrar serviceRegistrar;
        String strConcat;
        Log.i("AGC_Registrar", "getServices");
        ArrayList<String> arrayList = new ArrayList();
        Context context = this.f22512a;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            bundle = null;
        } else {
            try {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ServiceDiscovery.class), 128);
                if (serviceInfo == null) {
                    Log.e("AGC_Registrar", "Can not found ServiceDiscovery service.");
                    bundle = null;
                } else {
                    bundle = serviceInfo.metaData;
                }
            } catch (PackageManager.NameNotFoundException e10) {
                Log.e("AGC_Registrar", "get ServiceDiscovery exception." + e10.getLocalizedMessage());
            }
        }
        if (bundle != null) {
            HashMap map = new HashMap(10);
            for (String str : bundle.keySet()) {
                if ("com.huawei.agconnect.core.ServiceRegistrar".equals(bundle.getString(str))) {
                    String[] strArrSplit = str.split(":");
                    if (strArrSplit.length == 2) {
                        try {
                            map.put(strArrSplit[0], Integer.valueOf(strArrSplit[1]));
                        } catch (NumberFormatException e11) {
                            strConcat = "registrar configuration format error:" + e11.getMessage();
                            Log.e("AGC_Registrar", strConcat);
                        }
                    } else if (strArrSplit.length == 1) {
                        map.put(strArrSplit[0], 1000);
                    } else {
                        strConcat = "registrar configuration error, ".concat(str);
                        Log.e("AGC_Registrar", strConcat);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(map.entrySet());
            Collections.sort(arrayList2, new ValueComparator());
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(((Map.Entry) it.next()).getKey());
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (String str2 : arrayList) {
            try {
                Class<?> cls = Class.forName(str2);
                if (ServiceRegistrar.class.isAssignableFrom(cls)) {
                    serviceRegistrar = (ServiceRegistrar) Class.forName(str2).newInstance();
                } else {
                    Log.e("AGC_Registrar", cls + " must extends from ServiceRegistrar.");
                    serviceRegistrar = null;
                }
            } catch (ClassNotFoundException e12) {
                string = "Can not found service class, " + e12.getMessage();
                Log.e("AGC_Registrar", string);
            } catch (IllegalAccessException e13) {
                e = e13;
                sb2 = new StringBuilder("instantiate service class exception ");
                sb2.append(e.getLocalizedMessage());
                string = sb2.toString();
                Log.e("AGC_Registrar", string);
            } catch (InstantiationException e14) {
                e = e14;
                sb2 = new StringBuilder("instantiate service class exception ");
                sb2.append(e.getLocalizedMessage());
                string = sb2.toString();
                Log.e("AGC_Registrar", string);
            }
            if (serviceRegistrar != null) {
                serviceRegistrar.a();
                List listB = serviceRegistrar.b();
                if (listB != null) {
                    arrayList3.addAll(listB);
                }
            }
        }
        Log.i("AGC_Registrar", "services:" + arrayList3.size());
        return arrayList3;
    }
}
