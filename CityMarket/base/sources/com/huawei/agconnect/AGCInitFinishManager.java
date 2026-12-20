package com.huawei.agconnect;

import com.huawei.agconnect.core.impl.AGCInitFinishManagerImpl;

/* JADX INFO: loaded from: classes.dex */
public abstract class AGCInitFinishManager {

    public interface AGCInitFinishCallback {
        void a();
    }

    static {
        new AGCInitFinishManagerImpl();
    }
}
