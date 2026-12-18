package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f11113a;

    /* renamed from: e, reason: collision with root package name */
    private final Executor f11117e;

    /* renamed from: d, reason: collision with root package name */
    private final ArrayDeque f11116d = new ArrayDeque();

    /* renamed from: f, reason: collision with root package name */
    private boolean f11118f = false;

    /* renamed from: b, reason: collision with root package name */
    private final String f11114b = "topic_operation_queue";

    /* renamed from: c, reason: collision with root package name */
    private final String f11115c = ",";

    private u0(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.f11113a = sharedPreferences;
        this.f11117e = executor;
    }

    private boolean c(boolean z6) {
        if (z6 && !this.f11118f) {
            j();
            return true;
        }
        return z6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static u0 d(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        u0 u0Var = new u0(sharedPreferences, "topic_operation_queue", ",", executor);
        u0Var.e();
        return u0Var;
    }

    private void e() {
        synchronized (this.f11116d) {
            try {
                this.f11116d.clear();
                String string = this.f11113a.getString(this.f11114b, "");
                if (!TextUtils.isEmpty(string) && string.contains(this.f11115c)) {
                    String[] split = string.split(this.f11115c, -1);
                    if (split.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : split) {
                        if (!TextUtils.isEmpty(str)) {
                            this.f11116d.add(str);
                        }
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        synchronized (this.f11116d) {
            this.f11113a.edit().putString(this.f11114b, h()).commit();
        }
    }

    private void j() {
        this.f11117e.execute(new Runnable() { // from class: com.google.firebase.messaging.t0
            @Override // java.lang.Runnable
            public final void run() {
                u0.this.i();
            }
        });
    }

    public boolean b(String str) {
        boolean add;
        if (!TextUtils.isEmpty(str) && !str.contains(this.f11115c)) {
            synchronized (this.f11116d) {
                add = this.f11116d.add(str);
                c(add);
            }
            return add;
        }
        return false;
    }

    public String f() {
        String str;
        synchronized (this.f11116d) {
            str = (String) this.f11116d.peek();
        }
        return str;
    }

    public boolean g(Object obj) {
        boolean remove;
        synchronized (this.f11116d) {
            remove = this.f11116d.remove(obj);
            c(remove);
        }
        return remove;
    }

    public String h() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.f11116d.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(this.f11115c);
        }
        return sb.toString();
    }
}
