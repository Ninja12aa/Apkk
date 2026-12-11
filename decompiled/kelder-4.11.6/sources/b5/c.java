package b5;

import X2.E2;
import java.util.concurrent.TimeUnit;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: T, reason: collision with root package name */
    public static final c f6391T;

    /* renamed from: U, reason: collision with root package name */
    public static final c f6392U;

    /* renamed from: V, reason: collision with root package name */
    public static final c f6393V;

    /* renamed from: W, reason: collision with root package name */
    public static final c f6394W;

    /* renamed from: X, reason: collision with root package name */
    public static final c f6395X;

    /* renamed from: Y, reason: collision with root package name */
    public static final c f6396Y;

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ c[] f6397Z;

    /* renamed from: S, reason: collision with root package name */
    public final TimeUnit f6398S;

    static {
        c cVar = new c("NANOSECONDS", 0, TimeUnit.NANOSECONDS);
        f6391T = cVar;
        c cVar2 = new c("MICROSECONDS", 1, TimeUnit.MICROSECONDS);
        c cVar3 = new c("MILLISECONDS", 2, TimeUnit.MILLISECONDS);
        f6392U = cVar3;
        c cVar4 = new c("SECONDS", 3, TimeUnit.SECONDS);
        f6393V = cVar4;
        c cVar5 = new c("MINUTES", 4, TimeUnit.MINUTES);
        f6394W = cVar5;
        c cVar6 = new c("HOURS", 5, TimeUnit.HOURS);
        f6395X = cVar6;
        c cVar7 = new c("DAYS", 6, TimeUnit.DAYS);
        f6396Y = cVar7;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7};
        f6397Z = cVarArr;
        E2.a(cVarArr);
    }

    public c(String str, int i5, TimeUnit timeUnit) {
        this.f6398S = timeUnit;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f6397Z.clone();
    }
}
