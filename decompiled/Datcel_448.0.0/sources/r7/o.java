package r7;

import o4.AbstractC1032b;
import p7.C1073K;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: b, reason: collision with root package name */
    public static final C1073K f15794b;

    /* renamed from: c, reason: collision with root package name */
    public static final o f15795c;

    /* renamed from: d, reason: collision with root package name */
    public static final o f15796d;

    /* renamed from: e, reason: collision with root package name */
    public static final o f15797e;

    /* renamed from: f, reason: collision with root package name */
    public static final o f15798f;

    /* renamed from: t, reason: collision with root package name */
    public static final o f15799t;

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ o[] f15800u;

    /* renamed from: a, reason: collision with root package name */
    public final int f15801a;

    static {
        o oVar = new o("IDLE", 0, 0);
        f15795c = oVar;
        o oVar2 = new o("BUFFERING", 1, 1);
        f15796d = oVar2;
        o oVar3 = new o("READY", 2, 2);
        f15797e = oVar3;
        o oVar4 = new o("ENDED", 3, 3);
        f15798f = oVar4;
        o oVar5 = new o("UNKNOWN", 4, 4);
        f15799t = oVar5;
        o[] oVarArr = {oVar, oVar2, oVar3, oVar4, oVar5};
        f15800u = oVarArr;
        AbstractC1032b.q(oVarArr);
        f15794b = new C1073K();
    }

    public o(String str, int i9, int i10) {
        this.f15801a = i10;
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f15800u.clone();
    }
}
