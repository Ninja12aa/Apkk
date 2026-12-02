package com.google.firebase.crashlytics.internal.common;

import j$.util.DesugarCollections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    private final Map f10528a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final int f10529b;

    /* renamed from: c, reason: collision with root package name */
    private final int f10530c;

    public v(int i6, int i7) {
        this.f10529b = i6;
        this.f10530c = i7;
    }

    private String c(String str) {
        if (str != null) {
            return b(str);
        }
        throw new IllegalArgumentException("Custom attribute key must not be null.");
    }

    public synchronized Map a() {
        return DesugarCollections.unmodifiableMap(new HashMap(this.f10528a));
    }

    public String b(String str) {
        if (str != null) {
            String trim = str.trim();
            int length = trim.length();
            int i6 = this.f10530c;
            if (length > i6) {
                return trim.substring(0, i6);
            }
            return trim;
        }
        return str;
    }

    public synchronized void d(Map map) {
        String b7;
        try {
            int i6 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String c7 = c((String) entry.getKey());
                if (this.f10528a.size() >= this.f10529b && !this.f10528a.containsKey(c7)) {
                    i6++;
                }
                String str = (String) entry.getValue();
                Map map2 = this.f10528a;
                if (str == null) {
                    b7 = "";
                } else {
                    b7 = b(str);
                }
                map2.put(c7, b7);
            }
            if (i6 > 0) {
                n3.e.f().k("Ignored " + i6 + " entries when adding custom keys. Maximum allowable: " + this.f10529b);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
