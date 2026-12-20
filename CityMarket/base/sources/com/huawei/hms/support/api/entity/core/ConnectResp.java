package com.huawei.hms.support.api.entity.core;

import com.huawei.hms.core.aidl.f;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p373x8.a;

/* JADX INFO: loaded from: classes3.dex */
public class ConnectResp implements f {

    @a
    public List<Integer> protocolVersion = Arrays.asList(1, 2);

    @a
    public String sessionId;

    public String toString() {
        StringBuilder sb2 = new StringBuilder("protocol version:");
        Iterator<Integer> it = this.protocolVersion.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append(',');
        }
        return sb2.toString();
    }
}
