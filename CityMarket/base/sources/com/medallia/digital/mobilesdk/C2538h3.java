package com.medallia.digital.mobilesdk;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.h3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2538h3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f24807d = 10;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f24808e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f24809f = 5000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f24810g = 3600000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f24811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f24812b = 3600000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ExecutorService f24813c = b();

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.h3$a */
    public interface a {
        void a(C2502b3 c2502b3);

        void a(C2514d3 c2514d3);
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.h3$b */
    public enum b {
        String,
        BYTES
    }

    public C2538h3(int i10) {
        this.f24811a = i10;
    }

    private void a(b bVar, E.c cVar, String str, HashMap<String, String> map, HashMap<String, String> map2, JSONObject jSONObject, int i10, a aVar) {
        new C2508c3(this.f24813c, bVar, cVar, a(str, map2), map, jSONObject, i10, this.f24811a, aVar, this.f24812b);
    }

    private void a(b bVar, E.c cVar, String str, HashMap<String, String> map, HashMap<String, String> map2, JSONObject jSONObject, String str2, int i10, a aVar) {
        new C2508c3(this.f24813c, bVar, cVar, a(str, map2), map, jSONObject, str2, i10, this.f24811a, aVar, this.f24812b);
    }

    public long a() {
        return this.f24812b;
    }

    public String a(String str, HashMap<String, String> map) {
        if (str == null) {
            return "";
        }
        StringBuilder sbN = android.support.v4.media.session.c.n(str);
        if (map != null && !map.isEmpty()) {
            sbN.append("?");
            int i10 = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    sbN.append(entry.getKey());
                    sbN.append(ContainerUtils.KEY_VALUE_DELIMITER);
                    sbN.append(entry.getValue());
                    if (i10 < map.size() - 1) {
                        sbN.append(ContainerUtils.FIELD_DELIMITER);
                    }
                }
                i10++;
            }
        }
        return sbN.toString();
    }

    public void a(int i10, long j10) {
        if (i10 > 1000) {
            this.f24811a = i10;
        }
        this.f24812b = j10;
    }

    public void a(String str, String str2, HashMap<String, String> map, HashMap<String, String> map2, JSONObject jSONObject, int i10, a aVar) {
        String lowerCase = str.toLowerCase();
        lowerCase.getClass();
        switch (lowerCase) {
            case "delete":
                a(str2, map, map2, jSONObject, i10, aVar);
                break;
            case "get":
                a(str2, map, map2, i10, aVar);
                break;
            case "put":
                c(str2, map, map2, jSONObject, i10, aVar);
                break;
            case "post":
                b(str2, map, map2, jSONObject, i10, aVar);
                break;
            default:
                J1.c("Request type is undefined: ".concat(str));
                break;
        }
    }

    public void a(String str, HashMap<String, String> map, int i10, a aVar) {
        a(b.BYTES, E.c.GET, str, map, null, null, i10, aVar);
    }

    public void a(String str, HashMap<String, String> map, HashMap<String, String> map2, int i10, a aVar) {
        a(b.String, E.c.GET, str, map2, map, null, i10, aVar);
    }

    public void a(String str, HashMap<String, String> map, HashMap<String, String> map2, JSONObject jSONObject, int i10, a aVar) {
        a(b.String, E.c.DELETE, str, map2, map, jSONObject, i10, aVar);
    }

    public void a(String str, HashMap<String, String> map, HashMap<String, String> map2, JSONObject jSONObject, String str2, int i10, a aVar) {
        a(b.String, E.c.PUT, str, map2, map, jSONObject, str2, i10, aVar);
    }

    public ExecutorService b() {
        return Executors.newFixedThreadPool(Math.min(10, c()));
    }

    public void b(String str, HashMap<String, String> map, HashMap<String, String> map2, JSONObject jSONObject, int i10, a aVar) {
        a(b.String, E.c.POST, str, map2, map, jSONObject, i10, aVar);
    }

    public int c() {
        return Math.max(2, Runtime.getRuntime().availableProcessors());
    }

    public void c(String str, HashMap<String, String> map, HashMap<String, String> map2, JSONObject jSONObject, int i10, a aVar) {
        a(b.String, E.c.PUT, str, map2, map, jSONObject, i10, aVar);
    }

    public int d() {
        return this.f24811a;
    }
}
