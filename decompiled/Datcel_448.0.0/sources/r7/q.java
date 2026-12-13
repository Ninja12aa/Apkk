package r7;

import o4.AbstractC1032b;
import q.C1124m;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: b, reason: collision with root package name */
    public static final C1124m f15802b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ q[] f15803c;

    /* renamed from: a, reason: collision with root package name */
    public final int f15804a;

    static {
        q[] qVarArr = {new q("DASH", 0, 0), new q("HLS", 1, 1), new q("SS", 2, 2)};
        f15803c = qVarArr;
        AbstractC1032b.q(qVarArr);
        f15802b = new C1124m();
    }

    public q(String str, int i9, int i10) {
        this.f15804a = i10;
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) f15803c.clone();
    }
}
