package Y4;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MetadataBackendRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f9896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f9897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f9898c;

    /* JADX INFO: compiled from: MetadataBackendRegistry.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f9899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Map<String, String> f9900b = null;

        public a(Context context) {
            this.f9899a = context;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x003a  */
        /* JADX WARN: Code duplicated, block: B:17:0x0044  */
        /* JADX WARN: Code duplicated, block: B:20:0x0057  */
        public final c a(String str) {
            Bundle bundle;
            Map<String, String> mapEmptyMap;
            Object obj;
            if (this.f9900b == null) {
                Context context = this.f9899a;
                try {
                    PackageManager packageManager = context.getPackageManager();
                    if (packageManager == null) {
                        Log.w("BackendRegistry", "Context has no PackageManager.");
                    } else {
                        ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                        if (serviceInfo == null) {
                            Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                        } else {
                            bundle = serviceInfo.metaData;
                        }
                        if (bundle == null) {
                            Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                            mapEmptyMap = Collections.emptyMap();
                        } else {
                            HashMap map = new HashMap();
                            for (String str2 : bundle.keySet()) {
                                obj = bundle.get(str2);
                                if (!(obj instanceof String) && str2.startsWith("backend:")) {
                                    for (String str3 : ((String) obj).split(",", -1)) {
                                        String strTrim = str3.trim();
                                        if (!strTrim.isEmpty()) {
                                            map.put(strTrim, str2.substring(8));
                                        }
                                    }
                                }
                            }
                            mapEmptyMap = map;
                        }
                        this.f9900b = mapEmptyMap;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    Log.w("BackendRegistry", "Application info not found.");
                }
                bundle = null;
                if (bundle == null) {
                    Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                    mapEmptyMap = Collections.emptyMap();
                } else {
                    HashMap map2 = new HashMap();
                    while (r6.hasNext()) {
                        obj = bundle.get(str2);
                        if (!(obj instanceof String)) {
                        }
                    }
                    mapEmptyMap = map2;
                }
                this.f9900b = mapEmptyMap;
            }
            String str4 = this.f9900b.get(str);
            if (str4 == null) {
                return null;
            }
            try {
                return (c) Class.forName(str4).asSubclass(c.class).getDeclaredConstructor(null).newInstance(null);
            } catch (ClassNotFoundException e10) {
                Log.w("BackendRegistry", "Class " + str4 + " is not found.", e10);
                return null;
            } catch (IllegalAccessException e11) {
                Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e11);
                return null;
            } catch (InstantiationException e12) {
                Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e12);
                return null;
            } catch (NoSuchMethodException e13) {
                Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e13);
                return null;
            } catch (InvocationTargetException e14) {
                Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e14);
                return null;
            }
        }
    }

    public i(a aVar, g gVar) {
        this.f9898c = new HashMap();
        this.f9896a = aVar;
        this.f9897b = gVar;
    }

    public i(Context context, g gVar) {
        this(new a(context), gVar);
    }

    @Override // Y4.d
    public final synchronized k a(String str) {
        if (this.f9898c.containsKey(str)) {
            return (k) this.f9898c.get(str);
        }
        c cVarA = this.f9896a.a(str);
        if (cVarA == null) {
            return null;
        }
        g gVar = this.f9897b;
        k kVarCreate = cVarA.create(new b(gVar.f9890a, gVar.f9891b, gVar.f9892c, str));
        this.f9898c.put(str, kVarCreate);
        return kVarCreate;
    }
}
