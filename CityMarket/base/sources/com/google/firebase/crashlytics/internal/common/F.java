package com.google.firebase.crashlytics.internal.common;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: CrashlyticsUncaughtExceptionHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class F implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f21504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.firebase.crashlytics.internal.settings.i f21505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f21506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p293s7.a f21507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f21508e = new AtomicBoolean(false);

    /* JADX INFO: compiled from: CrashlyticsUncaughtExceptionHandler.java */
    public interface a {
    }

    public F(a aVar, com.google.firebase.crashlytics.internal.settings.i iVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, p293s7.a aVar2) {
        this.f21504a = aVar;
        this.f21505b = iVar;
        this.f21506c = uncaughtExceptionHandler;
        this.f21507d = aVar2;
    }

    public final boolean a(Thread thread, Throwable th) {
        if (thread == null) {
            p293s7.f.f35828b.c("Crashlytics will not record uncaught exception; null thread", null);
            return false;
        }
        if (th == null) {
            p293s7.f.f35828b.c("Crashlytics will not record uncaught exception; null throwable", null);
            return false;
        }
        if (!this.f21507d.hasCrashDataForCurrentSession()) {
            return true;
        }
        p293s7.f.f35828b.b("Crashlytics will not record uncaught exception; native crash exists for session.", null);
        return false;
    }

    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(HashMap.java:338)
    	at java.base/java.util.HashMap.getNode(HashMap.java:576)
    	at java.base/java.util.HashMap.containsKey(HashMap.java:602)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f21506c;
        AtomicBoolean atomicBoolean = this.f21508e;
        atomicBoolean.set(true);
        try {
            try {
                if (a(thread, th)) {
                    a aVar = this.f21504a;
                    ((C2447o) aVar).f21593a.k(this.f21505b, thread, th, false);
                } else {
                    p293s7.f.f35828b.b("Uncaught exception will not be recorded by Crashlytics.", null);
                }
                if (uncaughtExceptionHandler != null) {
                    p293s7.f.f35828b.b("Completed exception processing. Invoking default exception handler.", null);
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                    atomicBoolean.set(false);
                } else {
                    p293s7.f.f35828b.b("Completed exception processing, but no default exception handler.", null);
                    System.exit(1);
                    atomicBoolean.set(false);
                }
            } catch (Exception e10) {
                p293s7.f fVar = p293s7.f.f35828b;
                fVar.c("An error occurred in the uncaught exception handler", e10);
                if (uncaughtExceptionHandler != null) {
                    fVar.b("Completed exception processing. Invoking default exception handler.", null);
                } else {
                    fVar.b("Completed exception processing, but no default exception handler.", null);
                    System.exit(1);
                }
            }
        } catch (Throwable th2) {
            if (uncaughtExceptionHandler != null) {
                p293s7.f.f35828b.b("Completed exception processing. Invoking default exception handler.", null);
                uncaughtExceptionHandler.uncaughtException(thread, th);
            } else {
                p293s7.f.f35828b.b("Completed exception processing, but no default exception handler.", null);
                System.exit(1);
            }
            atomicBoolean.set(false);
            throw th2;
        }
    }
}
