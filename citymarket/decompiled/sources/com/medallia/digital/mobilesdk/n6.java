package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.e0;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class n6 {

    /* renamed from: d, reason: collision with root package name */
    private static final int f23962d = 10;

    /* renamed from: e, reason: collision with root package name */
    private static final int f23963e = 2;

    /* renamed from: f, reason: collision with root package name */
    private static final int f23964f = 5000;

    /* renamed from: g, reason: collision with root package name */
    private static final long f23965g = 3600000;

    /* renamed from: a, reason: collision with root package name */
    private int f23966a;

    /* renamed from: b, reason: collision with root package name */
    private long f23967b = 3600000;

    /* renamed from: c, reason: collision with root package name */
    private final ExecutorService f23968c = b();

    protected interface a {
        void a(h6 h6Var);

        void a(j6 j6Var);
    }

    protected enum b {
        String,
        BYTES
    }

    protected n6(int i10) {
        this.f23966a = i10;
    }

    long a() {
        return this.f23967b;
    }

    ExecutorService b() {
        return Executors.newFixedThreadPool(Math.min(10, Math.max(2, Runtime.getRuntime().availableProcessors())));
    }

    int c() {
        return this.f23966a;
    }

    String a(String str, HashMap<String, String> hashMap) {
        if (str == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        if (hashMap != null && !hashMap.isEmpty()) {
            sb2.append("?");
            int i10 = 0;
            for (Map.Entry<String, String> entry : hashMap.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    sb2.append(entry.getKey());
                    sb2.append("=");
                    sb2.append(entry.getValue());
                    if (i10 < hashMap.size() - 1) {
                        sb2.append("&");
                    }
                }
                i10++;
            }
        }
        return sb2.toString();
    }

    protected void b(String str, HashMap<String, String> hashMap, HashMap<String, String> hashMap2, JSONObject jSONObject, int i10, a aVar) {
        a(b.String, e0.d.POST, str, hashMap2, hashMap, jSONObject, i10, aVar);
    }

    protected void c(String str, HashMap<String, String> hashMap, HashMap<String, String> hashMap2, JSONObject jSONObject, int i10, a aVar) {
        a(b.String, e0.d.PUT, str, hashMap2, hashMap, jSONObject, i10, aVar);
    }

    protected void a(int i10, long j10) {
        if (i10 > 1000) {
            this.f23966a = i10;
        }
        this.f23967b = j10;
    }

    private void a(b bVar, e0.d dVar, String str, HashMap<String, String> hashMap, HashMap<String, String> hashMap2, JSONObject jSONObject, int i10, a aVar) {
        new i6(this.f23968c, bVar, dVar, a(str, hashMap2), hashMap, jSONObject, i10, this.f23966a, aVar, this.f23967b);
    }

    private void a(b bVar, e0.d dVar, String str, HashMap<String, String> hashMap, HashMap<String, String> hashMap2, JSONObject jSONObject, String str2, int i10, a aVar) {
        new i6(this.f23968c, bVar, dVar, a(str, hashMap2), hashMap, jSONObject, str2, i10, this.f23966a, aVar, this.f23967b);
    }

    void a(String str, String str2, HashMap<String, String> hashMap, HashMap<String, String> hashMap2, JSONObject jSONObject, int i10, a aVar) {
        String lowerCase = str.toLowerCase();
        lowerCase.hashCode();
        switch (lowerCase) {
            case "delete":
                a(str2, hashMap, hashMap2, jSONObject, i10, aVar);
                break;
            case "get":
                a(str2, hashMap, hashMap2, i10, aVar);
                break;
            case "put":
                c(str2, hashMap, hashMap2, jSONObject, i10, aVar);
                break;
            case "post":
                b(str2, hashMap, hashMap2, jSONObject, i10, aVar);
                break;
            default:
                z3.c("Request type is undefined: " + str);
                break;
        }
    }

    protected void a(String str, HashMap<String, String> hashMap, int i10, a aVar) {
        a(b.BYTES, e0.d.GET, str, hashMap, null, null, i10, aVar);
    }

    protected void a(String str, HashMap<String, String> hashMap, HashMap<String, String> hashMap2, int i10, a aVar) {
        a(b.String, e0.d.GET, str, hashMap2, hashMap, null, i10, aVar);
    }

    protected void a(String str, HashMap<String, String> hashMap, HashMap<String, String> hashMap2, JSONObject jSONObject, int i10, a aVar) {
        a(b.String, e0.d.DELETE, str, hashMap2, hashMap, jSONObject, i10, aVar);
    }

    protected void a(String str, HashMap<String, String> hashMap, HashMap<String, String> hashMap2, JSONObject jSONObject, String str2, int i10, a aVar) {
        a(b.String, e0.d.PUT, str, hashMap2, hashMap, jSONObject, str2, i10, aVar);
    }
}
