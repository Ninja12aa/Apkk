package crc64642f8023aa683dcb;

import android.util.LruCache;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class LRUCache extends LruCache implements IGCUserPeer {
    private ArrayList refList;

    private native void n_entryRemoved(boolean z, Object obj, Object obj2, Object obj3);

    private native int n_sizeOf(Object obj, Object obj2);

    public LRUCache(int i) {
        super(i);
        if (getClass() == LRUCache.class) {
            TypeManager.Activate("FFImageLoading.Cache.LRUCache, FFImageLoading.Maui", "System.Int32, System.Private.CoreLib", this, new Object[]{Integer.valueOf(i)});
        }
    }

    @Override // android.util.LruCache
    public int sizeOf(Object obj, Object obj2) {
        return n_sizeOf(obj, obj2);
    }

    @Override // android.util.LruCache
    public void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        n_entryRemoved(z, obj, obj2, obj3);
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
