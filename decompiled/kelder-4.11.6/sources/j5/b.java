package j5;

import X2.E2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: S, reason: collision with root package name */
    public static final b f10364S;

    /* renamed from: T, reason: collision with root package name */
    public static final b f10365T;

    /* renamed from: U, reason: collision with root package name */
    public static final b f10366U;

    /* renamed from: V, reason: collision with root package name */
    public static final b f10367V;

    /* renamed from: W, reason: collision with root package name */
    public static final b f10368W;

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ b[] f10369X;

    static {
        b bVar = new b("CPU_ACQUIRED", 0);
        f10364S = bVar;
        b bVar2 = new b("BLOCKING", 1);
        f10365T = bVar2;
        b bVar3 = new b("PARKING", 2);
        f10366U = bVar3;
        b bVar4 = new b("DORMANT", 3);
        f10367V = bVar4;
        b bVar5 = new b("TERMINATED", 4);
        f10368W = bVar5;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5};
        f10369X = bVarArr;
        E2.a(bVarArr);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f10369X.clone();
    }
}
