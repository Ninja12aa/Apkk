package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class t0 {

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f11102a;

    /* renamed from: e, reason: collision with root package name */
    private final Executor f11106e;

    /* renamed from: d, reason: collision with root package name */
    private final ArrayDeque f11105d = new ArrayDeque();

    /* renamed from: f, reason: collision with root package name */
    private boolean f11107f = false;

    /* renamed from: b, reason: collision with root package name */
    private final String f11103b = "topic_operation_queue";

    /* renamed from: c, reason: collision with root package name */
    private final String f11104c = ",";

    private t0(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.f11102a = sharedPreferences;
        this.f11106e = executor;
    }

    private boolean b(boolean z6) {
        if (z6 && !this.f11107f) {
            i();
            return true;
        }
        return z6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t0 c(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        t0 t0Var = new t0(sharedPreferences, "topic_operation_queue", ",", executor);
        t0Var.d();
        return t0Var;
    }

    private void d() {
        synchronized (this.f11105d) {
            try {
                this.f11105d.clear();
                String string = this.f11102a.getString(this.f11103b, "");
                if (!TextUtils.isEmpty(string) && string.contains(this.f11104c)) {
                    String[] split = string.split(this.f11104c, -1);
                    if (split.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : split) {
                        if (!TextUtils.isEmpty(str)) {
                            this.f11105d.add(str);
                        }
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        synchronized (this.f11105d) {
            this.f11102a.edit().putString(this.f11103b, g()).commit();
        }
    }

    private void i() {
        this.f11106e.execute(new Runnable() { // from class: com.google.firebase.messaging.s0
            @Override // java.lang.Runnable
            public final void run() {
                t0.this.h();
            }
        });
    }

    public String e() {
        String str;
        synchronized (this.f11105d) {
            str = (String) this.f11105d.peek();
        }
        return str;
    }

    public boolean f(Object obj) {
        boolean remove;
        synchronized (this.f11105d) {
            remove = this.f11105d.remove(obj);
            b(remove);
        }
        return remove;
    }

    public String g() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.f11105d.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(this.f11104c);
        }
        return sb.toString();
    }
}
