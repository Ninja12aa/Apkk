package com.bumptech.glide.manager;

import a1.k;
import com.bumptech.glide.request.Request;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private final Set f6685a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b, reason: collision with root package name */
    private final Set f6686b = new HashSet();

    /* renamed from: c, reason: collision with root package name */
    private boolean f6687c;

    public boolean a(Request request) {
        boolean z6 = true;
        if (request == null) {
            return true;
        }
        boolean remove = this.f6685a.remove(request);
        if (!this.f6686b.remove(request) && !remove) {
            z6 = false;
        }
        if (z6) {
            request.clear();
        }
        return z6;
    }

    public void b() {
        Iterator it = k.j(this.f6685a).iterator();
        while (it.hasNext()) {
            a((Request) it.next());
        }
        this.f6686b.clear();
    }

    public void c() {
        this.f6687c = true;
        for (Request request : k.j(this.f6685a)) {
            if (request.isRunning() || request.j()) {
                request.clear();
                this.f6686b.add(request);
            }
        }
    }

    public void d() {
        this.f6687c = true;
        for (Request request : k.j(this.f6685a)) {
            if (request.isRunning()) {
                request.e();
                this.f6686b.add(request);
            }
        }
    }

    public void e() {
        for (Request request : k.j(this.f6685a)) {
            if (!request.j() && !request.g()) {
                request.clear();
                if (!this.f6687c) {
                    request.i();
                } else {
                    this.f6686b.add(request);
                }
            }
        }
    }

    public void f() {
        this.f6687c = false;
        for (Request request : k.j(this.f6685a)) {
            if (!request.j() && !request.isRunning()) {
                request.i();
            }
        }
        this.f6686b.clear();
    }

    public void g(Request request) {
        this.f6685a.add(request);
        if (!this.f6687c) {
            request.i();
        } else {
            request.clear();
            this.f6686b.add(request);
        }
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f6685a.size() + ", isPaused=" + this.f6687c + "}";
    }
}
