package com.appsflyer.internal;

import com.google.android.gms.location.LocationRequest;

/* loaded from: classes.dex */
public class AFb1jSDK {
    public static byte[] getInstance = null;
    public static final int getOutOfStore = 0;
    public static long setAndroidIdData = 0;
    private static int setCustomerUserId = 0;
    private static Object setDebugLog = null;
    public static final byte[] setImeiData = null;
    private static Object setOaidData = null;
    private static int setPhoneNumber = 1;
    public static byte[] stop;
    public static byte updateServerUninstallToken;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0084  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0084 -> B:7:0x008a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String $$c(byte b10, short s10, short s11) {
        int i10;
        byte[] bArr;
        int i11;
        int i12;
        byte[] bArr2;
        int i13;
        int i14;
        int i15;
        int i16 = setPhoneNumber;
        int i17 = (i16 & LocationRequest.PRIORITY_NO_POWER) + (i16 | LocationRequest.PRIORITY_NO_POWER);
        int i18 = i17 % 128;
        setCustomerUserId = i18;
        if (i17 % 2 != 0) {
            i10 = b10 + 107;
            int i19 = ((s11 | 62) << 1) - (s11 ^ 62);
            i12 = (s10 & 5199) + (s10 | 5199);
            bArr2 = setImeiData;
            bArr = new byte[i19];
            i13 = i19 + 9;
            if (bArr2 == null) {
                i14 = 1;
                int i20 = i18 + 37;
                setPhoneNumber = i20 % 128;
                int i21 = i20 % 2;
                i15 = i12;
                i11 = i14;
            } else {
                i11 = 1;
                bArr[i11] = (byte) i10;
                int i22 = (i11 & 55) + (i11 | 55);
                int i23 = (i22 | (-54)) + (i22 & (-54));
                i15 = ((i12 & 83) + (i12 | 83)) - 82;
                if (i11 == i13) {
                    String str = new String(bArr, 0);
                    int i24 = setPhoneNumber;
                    int i25 = ((i24 | 5) << 1) - (i24 ^ 5);
                    setCustomerUserId = i25 % 128;
                    int i26 = i25 % 2;
                    return str;
                }
                i11 = i23;
                i12 = i10;
                i10 = bArr2[i15];
            }
        } else {
            i10 = b10 + 41;
            int i27 = (s11 ^ (-120)) + ((s11 & (-120)) << 1);
            int i28 = (i27 ^ 121) + ((i27 & 121) << 1);
            int i29 = 1029 - s10;
            byte[] bArr3 = setImeiData;
            bArr = new byte[i28];
            int i30 = ((i28 << 1) - i28) - 1;
            if (bArr3 == null) {
                i14 = 0;
                i12 = i29;
                bArr2 = bArr3;
                i13 = i30;
                int i202 = i18 + 37;
                setPhoneNumber = i202 % 128;
                int i212 = i202 % 2;
                i15 = i12;
                i11 = i14;
            } else {
                i11 = 0;
                i12 = i29;
                bArr2 = bArr3;
                i13 = i30;
                bArr[i11] = (byte) i10;
                int i222 = (i11 & 55) + (i11 | 55);
                int i232 = (i222 | (-54)) + (i222 & (-54));
                i15 = ((i12 & 83) + (i12 | 83)) - 82;
                if (i11 == i13) {
                }
            }
        }
        int i31 = i12 + (-i10);
        i10 = ((i31 | (-2)) << 1) - (i31 ^ (-2));
        int i32 = setCustomerUserId;
        int i33 = (i32 ^ 57) + ((i32 & 57) << 1);
        setPhoneNumber = i33 % 128;
        int i34 = i33 % 2;
        i12 = i15;
        bArr[i11] = (byte) i10;
        int i2222 = (i11 & 55) + (i11 | 55);
        int i2322 = (i2222 | (-54)) + (i2222 & (-54));
        i15 = ((i12 & 83) + (i12 | 83)) - 82;
        if (i11 == i13) {
        }
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [boolean[], boolean], vars: [r29v0 ??, r29v1 ??, r29v4 boolean[], r29v24 ??, r29v25 ??, r29v26 ??, r29v27 ??, r29v13 ??, r29v30 ??, r29v31 ??, r29v6 ??, r29v5 ??, r29v10 ??, r29v28 ??, r29v29 ??, r29v12 ??, r29v16 ??, r29v18 ??, r29v20 ??, r29v15 ??, r29v14 ??, r29v19 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.rerun(InitCodeVariables.java:36)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:553)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
        */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    static {
        /*
            Method dump skipped, instructions count: 6284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1jSDK.<clinit>():void");
    }

    private AFb1jSDK() {
    }

    public static Object AFInAppEventParameterName(int i10, char c10, int i11) {
        int i12 = setPhoneNumber;
        int i13 = (i12 ^ 85) + ((i12 & 85) << 1);
        int i14 = i13 % 128;
        setCustomerUserId = i14;
        if (i13 % 2 != 0) {
            throw null;
        }
        Object obj = setDebugLog;
        int i15 = i14 + 67;
        setPhoneNumber = i15 % 128;
        int i16 = i15 % 2;
        try {
            Object[] objArr = {Integer.valueOf(i10), Character.valueOf(c10), Integer.valueOf(i11)};
            byte[] bArr = setImeiData;
            Class<?> cls = Class.forName($$c((byte) (bArr[26] - 1), (short) 710, bArr[418]), true, (ClassLoader) setOaidData);
            byte b10 = bArr[435];
            String $$c = $$c(b10, (short) ((b10 ^ 306) | (b10 & 306)), bArr[62]);
            Class<?> cls2 = Integer.TYPE;
            Object invoke = cls.getMethod($$c, cls2, Character.TYPE, cls2).invoke(obj, objArr);
            int i17 = setCustomerUserId + 5;
            setPhoneNumber = i17 % 128;
            if (i17 % 2 == 0) {
                int i18 = 60 / 0;
            }
            return invoke;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static int AFKeystoreWrapper(int i10) {
        Object obj;
        int i11 = setCustomerUserId + 5;
        int i12 = i11 % 128;
        setPhoneNumber = i12;
        if (i11 % 2 == 0) {
            obj = setDebugLog;
            int i13 = 49 / 0;
        } else {
            obj = setDebugLog;
        }
        int i14 = i12 + 55;
        setCustomerUserId = i14 % 128;
        int i15 = i14 % 2;
        try {
            Object[] objArr = {Integer.valueOf(i10)};
            byte b10 = setImeiData[26];
            int intValue = ((Integer) Class.forName($$c((byte) ((b10 ^ (-1)) + (b10 << 1)), (short) 710, r8[418]), true, (ClassLoader) setOaidData).getMethod($$c(r8[435], (short) 189, r8[135]), Integer.TYPE).invoke(obj, objArr)).intValue();
            int i16 = setPhoneNumber;
            int i17 = ((i16 | 71) << 1) - (i16 ^ 71);
            setCustomerUserId = i17 % 128;
            int i18 = i17 % 2;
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
        int i10 = setCustomerUserId;
        int i11 = ((i10 | 59) << 1) - (i10 ^ 59);
        setPhoneNumber = i11 % 128;
        int i12 = i11 % 2;
        byte[] bArr = new byte[1048];
        System.arraycopy("]Òe4Êò\u0000<Ìïþû\u000bøñ\u0012ñAÄùø\rñ\u0002\u000bó;É5\u0007é\u00131Ãø?êË\rþÿñ\u000bÿ\u0019Ùüùÿ\u001fÝ\u0000\u000b\u0002ò\u0007é\u00131À\tñ\u00057ÙØ\u0004ý\röì\u0001þ\u000bõø1Ïþ\u0002\u0001\u0004\u0000ë\tøÿñ\bð\u0001\u0004\u00034½úCÜÜ\u0001\nüðþ\u0007é\u00131¾\u0003ø?êÇ\u0003\r!Ë\rþÿñ÷\tïû\fÿ\u0010ë\u0002óö\tú\u0006ñ\bð\u0001\u0004\u00034½úCêË\nû\u0006>Ì\u000fñý\bøÿ\u0007é\u00131Ãø?êÇ\u0003\r\"Íþ\u000fæ.Ùüùÿ\u001fÝ\u0000\u000b\u0002ò\u0001óô\u000bü;¹ø\u0004ý\rö=ãÙ\u001fæöüû÷3Ýë3Õ\tìþ%Û\fûýñò\u0000<Ìïþû\u000bøñ\u0012ñAÄùø\rñ\u0002\u000bó;ìùâ/Ç\u0013\r÷%þ\u000b\u0002û\u001cÏ\u0007þñ\u0000ï,Ûû\u0005ð-Ùõò\u0000<Ìïþû\u000bøñ\u0012ñAÄùø\rñ\u0002\u000bó;ìùâ/Å\u0015\r÷%°\u0003\u0007ó\r\u0000ï/àüù\u0001\u001fÙõ\u000b\u0002ûò\u0000=Ëïþû\u000bøñ\u0012ñBÃùø\rñ\u0002\u000bó<ëùâ/Ç\u0013\r÷%þ\u0001óô\u000bü;¹ø\u0004ý\rö=èÝë0Ûû\u0005ò\tý\u0004ú\u0000üù\u0001\u0001óô\u000bü;¹ø\u0004ý\rö=êßì\f\u001fÝë3Õ\tìþ%Û\fûýñ\u0000ï/Ò\tý àüù\u0001\u001fÙõø\t\t\u0013÷\u0015ö¸ýM¸\u0003óþ\bÿüööQ²\u0005ýðI\u0013ø\u0014ö\u0013ú\u0012ö\u0013ö\u0016öùûÙ+Ïþ)Í\u000fõø\"íí\u000fò\u0006ï\rñ\"ëò\u0006\u0007é\u00131À\tñ\u00057éÕ\tìþ%Û\fûýññ\bð\u0001\u0004\u00034Ëïþ@ëÏþ'Ùû\u000bÿó÷\u0000ï-Ë\u0002\rñ\u0002\u000bó\u0017Ý\u0003û\u000fø\u0000\u001fÙõ\u000b\u0000í\u0003û÷\u0007é\u00131Ãø?èáë\u0011\u0016Ùüùÿ\u001fÝ\u0000\u000b\u0002òû\fû\u001eÝë\u0007é\u00131Ãø?êÇ\u0003\r\"Íþ\u000fæ(Øÿ\u0002ùÿ\u001fÝ\u0000\u000b\u0002òñ\bð\u0001\u0004\u00034½úCçÕö\u000bõ\u0001ÿÿ\u0006õø\u0000ï-×\tïû\fÿ\u001fÑù\u001féú\u0006\u0013óõ\u000eðñ\bð\u0001\u0004\u00034½úCÙØ\u0004ý\rö(Õû\nö\u0006\u0000÷\u0000ï/Õ\tìþ%Û\fûýñÉ\u0001ë\u00110É\u0001ë\u00110ý÷\u0005ï\r\u0000ï,\u0000\r÷ê\u0014ùø\u0000ï+Ü\u0003\u001cÕû\"ëò\u0006\u000bë\tñ\u000f\u0017á\u0005î\u000fí÷'íë\n!×\u0005ö\u0006õøÿõûú\fÊò\u0000<Ìïþû\u000bøñ\u0012ñAÄùø\rñ\u0002\u000bó;Ê4\u0007é\u00131Ãø?¸\u0005û\nùõ\u0000ï\"Ü\u0001ý\tñüù\u0000ï1Ýí\u0002\u0001õÿ\r\u0013íë\nñ\bð\u0001\u0004\u00034Ëïþ@ëÜí\tñ\u000bóù#êô\u000b\u0002û\u0013óõ\u000e\u0014ç\u0007é\u00131Ãø?æÛû\u0005\u0014Øÿ\u0002ùÿ\u001fÝ\u0000\u000b\u0002ò\u0000ñ\u0015ã\u0007ó\r\u0007é\u00131Ãø?ãø\bË\u0013üóú\tøÿ\rë\n\u001aáôý\u0000ï)Ù\u0003ó\t\u0006ó)Ïþ\u0002\u0001\u0004\u0000ë\tøÿ\u0007é\u00131Ãø?æÛû\u0005\u0013û\u0011öì\u0001þ\u000bõø\u001eéú\u0006\u0016âûþ\u0001ô\u0007é\u00131Ãø?æÛû\u0005\u001fÝð\u000eï\u0007÷ú\u0003û\u0003+Ç\u0003\r\"Íþ\u000fæû\fû\u001fÕ\tìþò\u0000=Ëïþû\u000bøñ\u0012ñ\u0003\u000fï\u000bë\tñ\u000f\u0017á\u0005î\u000fí÷3Ùõ\u000b\u0000í\u0003û\u0007\u0002ð\u0007é\u00131Ãø?ãÙüùÿ\u001fÝ\u0000\u000b\u0002ò".getBytes("ISO-8859-1"), 0, bArr, 0, 1048);
        setImeiData = bArr;
        getOutOfStore = 92;
        int i13 = setCustomerUserId;
        int i14 = (i13 & 81) + (i13 | 81);
        setPhoneNumber = i14 % 128;
        int i15 = i14 % 2;
    }

    public static int valueOf(Object obj) {
        Object obj2;
        int i10 = setPhoneNumber;
        int i11 = ((i10 | 67) << 1) - (i10 ^ 67);
        setCustomerUserId = i11 % 128;
        if (i11 % 2 != 0) {
            obj2 = setDebugLog;
            int i12 = 49 / 0;
        } else {
            obj2 = setDebugLog;
        }
        int i13 = (i10 & 43) + (i10 | 43);
        setCustomerUserId = i13 % 128;
        int i14 = i13 % 2;
        int i15 = i10 + 45;
        setCustomerUserId = i15 % 128;
        int i16 = i15 % 2;
        try {
            int intValue = ((Integer) Class.forName($$c((byte) (((-1) << 1) - (setImeiData[26] ^ (-1))), (short) 710, r8[418]), true, (ClassLoader) setOaidData).getMethod($$c(r8[435], (short) 189, r8[135]), Object.class).invoke(obj2, obj)).intValue();
            int i17 = setCustomerUserId + 85;
            setPhoneNumber = i17 % 128;
            int i18 = i17 % 2;
            return intValue;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }
}
