package crc6496e3ffb8d5615cdc;

import com.dynatrace.android.callback.Callback;
import crc6488302ad6e9e4df1a.MauiApplication;
import java.util.ArrayList;
import mono.MonoPackageManager;
import mono.android.IGCUserPeer;

/* loaded from: classes2.dex */
public class MainApplication extends MauiApplication implements IGCUserPeer {
    public static final String __md_methods = "";
    private ArrayList refList;

    @Override // crc6488302ad6e9e4df1a.MauiApplication, android.app.Application
    public /* synthetic */ void onCreate() {
        Callback.onCreate(this);
        super.onCreate();
    }

    public MainApplication() {
        MonoPackageManager.setContext(this);
    }

    @Override // crc6488302ad6e9e4df1a.MauiApplication, mono.android.IGCUserPeer
    public void monodroidAddReference(Object obj) {
        if (this.refList == null) {
            this.refList = new ArrayList();
        }
        this.refList.add(obj);
    }

    @Override // crc6488302ad6e9e4df1a.MauiApplication, mono.android.IGCUserPeer
    public void monodroidClearReferences() {
        ArrayList arrayList = this.refList;
        if (arrayList != null) {
            arrayList.clear();
        }
    }
}
