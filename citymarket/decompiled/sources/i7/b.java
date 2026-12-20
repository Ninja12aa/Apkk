package i7;

import aa.k;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final String f29326a;

    /* renamed from: b, reason: collision with root package name */
    private final d f29327b;

    /* renamed from: c, reason: collision with root package name */
    private float f29328c;

    /* renamed from: d, reason: collision with root package name */
    private long f29329d;

    public b(String str, d dVar, float f10, long j10) {
        k.f(str, "outcomeId");
        this.f29326a = str;
        this.f29327b = dVar;
        this.f29328c = f10;
        this.f29329d = j10;
    }

    public final String a() {
        return this.f29326a;
    }

    public final d b() {
        return this.f29327b;
    }

    public final long c() {
        return this.f29329d;
    }

    public final float d() {
        return this.f29328c;
    }

    public final boolean e() {
        d dVar = this.f29327b;
        return dVar == null || (dVar.a() == null && this.f29327b.b() == null);
    }

    public final void f(long j10) {
        this.f29329d = j10;
    }

    public final JSONObject g() {
        JSONObject put = new JSONObject().put("id", this.f29326a);
        d dVar = this.f29327b;
        if (dVar != null) {
            put.put("sources", dVar.e());
        }
        float f10 = this.f29328c;
        if (f10 > 0) {
            put.put("weight", Float.valueOf(f10));
        }
        long j10 = this.f29329d;
        if (j10 > 0) {
            put.put("timestamp", j10);
        }
        k.e(put, "json");
        return put;
    }

    public String toString() {
        return "OSOutcomeEventParams{outcomeId='" + this.f29326a + "', outcomeSource=" + this.f29327b + ", weight=" + this.f29328c + ", timestamp=" + this.f29329d + '}';
    }
}
