package com.freshchat.consumer.sdk.c.a;

import com.freshchat.consumer.sdk.beans.ColDef;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class b extends c {
    @Override // com.freshchat.consumer.sdk.c.a.h
    public ColDef[] cO() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ColDef("_id", "TEXT", false, 1, " PRIMARY KEY "));
        arrayList.add(new ColDef("created_m", "INTEGER", false, 1));
        arrayList.add(new ColDef(RemoteMessageConst.Notification.PRIORITY, "INTEGER", false, 1));
        arrayList.add(new ColDef("type", "INTEGER", false, 1));
        arrayList.add(new ColDef("json", "TEXT", false, 1));
        return (ColDef[]) arrayList.toArray(new ColDef[0]);
    }

    @Override // com.freshchat.consumer.sdk.c.a.h
    public String cP() {
        return "bl";
    }
}
