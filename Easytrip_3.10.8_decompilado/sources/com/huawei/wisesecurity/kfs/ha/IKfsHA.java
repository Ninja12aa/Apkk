package com.huawei.wisesecurity.kfs.ha;

import android.content.Context;
import com.huawei.wisesecurity.kfs.ha.message.ReportMsgBuilder;

/* loaded from: classes5.dex */
public interface IKfsHA {
    void onEvent(Context context, ReportMsgBuilder reportMsgBuilder);
}
