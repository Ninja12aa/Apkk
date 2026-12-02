package com.google.android.gms.tasks;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    private final Object f8998a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private Queue f8999b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f9000c;

    public final void a(zzq zzqVar) {
        synchronized (this.f8998a) {
            try {
                if (this.f8999b == null) {
                    this.f8999b = new ArrayDeque();
                }
                this.f8999b.add(zzqVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(c cVar) {
        zzq zzqVar;
        synchronized (this.f8998a) {
            if (this.f8999b != null && !this.f9000c) {
                this.f9000c = true;
                while (true) {
                    synchronized (this.f8998a) {
                        try {
                            zzqVar = (zzq) this.f8999b.poll();
                            if (zzqVar == null) {
                                this.f9000c = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    zzqVar.a(cVar);
                }
            }
        }
    }
}
