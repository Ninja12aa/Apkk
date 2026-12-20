package com.appsflyer.internal;

import com.google.android.gms.location.places.Place;

/* loaded from: classes.dex */
public class AFa1wSDK {
    private static Object AppsFlyer2dXConversionCallback = null;
    public static byte[] afWarnLog = null;
    public static byte init = 0;
    public static byte[] onAppOpenAttributionNative = null;
    public static final int onAttributionFailureNative = 0;
    private static int onConversionDataSuccess = 1;
    public static final byte[] onDeepLinkingNative = null;
    private static Object onInstallConversionDataLoadedNative;
    public static long onInstallConversionFailureNative;
    private static int onResponseNative;

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        r1 = r1 + 111;
        com.appsflyer.internal.AFa1wSDK.onConversionDataSuccess = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
    
        r0 = -(-r0);
        r4 = (r8 ^ r0) + ((r8 & r0) << 1);
        r0 = ((r4 & (-3)) << 1) + (r4 ^ (-3));
        r8 = r8;
        r9 = r9;
        r10 = r10;
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        if (r9 == null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0019, code lost:
    
        if (r9 == null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001c, code lost:
    
        r1 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String $$c(int i10, short s10, byte b10) {
        int i11;
        int i12;
        byte[] bArr;
        int i13;
        byte[] bArr2;
        int i14;
        int i15 = onConversionDataSuccess + 107;
        int i16 = i15 % 128;
        onResponseNative = i16;
        if (i15 % 2 != 0) {
            i11 = 82 / b10;
            i12 = 21059 % s10;
            bArr = onDeepLinkingNative;
            i13 = i10 + 50;
            bArr2 = new byte[i13];
        } else {
            i11 = 118 - (~(-b10));
            i12 = 987 - s10;
            bArr = onDeepLinkingNative;
            int i17 = i10 - 33;
            i13 = ((i17 & 34) << 1) + (i17 ^ 34);
            bArr2 = new byte[i13];
        }
        while (true) {
            int i18 = ((i14 | 81) << 1) - (i14 ^ 81);
            int i19 = (i18 & (-80)) + (i18 | (-80));
            bArr2[i14] = (byte) i11;
            int i20 = i12 + 113;
            int i21 = ((i20 | (-112)) << 1) - (i20 ^ (-112));
            if (i19 == i13) {
                break;
            }
            int i22 = bArr[i21];
            int i23 = onResponseNative + 11;
            onConversionDataSuccess = i23 % 128;
            int i24 = i23 % 2;
            byte[] bArr3 = bArr;
            int i25 = i13;
            int i26 = i11;
            int i27 = -(-i22);
            int i28 = (i26 ^ i27) + ((i26 & i27) << 1);
            i11 = ((i28 & (-3)) << 1) + (i28 ^ (-3));
            i13 = i25;
            bArr = bArr3;
            i12 = i21;
            i14 = i19;
        }
        String str = new String(bArr2, 0);
        int i29 = onResponseNative;
        int i30 = (i29 & 67) + (i29 | 67);
        onConversionDataSuccess = i30 % 128;
        if (i30 % 2 == 0) {
            int i31 = 31 / 0;
        }
        return str;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    static {
        /*
            Method dump skipped, instructions count: 6166
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1wSDK.<clinit>():void");
    }

    private AFa1wSDK() {
    }

    public static int AFInAppEventParameterName(int i10) {
        int i11 = onConversionDataSuccess;
        int i12 = ((i11 | 19) << 1) - (i11 ^ 19);
        onResponseNative = i12 % 128;
        int i13 = i12 % 2;
        Object obj = AppsFlyer2dXConversionCallback;
        int i14 = (i11 & 77) + (i11 | 77);
        onResponseNative = i14 % 128;
        int i15 = i14 % 2;
        int i16 = i11 + 13;
        onResponseNative = i16 % 128;
        int i17 = i16 % 2;
        try {
            Object[] objArr = {Integer.valueOf(i10)};
            byte b10 = onDeepLinkingNative[490];
            return ((Integer) Class.forName($$c(b10, (short) ((b10 ^ 325) | (b10 & 325)), r8[1]), true, (ClassLoader) onInstallConversionDataLoadedNative).getMethod($$c(r8[93], (short) 210, r8[26]), Integer.TYPE).invoke(obj, objArr)).intValue();
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static int AFKeystoreWrapper(Object obj) {
        int i10 = onConversionDataSuccess + 95;
        int i11 = i10 % 128;
        onResponseNative = i11;
        int i12 = i10 % 2;
        Object obj2 = AppsFlyer2dXConversionCallback;
        int i13 = (i11 ^ 67) + ((i11 & 67) << 1);
        onConversionDataSuccess = i13 % 128;
        int i14 = i13 % 2;
        int i15 = (i11 & 33) + (i11 | 33);
        onConversionDataSuccess = i15 % 128;
        int i16 = i15 % 2;
        try {
            Object[] objArr = {obj};
            byte b10 = onDeepLinkingNative[490];
            int intValue = ((Integer) Class.forName($$c(b10, (short) (b10 | 325), r8[1]), true, (ClassLoader) onInstallConversionDataLoadedNative).getMethod($$c(r8[29], (short) 679, r8[12]), Object.class).invoke(obj2, objArr)).intValue();
            int i17 = onConversionDataSuccess;
            int i18 = (i17 & 55) + (i17 | 55);
            onResponseNative = i18 % 128;
            int i19 = i18 % 2;
            return intValue;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    static void init$0() {
        int i10 = onConversionDataSuccess;
        int i11 = ((i10 | 31) << 1) - (i10 ^ 31);
        onResponseNative = i11 % 128;
        int i12 = i11 % 2;
        byte[] bArr = new byte[Place.TYPE_FLOOR];
        System.arraycopy("\\\u0014%\u009cú\u0018îÐ>\tÂ\u00176ô\u0003\u0002\u0010ö\u0002è(\u0005\b\u0002â$\u0001öÿ\u000fú\u0018îÐAø\u0010üÊ()ý\u0004ô\u000b\u0015\u0000\u0003ö\f\tÐ2\u0003ÿ\u0000ý\u0001\u0016ø\t\u0002ú\u0018îÐCþ\tÂ\u0017:þôà6ô\u0003\u0002\u0010\u0010ù\u0011\u0000ýþÍD\u0007¾\u00176÷\u0006ûÃ5ò\u0010\u0004ù\t\u0002ú\u0018îÐ>\tÂ\u0017:þôß4\u0003ò\u001bÓ(\u0005\b\u0002â$\u0001öÿ\u000f\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u001e(â\u001b\u000b\u0005\u0006\nÎ$\u0016Î,ø\u0015\u0003Ü&õ\u0006\u0004\u0010öÿ\u0006å2ú\u0003\u0010\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ\u0015\b\u001eÓIßô\nÜI\u0001\u0012Õ&\u0006ü\u0011Ô(\fþú\u000eô\u0001\u0012Ò!\u0005\b\u0000â(\föÿ\u0006\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u0019$\u0016Ñ&\u0006ü\u000fø\u0004ý\u0007\u0001\u0005\b\u0000\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u0017\"\u0015õâ$\u0016Î,ø\u0015\u0003Ü&õ\u0006\u0004\u0010\u0001\u0012Ò/ø\u0004á!\u0005\b\u0000â(\f\tøø\b\u0006(Ö2\u0003Ø4ò\f\tã(úø\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ\u0015\b\u001eÓLÜô\nÜ\u0003î\nì\u000bI\u0004´Iþ\u000e\u0003ù\u0002\u0005\u000b\u000b°Oü\u0004\u0011¸î\tí\u000bî\u0007ï\u000bî\u000bë\u000bú\u0018îÐAø\u0010üÊ\u0018,ø\u0015\u0003Ü&õ\u0006\u0004\u0010\u0010ù\u0011\u0000ýþÍ6\u0012\u0003Á\u00162\u0003Ú(\u0006ö\u0002\u000e\n\u0001\u0012Ô6ÿô\u0010ÿö\u000eê$þ\u0006ò\t\u0001â(\fö\u0001\u0014þ\u0006\n7\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ6Îú\u0018îÐ>\tÂ\u0019 \u0016ðë(\u0005\b\u0002â$\u0001öÿ\u000f\u0006õ\u0006ã$\u0016ú\u0018îÐ>\tÂ\u0017:þôß4\u0003ò\u001bÙ)\u0002ÿ\b\u0002â$\u0001öÿ\u000f\u0010ù\u0011\u0000ýþÍD\u0007¾\u001a,\u000bö\f\u0000\u0002\u0002û\f\tî\u000e\fó\u0011û\u0001\n\u0001\u0012Ò,ø\u0015\u0003Ü&õ\u0006\u0004\u00108\u0000\u0016ðÑ8\u0000\u0016ðÑ\u0004\nü\u0012ô\u0001\u0012Õ\u0001\b\b\u001d\u0017ý\u0004þ\u0006öõ\u001eò\u0012\u0003ø\u0010ô\n\u0017í\b\t\u0001\u0012Ò!\u0012\u0006Ý%ø\u0004\u000f\u0001Ä6\u0012\u0003\u0006ö\t\u0010ï\u0010¿>\b\tô\u0010ÿö\u000eÅ\u0016\b\u001eÓLÜô\nÜ\u0003ö\u0016ø\u0010òê ü\u0013ò\u0014\nÚ\u0014\u0016÷à*ü\u000bû\f\t\u0002\f\u0006\u0007õ7\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ5Ïú\u0018îÐ>\tÂIü\u0006÷\b\f\u0001\u0012ß%\u0000\u0004ø\u0010\u0005\b\u0001\u0012Ð$\u0014ÿ\u0000\f\u0002ôî\u0014\u0016÷\u0010ù\u0011\u0000ýþÍ6\u0012\u0003Á\u0016%\u0014ø\u0010ö\u000e\bÞ\u0017\röÿ\u0006î\u000e\fóí\u001aú\u0018îÐ>\tÂ\u001b&\u0006üí)\u0002ÿ\b\u0002â$\u0001öÿ\u000f\u0001\u0010ì\u001eú\u000eôú\u0018îÐ>\tÂ\u001e\tù6î\u0005\u000e\u0007ø\t\u0002\u0010ù\u0011\u0000ýþÍIô\u0016ÿ½)\u0014\u0016ÿä\"ø\u0006\nô\u0016÷ç \r\u0004\u0001\u0012Ø(þ\u000eøû\u000eØ2\u0003ÿ\u0000ý\u0001\u0016ø\t\u0002ú\u0018îÐ>\tÂ\u001b&\u0006üî\u0006ð\u000b\u0015\u0000\u0003ö\f\tã\u0018\u0007ûë\u001f\u0006\u0003\u0000\rú\u0018îÐ>\tÂ\u001b&\u0006üâ$\u0011ó\u0012ú\n\u0007þ\u0006þÖ:þôß4\u0003ò\u001b\u0006õ\u0006â,ø\u0015\u0003\u000f\u0001Ä6\u0012\u0003\u0006ö\t\u0010ï\u0010þò\u0012ö\u0016ø\u0010òê ü\u0013ò\u0014\nÎ(\fö\u0001\u0014þ\u0006úÿ\u0011ú\u0018îÐ>\tÂ\u001e(\u0005\b\u0002â$\u0001öÿ\u000f".getBytes("ISO-8859-1"), 0, bArr, 0, Place.TYPE_FLOOR);
        onDeepLinkingNative = bArr;
        onAttributionFailureNative = 174;
        int i13 = onConversionDataSuccess;
        int i14 = (i13 ^ 91) + ((i13 & 91) << 1);
        onResponseNative = i14 % 128;
        if (i14 % 2 != 0) {
            throw null;
        }
    }

    public static Object values(int i10, int i11, char c10) {
        int i12 = onConversionDataSuccess;
        int i13 = (i12 ^ 111) + ((i12 & 111) << 1);
        int i14 = i13 % 128;
        onResponseNative = i14;
        if (i13 % 2 != 0) {
            throw null;
        }
        Object obj = AppsFlyer2dXConversionCallback;
        int i15 = (i14 ^ 67) + ((i14 & 67) << 1);
        onConversionDataSuccess = i15 % 128;
        int i16 = i15 % 2;
        try {
            Object[] objArr = {Integer.valueOf(i10), Integer.valueOf(i11), Character.valueOf(c10)};
            byte b10 = onDeepLinkingNative[490];
            Class<?> cls = Class.forName($$c(b10, (short) ((b10 ^ 325) | (b10 & 325)), r8[1]), true, (ClassLoader) onInstallConversionDataLoadedNative);
            String $$c = $$c(r8[16], (short) 389, r8[12]);
            Class<?> cls2 = Integer.TYPE;
            return cls.getMethod($$c, cls2, cls2, Character.TYPE).invoke(obj, objArr);
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }
}
