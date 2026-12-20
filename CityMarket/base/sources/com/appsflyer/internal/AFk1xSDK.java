package com.appsflyer.internal;

import androidx.datastore.preferences.protobuf.C1443e;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Charsets;
import p174kotlin.text.MatchGroup;
import p174kotlin.text.MatcherMatchResult;
import p174kotlin.text.Regex;
import p174kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class AFk1xSDK {
    public static final int getMediationNetwork(@NotNull String str) {
        String str2;
        Integer intOrNull;
        String str3;
        Integer intOrNull2;
        String str4;
        Integer intOrNull3;
        Intrinsics.checkNotNullParameter(str, "");
        MatcherMatchResult matcherMatchResultB = new Regex("(\\d+).(\\d+).(\\d+).*").b(str);
        if (matcherMatchResultB == null) {
            return -1;
        }
        MatcherMatchResult.b bVar = matcherMatchResultB.f32961c;
        MatchGroup matchGroupC = bVar.c(1);
        int iIntValue = 0;
        int iIntValue2 = ((matchGroupC == null || (str4 = matchGroupC.f32937a) == null || (intOrNull3 = StringsKt.toIntOrNull(str4)) == null) ? 0 : intOrNull3.intValue()) * 1000000;
        MatchGroup matchGroupC2 = bVar.c(2);
        int iIntValue3 = (((matchGroupC2 == null || (str3 = matchGroupC2.f32937a) == null || (intOrNull2 = StringsKt.toIntOrNull(str3)) == null) ? 0 : intOrNull2.intValue()) * 1000) + iIntValue2;
        MatchGroup matchGroupC3 = bVar.c(3);
        if (matchGroupC3 != null && (str2 = matchGroupC3.f32937a) != null && (intOrNull = StringsKt.toIntOrNull(str2)) != null) {
            iIntValue = intOrNull.intValue();
        }
        return iIntValue3 + iIntValue;
    }

    public static final String getRevenue(String str, String str2) throws NoSuchAlgorithmException {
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
}
