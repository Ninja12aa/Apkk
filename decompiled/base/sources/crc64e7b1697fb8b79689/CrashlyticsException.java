package crc64e7b1697fb8b79689;

import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.Runtime;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class CrashlyticsException extends Exception implements IGCUserPeer {
    public static final String __md_methods = "";
    private ArrayList refList;

    static {
        Runtime.register("Broxel.Firebase.Crashlytics.Platforms.Android.CrashlyticsException, Plugin.Firebase.Crashlytics", CrashlyticsException.class, "");
    }

    public CrashlyticsException(String str) {
        super(str);
        if (getClass() == CrashlyticsException.class) {
            TypeManager.Activate("Broxel.Firebase.Crashlytics.Platforms.Android.CrashlyticsException, Plugin.Firebase.Crashlytics", "System.String, System.Private.CoreLib", this, new Object[]{str});
        }
    }

    @Override // mono.android.IGCUserPeer
    public void monodroidAddReference(Object obj) {
        if (this.refList == null) {
            this.refList = new ArrayList();
        }
        this.refList.add(obj);
    }

    @Override // mono.android.IGCUserPeer
    public void monodroidClearReferences() {
        ArrayList arrayList = this.refList;
        if (arrayList != null) {
            arrayList.clear();
        }
    }
}
