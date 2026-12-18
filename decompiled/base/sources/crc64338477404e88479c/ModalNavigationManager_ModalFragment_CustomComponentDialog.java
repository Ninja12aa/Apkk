package crc64338477404e88479c;

import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.activity.ComponentDialog;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class ModalNavigationManager_ModalFragment_CustomComponentDialog extends ComponentDialog implements IGCUserPeer {
    private ArrayList refList;

    private native boolean n_dispatchTouchEvent(MotionEvent motionEvent);

    private native boolean n_onKeyDown(int i, KeyEvent keyEvent);

    private native boolean n_onKeyLongPress(int i, KeyEvent keyEvent);

    private native boolean n_onKeyMultiple(int i, int i2, KeyEvent keyEvent);

    private native boolean n_onKeyShortcut(int i, KeyEvent keyEvent);

    private native boolean n_onKeyUp(int i, KeyEvent keyEvent);

    public ModalNavigationManager_ModalFragment_CustomComponentDialog(Context context) {
        super(context);
        if (getClass() == ModalNavigationManager_ModalFragment_CustomComponentDialog.class) {
            TypeManager.Activate("Microsoft.Maui.Controls.Platform.ModalNavigationManager+ModalFragment+CustomComponentDialog, Microsoft.Maui.Controls", "Android.Content.Context, Mono.Android", this, new Object[]{context});
        }
    }

    public ModalNavigationManager_ModalFragment_CustomComponentDialog(Context context, int i) {
        super(context, i);
        if (getClass() == ModalNavigationManager_ModalFragment_CustomComponentDialog.class) {
            TypeManager.Activate("Microsoft.Maui.Controls.Platform.ModalNavigationManager+ModalFragment+CustomComponentDialog, Microsoft.Maui.Controls", "Android.Content.Context, Mono.Android:System.Int32, System.Private.CoreLib", this, new Object[]{context, Integer.valueOf(i)});
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return n_onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        return n_onKeyLongPress(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyMultiple(int i, int i2, KeyEvent keyEvent) {
        return n_onKeyMultiple(i, i2, keyEvent);
    }

    @Override // android.app.Dialog
    public boolean onKeyShortcut(int i, KeyEvent keyEvent) {
        return n_onKeyShortcut(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        return n_onKeyUp(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return n_dispatchTouchEvent(motionEvent);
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
