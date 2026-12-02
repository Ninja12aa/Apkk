package com.freshchat.consumer.sdk.service.e;

/* loaded from: classes3.dex */
public class b implements j {
    private a gd = a.LAID_BACK;

    /* loaded from: classes3.dex */
    public enum a {
        IMMEDIATE,
        NORMAL,
        LAID_BACK
    }

    public void b(a aVar) {
        this.gd = aVar;
    }

    public a dC() {
        return this.gd;
    }
}
