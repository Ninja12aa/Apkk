package X7;

import o4.AbstractC1032b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f7604a;

    /* renamed from: b, reason: collision with root package name */
    public static final b f7605b;

    /* renamed from: c, reason: collision with root package name */
    public static final b f7606c;

    /* renamed from: d, reason: collision with root package name */
    public static final b f7607d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f7608e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b[] f7609f;

    static {
        b bVar = new b("CPU_ACQUIRED", 0);
        f7604a = bVar;
        b bVar2 = new b("BLOCKING", 1);
        f7605b = bVar2;
        b bVar3 = new b("PARKING", 2);
        f7606c = bVar3;
        b bVar4 = new b("DORMANT", 3);
        f7607d = bVar4;
        b bVar5 = new b("TERMINATED", 4);
        f7608e = bVar5;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5};
        f7609f = bVarArr;
        AbstractC1032b.q(bVarArr);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f7609f.clone();
    }
}
