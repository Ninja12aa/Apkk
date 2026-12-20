package db;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kb.i;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final kb.i f26221d;

    /* renamed from: e, reason: collision with root package name */
    public static final kb.i f26222e;

    /* renamed from: f, reason: collision with root package name */
    public static final kb.i f26223f;

    /* renamed from: g, reason: collision with root package name */
    public static final kb.i f26224g;

    /* renamed from: h, reason: collision with root package name */
    public static final kb.i f26225h;

    /* renamed from: i, reason: collision with root package name */
    public static final kb.i f26226i;

    /* renamed from: j, reason: collision with root package name */
    public static final a f26227j = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public final int f26228a;

    /* renamed from: b, reason: collision with root package name */
    public final kb.i f26229b;

    /* renamed from: c, reason: collision with root package name */
    public final kb.i f26230c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    static {
        i.a aVar = kb.i.f30244e;
        f26221d = aVar.d(":");
        f26222e = aVar.d(":status");
        f26223f = aVar.d(":method");
        f26224g = aVar.d(":path");
        f26225h = aVar.d(":scheme");
        f26226i = aVar.d(":authority");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c(String str, String str2) {
        this(r0.d(str), r0.d(str2));
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        aa.k.f(str2, "value");
        i.a aVar = kb.i.f30244e;
    }

    public final kb.i a() {
        return this.f26229b;
    }

    public final kb.i b() {
        return this.f26230c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return aa.k.a(this.f26229b, cVar.f26229b) && aa.k.a(this.f26230c, cVar.f26230c);
    }

    public int hashCode() {
        kb.i iVar = this.f26229b;
        int hashCode = (iVar != null ? iVar.hashCode() : 0) * 31;
        kb.i iVar2 = this.f26230c;
        return hashCode + (iVar2 != null ? iVar2.hashCode() : 0);
    }

    public String toString() {
        return this.f26229b.z() + ": " + this.f26230c.z();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(kb.i iVar, String str) {
        this(iVar, kb.i.f30244e.d(str));
        aa.k.f(iVar, AppMeasurementSdk.ConditionalUserProperty.NAME);
        aa.k.f(str, "value");
    }

    public c(kb.i iVar, kb.i iVar2) {
        aa.k.f(iVar, AppMeasurementSdk.ConditionalUserProperty.NAME);
        aa.k.f(iVar2, "value");
        this.f26229b = iVar;
        this.f26230c = iVar2;
        this.f26228a = iVar.t() + 32 + iVar2.t();
    }
}
