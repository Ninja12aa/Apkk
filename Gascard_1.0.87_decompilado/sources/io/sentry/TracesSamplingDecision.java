package io.sentry;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class TracesSamplingDecision {

    /* renamed from: a, reason: collision with root package name */
    public final Boolean f8746a;

    /* renamed from: b, reason: collision with root package name */
    public final Double f8747b;

    /* renamed from: c, reason: collision with root package name */
    public final Double f8748c;

    /* renamed from: d, reason: collision with root package name */
    public final Boolean f8749d;

    /* renamed from: e, reason: collision with root package name */
    public final Double f8750e;

    public TracesSamplingDecision(Boolean bool, Double d6) {
        this(bool, d6, null, Boolean.FALSE, null);
    }

    public TracesSamplingDecision(Boolean bool, Double d6, Double d7) {
        this(bool, d6, d7, Boolean.FALSE, null);
    }

    public TracesSamplingDecision(Boolean bool, Double d6, Double d7, Boolean bool2, Double d8) {
        this.f8746a = bool;
        this.f8747b = d6;
        this.f8748c = d7;
        this.f8749d = Boolean.valueOf(bool.booleanValue() && bool2.booleanValue());
        this.f8750e = d8;
    }
}
