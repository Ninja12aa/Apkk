package com.google.common.util.concurrent;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ExecutionSequencer.java */
/* JADX INFO: loaded from: classes.dex */
public class n implements i<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Callable f21076a;

    public n(ExecutionSequencer executionSequencer, Callable callable) {
        this.f21076a = callable;
    }

    @Override // com.google.common.util.concurrent.i
    public final ListenableFuture<Object> call() {
        return t.c(this.f21076a.call());
    }

    public final String toString() {
        return this.f21076a.toString();
    }
}
