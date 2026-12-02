package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.time.Clock;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class c extends f {

    /* renamed from: a, reason: collision with root package name */
    private final Context f6769a;

    /* renamed from: b, reason: collision with root package name */
    private final Clock f6770b;

    /* renamed from: c, reason: collision with root package name */
    private final Clock f6771c;

    /* renamed from: d, reason: collision with root package name */
    private final String f6772d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Context context, Clock clock, Clock clock2, String str) {
        if (context != null) {
            this.f6769a = context;
            if (clock != null) {
                this.f6770b = clock;
                if (clock2 != null) {
                    this.f6771c = clock2;
                    if (str != null) {
                        this.f6772d = str;
                        return;
                    }
                    throw new NullPointerException("Null backendName");
                }
                throw new NullPointerException("Null monotonicClock");
            }
            throw new NullPointerException("Null wallClock");
        }
        throw new NullPointerException("Null applicationContext");
    }

    @Override // com.google.android.datatransport.runtime.backends.f
    public Context b() {
        return this.f6769a;
    }

    @Override // com.google.android.datatransport.runtime.backends.f
    public String c() {
        return this.f6772d;
    }

    @Override // com.google.android.datatransport.runtime.backends.f
    public Clock d() {
        return this.f6771c;
    }

    @Override // com.google.android.datatransport.runtime.backends.f
    public Clock e() {
        return this.f6770b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f6769a.equals(fVar.b()) && this.f6770b.equals(fVar.e()) && this.f6771c.equals(fVar.d()) && this.f6772d.equals(fVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f6769a.hashCode() ^ 1000003) * 1000003) ^ this.f6770b.hashCode()) * 1000003) ^ this.f6771c.hashCode()) * 1000003) ^ this.f6772d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f6769a + ", wallClock=" + this.f6770b + ", monotonicClock=" + this.f6771c + ", backendName=" + this.f6772d + "}";
    }
}
