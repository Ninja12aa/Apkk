package com.huawei.location.lite.common.chain;

/* loaded from: classes5.dex */
public interface Task {

    /* loaded from: classes5.dex */
    public interface Chain {
        TaskRequest getRequest();

        int proceed();

        Result runTask(boolean z);
    }

    void runTask(Chain chain);
}
