package com.freshchat.consumer.sdk.service.a;

import android.content.Context;
import com.freshchat.consumer.sdk.j.ab;

/* loaded from: classes3.dex */
public abstract class d implements b {
    private final ab cS = new ab(new ab.a());
    private final Context context;
    private final a ft;

    public d(Context context, a aVar) {
        this.context = context;
        this.ft = aVar;
    }

    public ab ch() {
        return this.cS;
    }

    public a dt() {
        return this.ft;
    }

    public Context getContext() {
        return this.context;
    }
}
