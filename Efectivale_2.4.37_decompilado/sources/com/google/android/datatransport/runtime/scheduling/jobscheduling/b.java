package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.time.Clock;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class b extends f {

    /* renamed from: a, reason: collision with root package name */
    private final Clock f6822a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f6823b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Clock clock, Map map) {
        if (clock != null) {
            this.f6822a = clock;
            if (map != null) {
                this.f6823b = map;
                return;
            }
            throw new NullPointerException("Null values");
        }
        throw new NullPointerException("Null clock");
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.f
    Clock e() {
        return this.f6822a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f6822a.equals(fVar.e()) && this.f6823b.equals(fVar.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.f
    Map h() {
        return this.f6823b;
    }

    public int hashCode() {
        return ((this.f6822a.hashCode() ^ 1000003) * 1000003) ^ this.f6823b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f6822a + ", values=" + this.f6823b + "}";
    }
}
