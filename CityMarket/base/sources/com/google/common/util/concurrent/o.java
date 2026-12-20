package com.google.common.util.concurrent;

/* JADX INFO: compiled from: FluentFuture.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class o<V> extends v<V> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f21077h = 0;

    /* JADX INFO: compiled from: FluentFuture.java */
    public static abstract class a<V> extends o<V> implements AbstractC2403b.i<V> {
        @Override // com.google.common.util.concurrent.AbstractC2403b, java.util.concurrent.Future
        public final boolean isCancelled() {
            return this.f21026a instanceof AbstractC2403b.c;
        }
    }
}
