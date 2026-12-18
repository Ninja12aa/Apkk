package mono.com.google.firebase;

import com.google.firebase.FirebaseAppLifecycleListener;
import com.google.firebase.FirebaseOptions;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class FirebaseAppLifecycleListenerImplementor implements IGCUserPeer, FirebaseAppLifecycleListener {
    private ArrayList refList;

    private native void n_onDeleted(String str, FirebaseOptions firebaseOptions);

    public FirebaseAppLifecycleListenerImplementor() {
        if (getClass() == FirebaseAppLifecycleListenerImplementor.class) {
            TypeManager.Activate("Firebase.IFirebaseAppLifecycleListenerImplementor, Xamarin.Firebase.Common", "", this, new Object[0]);
        }
    }

    @Override // com.google.firebase.FirebaseAppLifecycleListener
    public void onDeleted(String str, FirebaseOptions firebaseOptions) {
        n_onDeleted(str, firebaseOptions);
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
