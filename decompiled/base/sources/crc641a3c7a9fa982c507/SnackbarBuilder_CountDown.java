package crc641a3c7a9fa982c507;

import android.os.CountDownTimer;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class SnackbarBuilder_CountDown extends CountDownTimer implements IGCUserPeer {
    private ArrayList refList;

    private native void n_onFinish();

    private native void n_onTick(long j);

    public SnackbarBuilder_CountDown(long j, long j2) {
        super(j, j2);
        if (getClass() == SnackbarBuilder_CountDown.class) {
            TypeManager.Activate("Controls.UserDialogs.Maui.SnackbarBuilder+CountDown, Controls.UserDialogs.Maui", "System.Int64, System.Private.CoreLib:System.Int64, System.Private.CoreLib", this, new Object[]{Long.valueOf(j), Long.valueOf(j2)});
        }
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        n_onFinish();
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j) {
        n_onTick(j);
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
