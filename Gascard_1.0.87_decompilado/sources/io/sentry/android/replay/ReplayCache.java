package io.sentry.android.replay;

import O2.I7;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.protocol.SentryId;
import io.sentry.rrweb.RRWebOptionsEvent;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import s5.C1682j;
import t5.AbstractC1729h;
import t5.AbstractC1735n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class ReplayCache implements Closeable {

    /* renamed from: H, reason: collision with root package name */
    public final SentryOptions f9497H;

    /* renamed from: L, reason: collision with root package name */
    public final SentryId f9498L;

    /* renamed from: M, reason: collision with root package name */
    public final AtomicBoolean f9499M;

    /* renamed from: Q, reason: collision with root package name */
    public final AutoClosableReentrantLock f9500Q;

    /* renamed from: X, reason: collision with root package name */
    public final AutoClosableReentrantLock f9501X;

    /* renamed from: Y, reason: collision with root package name */
    public io.sentry.android.replay.video.d f9502Y;

    /* renamed from: Z, reason: collision with root package name */
    public final C1682j f9503Z;

    /* renamed from: a0, reason: collision with root package name */
    public final ArrayList f9504a0;

    /* renamed from: b0, reason: collision with root package name */
    public final LinkedHashMap f9505b0;

    /* renamed from: c0, reason: collision with root package name */
    public final C1682j f9506c0;

    /* JADX WARN: Type inference failed for: r2v2, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public ReplayCache(SentryOptions sentryOptions, SentryId sentryId) {
        G5.i.f(RRWebOptionsEvent.EVENT_TAG, sentryOptions);
        G5.i.f("replayId", sentryId);
        this.f9497H = sentryOptions;
        this.f9498L = sentryId;
        this.f9499M = new AtomicBoolean(false);
        this.f9500Q = new Object();
        this.f9501X = new Object();
        this.f9503Z = I7.b(new i(this, 1));
        this.f9504a0 = new ArrayList();
        this.f9505b0 = new LinkedHashMap();
        this.f9506c0 = I7.b(new i(this, 0));
    }

    public final void a(File file, long j, String str) {
        G5.i.f("screenshot", file);
        l lVar = new l(file, j, str);
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9501X;
        autoClosableReentrantLock.a();
        try {
            this.f9504a0.add(lVar);
            N2.s.a(autoClosableReentrantLock, null);
        } finally {
        }
    }

    public final void b(File file) {
        SentryOptions sentryOptions = this.f9497H;
        try {
            if (!file.delete()) {
                sentryOptions.getLogger().r(SentryLevel.ERROR, "Failed to delete replay frame: %s", file.getAbsolutePath());
            }
        } catch (Throwable th) {
            sentryOptions.getLogger().C(SentryLevel.ERROR, th, "Failed to delete replay frame: %s", file.getAbsolutePath());
        }
    }

    public final File c() {
        return (File) this.f9503Z.getValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AtomicBoolean atomicBoolean = this.f9499M;
        try {
            io.sentry.android.replay.video.d dVar = this.f9502Y;
            if (dVar != null) {
                dVar.c();
            }
            this.f9502Y = null;
            atomicBoolean.set(true);
        } catch (Throwable th) {
            atomicBoolean.set(true);
            throw th;
        }
    }

    public final void o(String str, String str2) {
        File file;
        File file2;
        C1682j c1682j = this.f9506c0;
        LinkedHashMap linkedHashMap = this.f9505b0;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9500Q;
        autoClosableReentrantLock.a();
        try {
            if (this.f9499M.get()) {
                N2.s.a(autoClosableReentrantLock, null);
                return;
            }
            File file3 = (File) c1682j.getValue();
            if ((file3 == null || !file3.exists()) && (file = (File) c1682j.getValue()) != null) {
                file.createNewFile();
            }
            if (linkedHashMap.isEmpty() && (file2 = (File) c1682j.getValue()) != null) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2), O5.a.f3301a), 8192);
                try {
                    Iterator it = new N5.a(new C5.d(0, bufferedReader)).iterator();
                    while (it.hasNext()) {
                        List q6 = O5.h.q((String) it.next(), new String[]{"="}, 2, 2);
                        linkedHashMap.put((String) q6.get(0), (String) q6.get(1));
                    }
                    bufferedReader.close();
                } finally {
                }
            }
            if (str2 == null) {
                linkedHashMap.remove(str);
            } else {
                linkedHashMap.put(str, str2);
            }
            File file4 = (File) c1682j.getValue();
            if (file4 != null) {
                Set entrySet = linkedHashMap.entrySet();
                G5.i.e("<get-entries>(...)", entrySet);
                String q7 = AbstractC1729h.q(entrySet, "\n", null, null, j.f9614H, 30);
                Charset charset = O5.a.f3301a;
                G5.i.f("text", q7);
                G5.i.f("charset", charset);
                FileOutputStream fileOutputStream = new FileOutputStream(file4);
                try {
                    I.f.b(fileOutputStream, q7, charset);
                    fileOutputStream.close();
                } finally {
                }
            }
            N2.s.a(autoClosableReentrantLock, null);
        } finally {
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef, java.io.Serializable] */
    public final String q(long j) {
        ?? obj = new Object();
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9501X;
        autoClosableReentrantLock.a();
        try {
            AbstractC1735n.i(this.f9504a0, new k(j, this, obj, 0));
            N2.s.a(autoClosableReentrantLock, null);
            return (String) obj.f11428H;
        } finally {
        }
    }
}
