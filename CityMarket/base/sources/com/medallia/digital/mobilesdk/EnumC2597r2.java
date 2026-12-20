package com.medallia.digital.mobilesdk;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.r2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC2597r2 {
    select,
    end,
    delete,
    replace,
    cancel,
    ok,
    permission,
    videoTimeLimitation,
    forceDelete;

    public static EnumC2597r2 a(String str) {
        EnumC2597r2 enumC2597r2 = select;
        if (enumC2597r2.name().equals(str)) {
            return enumC2597r2;
        }
        EnumC2597r2 enumC2597r3 = end;
        if (enumC2597r3.name().equals(str)) {
            return enumC2597r3;
        }
        EnumC2597r2 enumC2597r4 = delete;
        if (enumC2597r4.name().equals(str)) {
            return enumC2597r4;
        }
        EnumC2597r2 enumC2597r5 = replace;
        if (enumC2597r5.name().equals(str)) {
            return enumC2597r5;
        }
        EnumC2597r2 enumC2597r6 = cancel;
        if (enumC2597r6.name().equals(str)) {
            return enumC2597r6;
        }
        EnumC2597r2 enumC2597r7 = ok;
        if (enumC2597r7.name().equals(str)) {
            return enumC2597r7;
        }
        EnumC2597r2 enumC2597r8 = permission;
        if (enumC2597r8.name().equals(str)) {
            return enumC2597r8;
        }
        EnumC2597r2 enumC2597r9 = videoTimeLimitation;
        if (enumC2597r9.name().equals(str)) {
            return enumC2597r9;
        }
        EnumC2597r2 enumC2597r10 = forceDelete;
        if (enumC2597r10.name().equals(str)) {
            return enumC2597r10;
        }
        return null;
    }
}
