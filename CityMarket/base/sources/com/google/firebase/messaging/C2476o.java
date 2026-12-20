package com.google.firebase.messaging;

import W5.InterfaceC1238c;
import W5.InterfaceC1245j;
import W5.m;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p211n5.C3117e;
import p211n5.InterfaceC3114b;

/* JADX INFO: renamed from: com.google.firebase.messaging.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GmsRegistrationClient.java */
/* JADX INFO: loaded from: classes.dex */
public class C2476o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC3114b f22350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p183l7.f f22351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O7.e f22352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f22353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f22354e;

    public C2476o(@NonNull Context context, @NonNull p183l7.f fVar, @NonNull O7.e eVar, @NonNull p pVar, @NonNull s sVar) {
        this(fVar, eVar, pVar, new G5.j(context), sVar);
    }

    public C2476o(@NonNull p183l7.f fVar, @NonNull O7.e eVar, @NonNull p pVar, @NonNull InterfaceC3114b interfaceC3114b, @NonNull s sVar) {
        this.f22350a = interfaceC3114b;
        this.f22351b = fVar;
        this.f22352c = eVar;
        this.f22353d = pVar;
        this.f22354e = sVar;
    }

    public static Exception a(Task task) {
        return task.getException() != null ? task.getException() : new ExecutionException(new RuntimeException("Unexpected Error"));
    }

    public final boolean b() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        p183l7.f fVar = this.f22351b;
        fVar.a();
        Context context = fVar.f33069a;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (bundle = (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)).metaData) == null || !bundle.containsKey("firebase_messaging_installation_id_enabled")) {
                return false;
            }
            return applicationInfo.metaData.getBoolean("firebase_messaging_installation_id_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    @NonNull
    public final Task<String> c() {
        Task taskD;
        int i10;
        boolean zB = b();
        if (zB && this.f22354e.c() >= 261200000) {
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new p386y5.b("Firebase-Messaging-Network-Io"));
            return this.f22352c.a().h(executorServiceNewSingleThreadExecutor, new W7.e(5, this, executorServiceNewSingleThreadExecutor)).h(executorServiceNewSingleThreadExecutor, new D.e(7, this, executorServiceNewSingleThreadExecutor));
        }
        p pVar = this.f22353d;
        String strB = s.b(pVar.f22355a);
        final Bundle bundle = new Bundle();
        try {
            pVar.a(bundle, strB, zB);
            final C3117e c3117e = pVar.f22357c;
            p211n5.H h10 = c3117e.f33632c;
            int iB = h10.b();
            p211n5.l lVar = C3117e.f33628j;
            if (iB < 12000000) {
                taskD = h10.a() != 0 ? c3117e.b(bundle).h(lVar, new InterfaceC1238c() { // from class: n5.K
                    @Override // W5.InterfaceC1238c
                    public final Object then(Task task) {
                        Bundle bundle2;
                        C3117e c3117e2 = c3117e;
                        c3117e2.getClass();
                        return (task.isSuccessful() && (bundle2 = (Bundle) task.getResult()) != null && bundle2.containsKey("google.messenger")) ? c3117e2.b(bundle).m(C3117e.f33628j, new InterfaceC1245j() { // from class: n5.j
                            @Override // W5.InterfaceC1245j
                            public final Task then(Object obj) {
                                Bundle bundle3 = (Bundle) obj;
                                int i11 = C3117e.f33626h;
                                return (bundle3 == null || !bundle3.containsKey("google.messenger")) ? m.e(bundle3) : m.e(null);
                            }
                        }) : task;
                    }
                }) : W5.m.d(new IOException("MISSING_INSTANCEID_SERVICE"));
            } else {
                p211n5.G gA = p211n5.G.a(c3117e.f33631b);
                synchronized (gA) {
                    i10 = gA.f33609d;
                    gA.f33609d = i10 + 1;
                }
                taskD = gA.b(new p211n5.F(i10, 1, bundle)).g(lVar, new InterfaceC1238c() { // from class: n5.k
                    @Override // W5.InterfaceC1238c
                    public final /* synthetic */ Object then(Task task) throws IOException {
                        if (task.isSuccessful()) {
                            return (Bundle) task.getResult();
                        }
                        if (Log.isLoggable("Rpc", 3)) {
                            Log.d("Rpc", "Error making request: ".concat(String.valueOf(task.getException())));
                        }
                        throw new IOException("SERVICE_NOT_AVAILABLE", task.getException());
                    }
                });
            }
        } catch (InterruptedException | ExecutionException e10) {
            taskD = W5.m.d(e10);
        }
        return taskD.g(new androidx.profileinstaller.e(), new B.r(pVar, 18));
    }
}
