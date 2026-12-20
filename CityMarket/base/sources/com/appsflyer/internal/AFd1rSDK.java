package com.appsflyer.internal;

import androidx.datastore.preferences.protobuf.C1443e;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Pair;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Charsets;
import p174kotlin.text.MatchGroup;
import p174kotlin.text.MatcherMatchResult;
import p174kotlin.text.Regex;
import p174kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1rSDK {
    @NotNull
    public static final String AFAdRevenueData(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return "[Exception Manager]: " + str;
    }

    public static final String AFAdRevenueData(String str, String str2) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str2);
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "");
        String strL = "";
        for (byte b10 : bArrDigest) {
            strL = androidx.camera.camera2.pipe.internal.j.l(strL, C1443e.m(1, "%02x", "", new Object[]{Byte.valueOf(b10)}));
        }
        return strL;
    }

    @Nullable
    public static final Pair<Integer, Integer> getCurrencyIso4217Code(@NotNull String str) {
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(str, "");
        MatcherMatchResult matcherMatchResultB = new Regex("^(\\d+).(\\+)$|^(\\d+).(\\d+).(\\+)$").b(str);
        if (matcherMatchResultB != null) {
            MatcherMatchResult.b bVar = matcherMatchResultB.f32961c;
            MatchGroup matchGroupC = bVar.c(1);
            Integer intOrNull = (matchGroupC == null || (str4 = matchGroupC.f32937a) == null) ? null : StringsKt.toIntOrNull(str4);
            MatchGroup matchGroupC2 = bVar.c(3);
            Integer intOrNull2 = (matchGroupC2 == null || (str3 = matchGroupC2.f32937a) == null) ? null : StringsKt.toIntOrNull(str3);
            MatchGroup matchGroupC3 = bVar.c(4);
            Integer intOrNull3 = (matchGroupC3 == null || (str2 = matchGroupC3.f32937a) == null) ? null : StringsKt.toIntOrNull(str2);
            if (intOrNull != null) {
                return new Pair<>(Integer.valueOf(intOrNull.intValue() * 1000000), Integer.valueOf(((intOrNull.intValue() + 1) * 1000000) - 1));
            }
            if (intOrNull2 != null && intOrNull3 != null) {
                return new Pair<>(Integer.valueOf((intOrNull3.intValue() * 1000) + (intOrNull2.intValue() * 1000000)), Integer.valueOf((((intOrNull3.intValue() + 1) * 1000) + (intOrNull2.intValue() * 1000000)) - 1));
            }
        }
        return null;
    }

    @Nullable
    public static final Pair<Integer, Integer> getMonetizationNetwork(@NotNull String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Intrinsics.checkNotNullParameter(str, "");
        MatcherMatchResult matcherMatchResultB = new Regex("(\\d+).(\\d+).(\\d+)-(\\d+).(\\d+).(\\d+)").b(str);
        if (matcherMatchResultB != null) {
            MatcherMatchResult.b bVar = matcherMatchResultB.f32961c;
            MatchGroup matchGroupC = bVar.c(1);
            Integer intOrNull = (matchGroupC == null || (str7 = matchGroupC.f32937a) == null) ? null : StringsKt.toIntOrNull(str7);
            MatchGroup matchGroupC2 = bVar.c(2);
            Integer intOrNull2 = (matchGroupC2 == null || (str6 = matchGroupC2.f32937a) == null) ? null : StringsKt.toIntOrNull(str6);
            MatchGroup matchGroupC3 = bVar.c(3);
            Integer intOrNull3 = (matchGroupC3 == null || (str5 = matchGroupC3.f32937a) == null) ? null : StringsKt.toIntOrNull(str5);
            MatchGroup matchGroupC4 = bVar.c(4);
            Integer intOrNull4 = (matchGroupC4 == null || (str4 = matchGroupC4.f32937a) == null) ? null : StringsKt.toIntOrNull(str4);
            MatchGroup matchGroupC5 = bVar.c(5);
            Integer intOrNull5 = (matchGroupC5 == null || (str3 = matchGroupC5.f32937a) == null) ? null : StringsKt.toIntOrNull(str3);
            MatchGroup matchGroupC6 = bVar.c(6);
            Integer intOrNull6 = (matchGroupC6 == null || (str2 = matchGroupC6.f32937a) == null) ? null : StringsKt.toIntOrNull(str2);
            if (getRevenue(intOrNull, intOrNull2, intOrNull3, intOrNull4, intOrNull5, intOrNull6)) {
                Intrinsics.c(intOrNull);
                int iIntValue = intOrNull.intValue() * 1000000;
                Intrinsics.c(intOrNull2);
                int iIntValue2 = (intOrNull2.intValue() * 1000) + iIntValue;
                Intrinsics.c(intOrNull3);
                Integer numValueOf = Integer.valueOf(intOrNull3.intValue() + iIntValue2);
                Intrinsics.c(intOrNull4);
                int iIntValue3 = intOrNull4.intValue() * 1000000;
                Intrinsics.c(intOrNull5);
                int iIntValue4 = (intOrNull5.intValue() * 1000) + iIntValue3;
                Intrinsics.c(intOrNull6);
                return new Pair<>(numValueOf, Integer.valueOf(intOrNull6.intValue() + iIntValue4));
            }
        }
        return null;
    }

    private static boolean getRevenue(@NotNull Object... objArr) {
        Intrinsics.checkNotNullParameter(objArr, "");
        return !C2978n.q(objArr, null);
    }
}
