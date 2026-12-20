package com.huawei.hms.api;

import android.os.RemoteException;
import android.text.TextUtils;
import com.huawei.hms.core.aidl.d;
import com.huawei.hms.core.aidl.f;
import com.huawei.hms.core.aidl.g;
import com.huawei.hms.core.aidl.j;
import com.huawei.hms.support.api.transport.DatagramTransport;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes.dex */
public class IPCCallback extends d.a {
    private static final String TAG = "IPCCallback";
    private final DatagramTransport.a mCallback;
    private final Class<? extends f> mResponseClass;

    public IPCCallback(Class<? extends f> cls, DatagramTransport.a aVar) {
        this.mResponseClass = cls;
        this.mCallback = aVar;
    }

    @Override // com.huawei.hms.core.aidl.d
    public void call(com.huawei.hms.core.aidl.c cVar) throws RemoteException {
        f fVarNewResponseInstance;
        if (cVar == null || TextUtils.isEmpty(cVar.f22845a)) {
            HMSLog.e(TAG, "In call, URI cannot be empty.");
            throw new RemoteException();
        }
        g gVarA = com.huawei.hms.core.aidl.b.a(cVar.f22847c);
        if (cVar.f22848d == null) {
            fVarNewResponseInstance = null;
        } else {
            fVarNewResponseInstance = newResponseInstance();
            if (fVarNewResponseInstance != null) {
                gVarA.b(cVar.f22848d, fVarNewResponseInstance);
            }
        }
        DatagramTransport.a aVar = this.mCallback;
        if (aVar != null) {
            if (cVar.f22846b == null) {
                aVar.a(0, fVarNewResponseInstance);
                return;
            }
            j jVar = new j();
            gVarA.b(cVar.f22846b, jVar);
            this.mCallback.a(jVar.f22852a, fVarNewResponseInstance);
        }
    }

    public f newResponseInstance() {
        Class<? extends f> cls = this.mResponseClass;
        if (cls == null) {
            return null;
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException | InstantiationException e10) {
            HMSLog.e(TAG, "In newResponseInstance, instancing exception." + e10.getMessage());
            return null;
        }
    }
}
