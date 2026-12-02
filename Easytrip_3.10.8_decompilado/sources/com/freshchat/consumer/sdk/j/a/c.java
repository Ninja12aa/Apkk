package com.freshchat.consumer.sdk.j.a;

import java.io.Writer;
import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class c implements Callable<Void> {
    final /* synthetic */ b qJ;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(b bVar) {
        this.qJ = bVar;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: jV, reason: merged with bridge method [inline-methods] */
    public Void call() throws Exception {
        Writer writer;
        boolean jT;
        synchronized (this.qJ) {
            writer = this.qJ.oo;
            if (writer == null) {
                return null;
            }
            this.qJ.trimToSize();
            jT = this.qJ.jT();
            if (jT) {
                this.qJ.jS();
                this.qJ.qF = 0;
            }
            return null;
        }
    }
}
