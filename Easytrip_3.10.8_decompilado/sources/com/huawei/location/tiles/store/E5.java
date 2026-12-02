package com.huawei.location.tiles.store;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class E5 implements Runnable {
    final /* synthetic */ dC yn;

    /* JADX INFO: Access modifiers changed from: package-private */
    public E5(dC dCVar) {
        this.yn = dCVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Thread.currentThread().setName("SDM-TileStoreManager-" + hashCode());
        dC.Vw(this.yn);
    }
}
