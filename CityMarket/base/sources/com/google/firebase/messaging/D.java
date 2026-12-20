package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SharedPreferencesQueue.java */
/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f22215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque<String> f22218d = new ArrayDeque<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f22219e;

    private D(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.f22215a = sharedPreferences;
        this.f22216b = str;
        this.f22217c = str2;
        this.f22219e = executor;
    }

    public static D a(SharedPreferences sharedPreferences, Executor executor) {
        D d10 = new D(sharedPreferences, "topic_operation_queue", ",", executor);
        synchronized (d10.f22218d) {
            try {
                d10.f22218d.clear();
                String string = d10.f22215a.getString(d10.f22216b, "");
                if (!TextUtils.isEmpty(string) && string.contains(d10.f22217c)) {
                    String[] strArrSplit = string.split(d10.f22217c, -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            d10.f22218d.add(str);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return d10;
    }
}
