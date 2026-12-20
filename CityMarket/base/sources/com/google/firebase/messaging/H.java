package com.google.firebase.messaging;

import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: TopicSubscriptionClient.java */
/* JADX INFO: loaded from: classes.dex */
public class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O7.e f22255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p183l7.f f22256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FirebaseMessaging f22257c;

    public H(p183l7.f fVar, FirebaseMessaging firebaseMessaging, O7.e eVar) {
        this.f22255a = eVar;
        this.f22256b = fVar;
        this.f22257c = firebaseMessaging;
    }

    public static <T> T a(Task<T> task) throws IOException {
        try {
            return (T) W5.m.b(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException e10) {
            e = e10;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e11);
        } catch (TimeoutException e12) {
            e = e12;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x00f7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.H.b(java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
