package com.dexterous.flutterlocalnotifications;

import org.apache.tika.metadata.OfficeOpenXMLExtended;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f9893a;

    /* renamed from: b, reason: collision with root package name */
    public static final e f9894b;

    /* renamed from: c, reason: collision with root package name */
    public static final e f9895c;

    /* renamed from: d, reason: collision with root package name */
    public static final e f9896d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ e[] f9897e;

    static {
        e eVar = new e(OfficeOpenXMLExtended.SECURITY_NONE, 0);
        f9893a = eVar;
        e eVar2 = new e("RequestingNotificationPermission", 1);
        f9894b = eVar2;
        e eVar3 = new e("RequestingExactAlarmsPermission", 2);
        f9895c = eVar3;
        e eVar4 = new e("RequestingFullScreenIntentPermission", 3);
        f9896d = eVar4;
        f9897e = new e[]{eVar, eVar2, eVar3, eVar4};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f9897e.clone();
    }
}
