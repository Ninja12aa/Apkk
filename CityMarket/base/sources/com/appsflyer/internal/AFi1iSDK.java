package com.appsflyer.internal;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AFi1iSDK {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;
    private static int $12 = 0;
    private static int $13 = 1;
    private static int afDebugLog;
    private static long afErrorLog;
    private static int afErrorLogForExcManagerOnly;
    private static long afInfoLog;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Object f16881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static byte[] f16882e;
    private static int force;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static byte[] f16883i;
    public static final Map registerClient;
    private static Object unregisterClient;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static long f16884v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Map f16885w;

    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0040 -> B:18:0x0055). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    private static java.lang.String $$c(short r9, short r10, short r11) {
        /*
            int r0 = com.appsflyer.internal.AFi1iSDK.$13
            int r0 = r0 + 69
            int r1 = r0 % 128
            com.appsflyer.internal.AFi1iSDK.$12 = r1
            int r0 = r0 % 2
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L20
            int r0 = r11 + 58
            byte[] r3 = com.appsflyer.internal.AFi1iSDK.$$a
            int r9 = r9 + 107
            int r10 = r10 + 82
            byte[] r0 = new byte[r0]
            int r11 = r11 + 94
            if (r3 != 0) goto L1e
            r10 = r2
            goto L2d
        L1e:
            r4 = r2
            goto L34
        L20:
            int r0 = r11 + 1
            byte[] r3 = com.appsflyer.internal.AFi1iSDK.$$a
            int r9 = r9 + 4
            int r10 = r10 + 33
            byte[] r0 = new byte[r0]
            if (r3 != 0) goto L33
            r10 = r1
        L2d:
            r5 = r10
            r4 = r3
            r10 = r9
            r3 = r0
            r0 = r11
            goto L55
        L33:
            r4 = r1
        L34:
            byte r5 = (byte) r10
            r0[r4] = r5
            int r9 = r9 + r2
            if (r4 != r11) goto L40
            java.lang.String r9 = new java.lang.String
            r9.<init>(r0, r1)
            return r9
        L40:
            int r4 = r4 + 1
            r5 = r3[r9]
            int r6 = com.appsflyer.internal.AFi1iSDK.$13
            int r6 = r6 + 79
            int r6 = r6 % 128
            com.appsflyer.internal.AFi1iSDK.$12 = r6
            r7 = r10
            r10 = r9
            r9 = r7
            r8 = r0
            r0 = r11
            r11 = r5
            r5 = r4
            r4 = r3
            r3 = r8
        L55:
            int r11 = -r11
            int r9 = r9 + r11
            int r9 = r9 + (-3)
            r11 = r0
            r0 = r3
            r3 = r4
            r4 = r5
            r7 = r10
            r10 = r9
            r9 = r7
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFi1iSDK.$$c(short, short, short):java.lang.String");
    }

    /* JADX WARN: Code duplicated, block: B:1027:0x1d50 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1030:0x1d17 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:685:0x1ba1 A[Catch: all -> 0x19ec, TryCatch #89 {all -> 0x19ec, blocks: (B:582:0x19c0, B:590:0x19f9, B:592:0x19ff, B:593:0x1a00, B:595:0x1a02, B:597:0x1a0d, B:598:0x1a0e, B:600:0x1a10, B:602:0x1a1b, B:603:0x1a1c, B:605:0x1a1e, B:607:0x1a29, B:608:0x1a2a, B:616:0x1a3c, B:621:0x1a67, B:639:0x1ab2, B:645:0x1b11, B:647:0x1b17, B:648:0x1b18, B:633:0x1aa8, B:635:0x1aae, B:638:0x1ab1, B:650:0x1b1a, B:652:0x1b29, B:653:0x1b2a, B:661:0x1b3f, B:663:0x1b4f, B:664:0x1b50, B:666:0x1b52, B:668:0x1b62, B:669:0x1b63, B:683:0x1b9b, B:685:0x1ba1, B:686:0x1ba2, B:696:0x1bd9, B:698:0x1bdf, B:699:0x1be0, B:709:0x1c17, B:711:0x1c1d, B:712:0x1c1e, B:714:0x1c20, B:716:0x1c33, B:717:0x1c34, B:719:0x1c36, B:721:0x1c49, B:722:0x1c4a, B:724:0x1c4c, B:726:0x1c5f, B:727:0x1c60, B:288:0x0a8a, B:476:0x141b, B:287:0x0a50, B:474:0x13e0, B:577:0x195d, B:641:0x1ae4, B:642:0x1b0e, B:575:0x1919, B:503:0x156e, B:574:0x18de, B:289:0x0ac5), top: B:971:0x19c0, inners: #7, #11, #15, #19, #101, #105, #106, #109, #110, #112 }] */
    /* JADX WARN: Code duplicated, block: B:686:0x1ba2 A[Catch: all -> 0x19ec, TryCatch #89 {all -> 0x19ec, blocks: (B:582:0x19c0, B:590:0x19f9, B:592:0x19ff, B:593:0x1a00, B:595:0x1a02, B:597:0x1a0d, B:598:0x1a0e, B:600:0x1a10, B:602:0x1a1b, B:603:0x1a1c, B:605:0x1a1e, B:607:0x1a29, B:608:0x1a2a, B:616:0x1a3c, B:621:0x1a67, B:639:0x1ab2, B:645:0x1b11, B:647:0x1b17, B:648:0x1b18, B:633:0x1aa8, B:635:0x1aae, B:638:0x1ab1, B:650:0x1b1a, B:652:0x1b29, B:653:0x1b2a, B:661:0x1b3f, B:663:0x1b4f, B:664:0x1b50, B:666:0x1b52, B:668:0x1b62, B:669:0x1b63, B:683:0x1b9b, B:685:0x1ba1, B:686:0x1ba2, B:696:0x1bd9, B:698:0x1bdf, B:699:0x1be0, B:709:0x1c17, B:711:0x1c1d, B:712:0x1c1e, B:714:0x1c20, B:716:0x1c33, B:717:0x1c34, B:719:0x1c36, B:721:0x1c49, B:722:0x1c4a, B:724:0x1c4c, B:726:0x1c5f, B:727:0x1c60, B:288:0x0a8a, B:476:0x141b, B:287:0x0a50, B:474:0x13e0, B:577:0x195d, B:641:0x1ae4, B:642:0x1b0e, B:575:0x1919, B:503:0x156e, B:574:0x18de, B:289:0x0ac5), top: B:971:0x19c0, inners: #7, #11, #15, #19, #101, #105, #106, #109, #110, #112 }] */
    /* JADX WARN: Code duplicated, block: B:754:0x1d13 A[Catch: Exception -> 0x01b5, TryCatch #33 {Exception -> 0x01b5, blocks: (B:8:0x018d, B:10:0x01a0, B:43:0x0283, B:47:0x0287, B:789:0x1dcd, B:791:0x1dd4, B:792:0x1dd5, B:52:0x02cd, B:779:0x1dba, B:781:0x1dc0, B:782:0x1dc1, B:784:0x1dc3, B:786:0x1dca, B:787:0x1dcb, B:59:0x0346, B:65:0x0393, B:67:0x0399, B:68:0x039a, B:69:0x039b, B:71:0x03f1, B:83:0x0430, B:87:0x043a, B:92:0x0446, B:101:0x0460, B:758:0x1d1e, B:752:0x1ccb, B:754:0x1d13, B:756:0x1d17, B:759:0x1d42, B:760:0x1d50, B:766:0x1da5, B:768:0x1dab, B:769:0x1dac, B:770:0x1dad, B:772:0x1db3, B:61:0x0357, B:762:0x1d75, B:763:0x1da2, B:55:0x031b, B:53:0x02dc, B:48:0x02a5), top: B:869:0x018d, inners: #45, #51, #61, #64, #71 }] */
    /* JADX WARN: Code duplicated, block: B:759:0x1d42 A[Catch: Exception -> 0x01b5, LOOP:1: B:753:0x1d11->B:759:0x1d42, LOOP_END, TryCatch #33 {Exception -> 0x01b5, blocks: (B:8:0x018d, B:10:0x01a0, B:43:0x0283, B:47:0x0287, B:789:0x1dcd, B:791:0x1dd4, B:792:0x1dd5, B:52:0x02cd, B:779:0x1dba, B:781:0x1dc0, B:782:0x1dc1, B:784:0x1dc3, B:786:0x1dca, B:787:0x1dcb, B:59:0x0346, B:65:0x0393, B:67:0x0399, B:68:0x039a, B:69:0x039b, B:71:0x03f1, B:83:0x0430, B:87:0x043a, B:92:0x0446, B:101:0x0460, B:758:0x1d1e, B:752:0x1ccb, B:754:0x1d13, B:756:0x1d17, B:759:0x1d42, B:760:0x1d50, B:766:0x1da5, B:768:0x1dab, B:769:0x1dac, B:770:0x1dad, B:772:0x1db3, B:61:0x0357, B:762:0x1d75, B:763:0x1da2, B:55:0x031b, B:53:0x02dc, B:48:0x02a5), top: B:869:0x018d, inners: #45, #51, #61, #64, #71 }] */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x04c3, code lost:
    
        if (((java.lang.Boolean) java.lang.Class.forName($$c(r6, (byte) (-r37[r14]), r37[379(0x17b, float:5.31E-43)])).getMethod($$c((short) 303, r37[19], r37[5]), null).invoke(r4, null)).booleanValue() != false) goto L112;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v105 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v200 */
    /* JADX WARN: Type inference failed for: r11v201 */
    /* JADX WARN: Type inference failed for: r11v202 */
    /* JADX WARN: Type inference failed for: r11v203 */
    /* JADX WARN: Type inference failed for: r11v204 */
    /* JADX WARN: Type inference failed for: r11v205 */
    /* JADX WARN: Type inference failed for: r11v206 */
    /* JADX WARN: Type inference failed for: r11v207 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r12v131 */
    /* JADX WARN: Type inference failed for: r12v262 */
    /* JADX WARN: Type inference failed for: r12v73 */
    /* JADX WARN: Type inference failed for: r14v144 */
    /* JADX WARN: Type inference failed for: r14v163 */
    /* JADX WARN: Type inference failed for: r14v164 */
    /* JADX WARN: Type inference failed for: r14v97 */
    /* JADX WARN: Type inference failed for: r14v98, types: [short] */
    /* JADX WARN: Type inference failed for: r15v119 */
    /* JADX WARN: Type inference failed for: r15v120 */
    /* JADX WARN: Type inference failed for: r15v46 */
    /* JADX WARN: Type inference failed for: r15v47 */
    /* JADX WARN: Type inference failed for: r15v48 */
    /* JADX WARN: Type inference failed for: r15v49 */
    /* JADX WARN: Type inference failed for: r15v50 */
    /* JADX WARN: Type inference failed for: r15v51, types: [short] */
    /* JADX WARN: Type inference failed for: r15v94 */
    /* JADX WARN: Type inference failed for: r1v113, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r1v119, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r2v187, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r3v132, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r3v174, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r3v216, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r48v0 */
    /* JADX WARN: Type inference failed for: r48v1 */
    /* JADX WARN: Type inference failed for: r48v10 */
    /* JADX WARN: Type inference failed for: r48v11 */
    /* JADX WARN: Type inference failed for: r48v12 */
    /* JADX WARN: Type inference failed for: r48v13 */
    /* JADX WARN: Type inference failed for: r48v16 */
    /* JADX WARN: Type inference failed for: r48v19, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r48v2 */
    /* JADX WARN: Type inference failed for: r48v20 */
    /* JADX WARN: Type inference failed for: r48v21 */
    /* JADX WARN: Type inference failed for: r48v22 */
    /* JADX WARN: Type inference failed for: r48v23 */
    /* JADX WARN: Type inference failed for: r48v24 */
    /* JADX WARN: Type inference failed for: r48v25 */
    /* JADX WARN: Type inference failed for: r48v26 */
    /* JADX WARN: Type inference failed for: r48v27 */
    /* JADX WARN: Type inference failed for: r48v28 */
    /* JADX WARN: Type inference failed for: r48v29 */
    /* JADX WARN: Type inference failed for: r48v3 */
    /* JADX WARN: Type inference failed for: r48v30 */
    /* JADX WARN: Type inference failed for: r48v31 */
    /* JADX WARN: Type inference failed for: r48v32 */
    /* JADX WARN: Type inference failed for: r48v33 */
    /* JADX WARN: Type inference failed for: r48v34 */
    /* JADX WARN: Type inference failed for: r48v35 */
    /* JADX WARN: Type inference failed for: r48v36 */
    /* JADX WARN: Type inference failed for: r48v37 */
    /* JADX WARN: Type inference failed for: r48v38 */
    /* JADX WARN: Type inference failed for: r48v39 */
    /* JADX WARN: Type inference failed for: r48v4 */
    /* JADX WARN: Type inference failed for: r48v40 */
    /* JADX WARN: Type inference failed for: r48v41 */
    /* JADX WARN: Type inference failed for: r48v42 */
    /* JADX WARN: Type inference failed for: r48v43 */
    /* JADX WARN: Type inference failed for: r48v44 */
    /* JADX WARN: Type inference failed for: r48v45 */
    /* JADX WARN: Type inference failed for: r48v46 */
    /* JADX WARN: Type inference failed for: r48v47 */
    /* JADX WARN: Type inference failed for: r48v5 */
    /* JADX WARN: Type inference failed for: r48v50, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r48v51 */
    /* JADX WARN: Type inference failed for: r48v52 */
    /* JADX WARN: Type inference failed for: r48v53 */
    /* JADX WARN: Type inference failed for: r48v54 */
    /* JADX WARN: Type inference failed for: r48v55 */
    /* JADX WARN: Type inference failed for: r48v56 */
    /* JADX WARN: Type inference failed for: r48v57 */
    /* JADX WARN: Type inference failed for: r48v58 */
    /* JADX WARN: Type inference failed for: r48v6 */
    /* JADX WARN: Type inference failed for: r48v60 */
    /* JADX WARN: Type inference failed for: r48v62 */
    /* JADX WARN: Type inference failed for: r48v65 */
    /* JADX WARN: Type inference failed for: r48v66 */
    /* JADX WARN: Type inference failed for: r48v67 */
    /* JADX WARN: Type inference failed for: r48v68 */
    /* JADX WARN: Type inference failed for: r48v69 */
    /* JADX WARN: Type inference failed for: r48v7 */
    /* JADX WARN: Type inference failed for: r48v70 */
    /* JADX WARN: Type inference failed for: r48v71 */
    /* JADX WARN: Type inference failed for: r48v72 */
    /* JADX WARN: Type inference failed for: r48v73 */
    /* JADX WARN: Type inference failed for: r48v74 */
    /* JADX WARN: Type inference failed for: r48v75 */
    /* JADX WARN: Type inference failed for: r48v76 */
    /* JADX WARN: Type inference failed for: r48v77 */
    /* JADX WARN: Type inference failed for: r48v78 */
    /* JADX WARN: Type inference failed for: r48v79 */
    /* JADX WARN: Type inference failed for: r48v8 */
    /* JADX WARN: Type inference failed for: r48v80 */
    /* JADX WARN: Type inference failed for: r48v81 */
    /* JADX WARN: Type inference failed for: r48v82 */
    /* JADX WARN: Type inference failed for: r48v83 */
    /* JADX WARN: Type inference failed for: r48v84 */
    /* JADX WARN: Type inference failed for: r48v85 */
    /* JADX WARN: Type inference failed for: r48v86 */
    /* JADX WARN: Type inference failed for: r48v9 */
    /* JADX WARN: Type inference failed for: r49v11 */
    /* JADX WARN: Type inference failed for: r4v117, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r4v118 */
    /* JADX WARN: Type inference failed for: r4v119 */
    /* JADX WARN: Type inference failed for: r4v203, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r4v232 */
    /* JADX WARN: Type inference failed for: r4v266 */
    /* JADX WARN: Type inference failed for: r53v1 */
    /* JADX WARN: Type inference failed for: r53v2 */
    /* JADX WARN: Type inference failed for: r53v6 */
    /* JADX WARN: Type inference failed for: r53v7 */
    /* JADX WARN: Type inference failed for: r53v8 */
    /* JADX WARN: Type inference failed for: r54v0, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r54v1 */
    /* JADX WARN: Type inference failed for: r54v2 */
    /* JADX WARN: Type inference failed for: r55v0 */
    /* JADX WARN: Type inference failed for: r55v1 */
    /* JADX WARN: Type inference failed for: r55v2 */
    /* JADX WARN: Type inference failed for: r55v5 */
    /* JADX WARN: Type inference failed for: r55v6 */
    /* JADX WARN: Type inference failed for: r55v7 */
    /* JADX WARN: Type inference failed for: r55v8 */
    /* JADX WARN: Type inference failed for: r5v100 */
    /* JADX WARN: Type inference failed for: r5v119 */
    /* JADX WARN: Type inference failed for: r5v121 */
    /* JADX WARN: Type inference failed for: r5v122 */
    /* JADX WARN: Type inference failed for: r5v123 */
    /* JADX WARN: Type inference failed for: r5v124 */
    /* JADX WARN: Type inference failed for: r5v131, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r5v132 */
    /* JADX WARN: Type inference failed for: r5v189 */
    /* JADX WARN: Type inference failed for: r5v243 */
    /* JADX WARN: Type inference failed for: r5v244 */
    /* JADX WARN: Type inference failed for: r5v85, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r5v99 */
    /* JADX WARN: Type inference failed for: r6v109 */
    /* JADX WARN: Type inference failed for: r6v111 */
    /* JADX WARN: Type inference failed for: r6v112 */
    /* JADX WARN: Type inference failed for: r6v113 */
    /* JADX WARN: Type inference failed for: r6v114, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r6v115 */
    /* JADX WARN: Type inference failed for: r6v116 */
    /* JADX WARN: Type inference failed for: r6v117 */
    /* JADX WARN: Type inference failed for: r6v118 */
    /* JADX WARN: Type inference failed for: r6v119 */
    /* JADX WARN: Type inference failed for: r6v134, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r6v146, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r6v149 */
    /* JADX WARN: Type inference failed for: r6v150 */
    /* JADX WARN: Type inference failed for: r6v151, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r6v158, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r6v166, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r6v169, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r6v181 */
    /* JADX WARN: Type inference failed for: r6v182 */
    /* JADX WARN: Type inference failed for: r6v183 */
    /* JADX WARN: Type inference failed for: r6v185 */
    /* JADX WARN: Type inference failed for: r6v189 */
    /* JADX WARN: Type inference failed for: r6v190 */
    /* JADX WARN: Type inference failed for: r6v191 */
    /* JADX WARN: Type inference failed for: r6v192 */
    /* JADX WARN: Type inference failed for: r6v193 */
    /* JADX WARN: Type inference failed for: r6v194 */
    /* JADX WARN: Type inference failed for: r6v229 */
    /* JADX WARN: Type inference failed for: r6v23, types: [short] */
    /* JADX WARN: Type inference failed for: r6v230 */
    /* JADX WARN: Type inference failed for: r6v231 */
    /* JADX WARN: Type inference failed for: r6v232 */
    /* JADX WARN: Type inference failed for: r6v233 */
    /* JADX WARN: Type inference failed for: r6v234 */
    /* JADX WARN: Type inference failed for: r6v235 */
    /* JADX WARN: Type inference failed for: r6v236 */
    /* JADX WARN: Type inference failed for: r6v237 */
    /* JADX WARN: Type inference failed for: r6v238 */
    /* JADX WARN: Type inference failed for: r6v239 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v240 */
    /* JADX WARN: Type inference failed for: r6v241 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r6v71 */
    /* JADX WARN: Type inference failed for: r6v80 */
    /* JADX WARN: Type inference failed for: r6v82, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v83 */
    /* JADX WARN: Type inference failed for: r6v84 */
    /* JADX WARN: Type inference failed for: r6v92, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v93 */
    /* JADX WARN: Type inference failed for: r6v98, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v106 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v117 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v120 */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r7v130, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r7v131 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v152, types: [short] */
    /* JADX WARN: Type inference failed for: r7v156 */
    /* JADX WARN: Type inference failed for: r7v166, types: [byte, short] */
    /* JADX WARN: Type inference failed for: r7v168, types: [int] */
    /* JADX WARN: Type inference failed for: r7v171 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v206 */
    /* JADX WARN: Type inference failed for: r7v208 */
    /* JADX WARN: Type inference failed for: r7v212 */
    /* JADX WARN: Type inference failed for: r7v213 */
    /* JADX WARN: Type inference failed for: r7v227 */
    /* JADX WARN: Type inference failed for: r7v228 */
    /* JADX WARN: Type inference failed for: r7v229 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v77 */
    /* JADX WARN: Type inference failed for: r8v103 */
    /* JADX WARN: Type inference failed for: r8v104, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r8v105 */
    /* JADX WARN: Type inference failed for: r8v106 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v124, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r8v125 */
    /* JADX WARN: Type inference failed for: r8v126 */
    /* JADX WARN: Type inference failed for: r8v127 */
    /* JADX WARN: Type inference failed for: r8v129 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v130 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v144 */
    /* JADX WARN: Type inference failed for: r8v145 */
    /* JADX WARN: Type inference failed for: r8v146 */
    /* JADX WARN: Type inference failed for: r8v147 */
    /* JADX WARN: Type inference failed for: r8v148 */
    /* JADX WARN: Type inference failed for: r8v149 */
    /* JADX WARN: Type inference failed for: r8v150 */
    /* JADX WARN: Type inference failed for: r8v151 */
    /* JADX WARN: Type inference failed for: r8v152 */
    /* JADX WARN: Type inference failed for: r8v153 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v48 */
    /* JADX WARN: Type inference failed for: r8v50 */
    /* JADX WARN: Type inference failed for: r8v52 */
    /* JADX WARN: Type inference failed for: r8v53 */
    /* JADX WARN: Type inference failed for: r8v54 */
    /* JADX WARN: Type inference failed for: r8v59, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v61, types: [short] */
    /* JADX WARN: Type inference failed for: r8v62 */
    /* JADX WARN: Type inference failed for: r8v63 */
    /* JADX WARN: Type inference failed for: r8v64 */
    /* JADX WARN: Type inference failed for: r8v65 */
    /* JADX WARN: Type inference failed for: r8v66 */
    /* JADX WARN: Type inference failed for: r8v67 */
    /* JADX WARN: Type inference failed for: r8v68 */
    /* JADX WARN: Type inference failed for: r8v69 */
    /* JADX WARN: Type inference failed for: r8v70 */
    /* JADX WARN: Type inference failed for: r8v71 */
    /* JADX WARN: Type inference failed for: r8v78 */
    /* JADX WARN: Type inference failed for: r8v90 */
    /* JADX WARN: Type inference failed for: r8v93 */
    /* JADX WARN: Type inference failed for: r8v94 */
    /* JADX WARN: Type inference failed for: r8v95 */
    /* JADX WARN: Type inference failed for: r8v96 */
    /* JADX WARN: Type inference failed for: r9v135, types: [boolean, int] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    static {
        /*
            Method dump skipped, instruction units count: 7682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFi1iSDK.<clinit>():void");
    }

    private AFi1iSDK() {
    }

    public static Object AFAdRevenueData(int i10, int i11, char c10) throws Throwable {
        int i12 = $11;
        int i13 = (i12 ^ 11) + ((i12 & 11) << 1);
        $10 = i13 % 128;
        if (i13 % 2 != 0) {
            throw null;
        }
        Object obj = unregisterClient;
        int i14 = ((i12 ^ 81) + ((i12 & 81) << 1)) % 128;
        $10 = i14;
        $11 = ((i14 & 89) + (i14 | 89)) % 128;
        try {
            Object[] objArr = {Integer.valueOf(i10), Integer.valueOf(i11), Character.valueOf(c10)};
            byte[] bArr = $$a;
            Class<?> cls = Class.forName($$c((short) 585, bArr[19], bArr[912]), true, (ClassLoader) f16881d);
            String str$$c = $$c((short) 617, bArr[912], bArr[13]);
            Class cls2 = Integer.TYPE;
            Object objInvoke = cls.getMethod(str$$c, cls2, cls2, Character.TYPE).invoke(obj, objArr);
            int i15 = $11;
            int i16 = (i15 ^ 91) + ((i15 & 91) << 1);
            $10 = i16 % 128;
            if (i16 % 2 == 0) {
                return objInvoke;
            }
            throw null;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    private static void AFAdRevenueData(int i10, int i11) {
        int i12 = $11;
        int i13 = ((i12 | 7) << 1) - (i12 ^ 7);
        $10 = i13 % 128;
        if (i13 % 2 != 0) {
            int i14 = 94 / 0;
        }
    }

    public static int getMediationNetwork(Object obj) throws Throwable {
        int i10 = $10;
        int i11 = ((i10 | 35) << 1) - (i10 ^ 35);
        int i12 = i11 % 128;
        $11 = i12;
        if (i11 % 2 == 0) {
            throw null;
        }
        Object obj2 = unregisterClient;
        $10 = (((i12 | 21) << 1) - (i12 ^ 21)) % 128;
        try {
            byte[] bArr = $$a;
            short s10 = (short) 1150;
            return ((Integer) Class.forName($$c((short) 585, bArr[19], bArr[912]), true, (ClassLoader) f16881d).getMethod($$c(s10, (byte) (s10 & 455), bArr[347]), Object.class).invoke(obj2, obj)).intValue();
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static int getRevenue(int i10) throws Throwable {
        int i11 = $11 + 15;
        int i12 = i11 % 128;
        $10 = i12;
        if (i11 % 2 != 0) {
            throw null;
        }
        Object obj = unregisterClient;
        $11 = ((i12 & 51) + (i12 | 51)) % 128;
        try {
            Object[] objArr = {Integer.valueOf(i10)};
            byte[] bArr = $$a;
            short s10 = (short) 1150;
            int iIntValue = ((Integer) Class.forName($$c((short) 585, bArr[19], bArr[912]), true, (ClassLoader) f16881d).getMethod($$c(s10, (byte) (s10 & 455), bArr[347]), Integer.TYPE).invoke(obj, objArr)).intValue();
            $10 = ($11 + 65) % 128;
            return iIntValue;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static void init$0() {
        int i10;
        int i11 = $11;
        int i12 = (i11 ^ 93) + ((i11 & 93) << 1);
        $10 = i12 % 128;
        if (i12 % 2 != 0) {
            byte[] bArr = new byte[1176];
            System.arraycopy(".1*\u0095ð\u0007ï\u0000\u0003\u00023Äò\u000eî\u0005ü\u0003íBÇï\u000eç\u0013üó\u00044çÏ\u000eç\u0013üó\u0004\nï\u0001\u0000ó\u000e\u0013Ü\fû÷òøñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:ëøÚ5Ä\u0014\föõýñÿ<Êîýú\n÷ð\u0011ðð\u0007ï\u0000\u0003\u00023Êîý?êÛì\bð\nòø\"éó\n\u0001úë\u0000ý\nô÷0Îý\u0001\u0000\u0003ÿê\b÷þð\u0007ï\u0000\u0003\u00023Êîý?êÎý&Øú\nþòöÿî(Ø\u0002ò\b\u0005ò(Îý\u0001\u0000\u0003ÿê\b÷þÿî+Úú\u0004ï,Øôÿî.Ñ\bü\u001fßûø\u0000\u001eØôÿî.ßûø\u0000\u001eØôÈ\u0000ê\u0010/È\u0000ê\u0010/\u0006è\u00120Â÷>åÚú\u0004\u0006è\u00120Â÷>·\u0004ú\tøô\u0006è\u00120¿\bð\u00046Ø×\u0003ü\fõÿî!Û\u0000ü\bðûøñ\bü\u0003ùÿûø\u0000ð\u0007ï\u0000\u0003\u00023¼ùBéÊ\tú\u0005=Ë\u000eðü\u0007÷þ\föé\u0013ø÷ÿð\u0014â\u0006ò\f\u0012÷\u0013õ\u0006è\u00120Â÷>â÷\u0007Ê\u0012ûòù\b÷þë\u0000ý\nô÷\u001dèù\u0005\u0015áúý\u0000ó\u0006è\u00120Â÷>åÚú\u0004\u0013×þ\u0001øþ\u001eÜÿ\n\u0001ñôúù\u000b\u0012ú\u0010õËëý\u000bîþAÉñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:øÎ,Ì.üûýüÑ.Í+Ì1öÓ3ÿî\u001fêï\u0001÷\u0000\fû\u0006è\u00120½\u0006îCÖ\u0000\u0003ÿî!ìê\t\u0006è\u00120Â÷>éÊ\fýþð\nþ\u0018Øûøþ\u001eÜÿ\n\u0001ñ\u0006è\u00120Â÷>âØûøþ\u001eÜÿ\n\u0001ñ\u0006è\u00120Â÷>çàê\u0010\u0015Øûøþ\u001eÜÿ\n\u0001ñ\n\u0001ú\u001bÎ\u0006ýð\u0006è\u00120Â÷>éÆ\u0002\f!Ìý\u000eå-Øûøþ\u001eÜÿ\n\u0001ññÿ<Êîýú\n÷ð\u0011ðAÂø÷\fð\u0001\nò;êøØ7»\u001d\föñÿ<Êîýú\n÷ð\u0011ðAÂø÷\fð\u0001\nò;êøÚ5Ä\u0014\föõýø\u0002Ú\u000fêì\u000eôö\r\u001eàê\u0010\u0005ÿö\n\u0001ú\u000bî\u001fê\u0001ú\u0012Þÿð\u0012ù\u0011õ\u0002\u0006ò\fÿî+ÿ\u0006è\u00120Â÷>åÚú\u0004\u001eÜï\rî\u0006öù\u0002ú÷\b\b\u0000òó\nû:¸÷\u0003ü\fõ<çÜê/Úú\u0004ú\u000bú\u001dÜêÿî0Üì\u0001\u0000ôþ\f\u0012ìê\tüö\u0004î\fÿî.Ô\bëý$Ú\u000búüð\u0006è\u00120¶þ\bú;±\u000eö?Ñîö$Øûøþ\u001eÜÿ\n\u0001ñÿî#æê\u0001,Ô÷ÿö\u0006è\u00120¶þ\bú;±\u000eö?Ñîö(Ô÷ÿöÿî\u001eçì\u0012\u0006è\u00120Â÷>éÆ\u0002\f!Ìý\u000eå'×þ\u0001øþ\u001eÜÿ\n\u0001ñ\u0002*Æ\u0002\f!Ìý\u000eå\u0006è\u00120Â÷>èÔúù\u000b\u0001üó\u0004\u0000òó\nû:¸÷\u0003ü\fõ<âØ\u001eåõûúö2Üê2Ô\bëý$Ú\u000búüð\u0006è\u00120½\u0002÷>éÆ\u0002\f Ê\fýþð\u0006è\u00120¿\bð\u00046èÔ\bëý$Ú\u000búüð\u0002\u000eî\u0000òó\nû:¸÷\u0003ü\fõ<éÞë\u000b\u001eÜê2Ô\bëý$Ú\u000búüð\fê\t\u0019àóü\nê\bð\u000e\u0016à\u0004í\u000eìö2Øô\nÿì\u0002ú\u0006\u0001ï\nê\bð\u000e\u0016à\u0004í\u000eìö&ìê\t Ö\u0004õ\u0005ô÷þÿî.Ñÿúþþ\u0006ô÷\u001dØ\u0006\b\u0012õ\u0015õú\u000bú\u001eÔ\bëýñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:ëøÚ5Å\u0013\fö$»Ëëý\u000bîþAÉñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:Ç)Ò(\u0003Ïüûüü\u0000þ(Î2øÏ4\u0012ö\u0014õ·üL·\u0002òý\u0007þûõõP±\u0004üïHÿî$Ûþ\u0006î\bì\u0016ê\b÷þ\u001dæîú\u0005ú\u0004".getBytes("ISO-8859-1"), 0, bArr, 0, 1176);
            $$a = bArr;
            i10 = 5960;
        } else {
            byte[] bArr2 = new byte[1176];
            System.arraycopy(".1*\u0095ð\u0007ï\u0000\u0003\u00023Äò\u000eî\u0005ü\u0003íBÇï\u000eç\u0013üó\u00044çÏ\u000eç\u0013üó\u0004\nï\u0001\u0000ó\u000e\u0013Ü\fû÷òøñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:ëøÚ5Ä\u0014\föõýñÿ<Êîýú\n÷ð\u0011ðð\u0007ï\u0000\u0003\u00023Êîý?êÛì\bð\nòø\"éó\n\u0001úë\u0000ý\nô÷0Îý\u0001\u0000\u0003ÿê\b÷þð\u0007ï\u0000\u0003\u00023Êîý?êÎý&Øú\nþòöÿî(Ø\u0002ò\b\u0005ò(Îý\u0001\u0000\u0003ÿê\b÷þÿî+Úú\u0004ï,Øôÿî.Ñ\bü\u001fßûø\u0000\u001eØôÿî.ßûø\u0000\u001eØôÈ\u0000ê\u0010/È\u0000ê\u0010/\u0006è\u00120Â÷>åÚú\u0004\u0006è\u00120Â÷>·\u0004ú\tøô\u0006è\u00120¿\bð\u00046Ø×\u0003ü\fõÿî!Û\u0000ü\bðûøñ\bü\u0003ùÿûø\u0000ð\u0007ï\u0000\u0003\u00023¼ùBéÊ\tú\u0005=Ë\u000eðü\u0007÷þ\föé\u0013ø÷ÿð\u0014â\u0006ò\f\u0012÷\u0013õ\u0006è\u00120Â÷>â÷\u0007Ê\u0012ûòù\b÷þë\u0000ý\nô÷\u001dèù\u0005\u0015áúý\u0000ó\u0006è\u00120Â÷>åÚú\u0004\u0013×þ\u0001øþ\u001eÜÿ\n\u0001ñôúù\u000b\u0012ú\u0010õËëý\u000bîþAÉñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:øÎ,Ì.üûýüÑ.Í+Ì1öÓ3ÿî\u001fêï\u0001÷\u0000\fû\u0006è\u00120½\u0006îCÖ\u0000\u0003ÿî!ìê\t\u0006è\u00120Â÷>éÊ\fýþð\nþ\u0018Øûøþ\u001eÜÿ\n\u0001ñ\u0006è\u00120Â÷>âØûøþ\u001eÜÿ\n\u0001ñ\u0006è\u00120Â÷>çàê\u0010\u0015Øûøþ\u001eÜÿ\n\u0001ñ\n\u0001ú\u001bÎ\u0006ýð\u0006è\u00120Â÷>éÆ\u0002\f!Ìý\u000eå-Øûøþ\u001eÜÿ\n\u0001ññÿ<Êîýú\n÷ð\u0011ðAÂø÷\fð\u0001\nò;êøØ7»\u001d\föñÿ<Êîýú\n÷ð\u0011ðAÂø÷\fð\u0001\nò;êøÚ5Ä\u0014\föõýø\u0002Ú\u000fêì\u000eôö\r\u001eàê\u0010\u0005ÿö\n\u0001ú\u000bî\u001fê\u0001ú\u0012Þÿð\u0012ù\u0011õ\u0002\u0006ò\fÿî+ÿ\u0006è\u00120Â÷>åÚú\u0004\u001eÜï\rî\u0006öù\u0002ú÷\b\b\u0000òó\nû:¸÷\u0003ü\fõ<çÜê/Úú\u0004ú\u000bú\u001dÜêÿî0Üì\u0001\u0000ôþ\f\u0012ìê\tüö\u0004î\fÿî.Ô\bëý$Ú\u000búüð\u0006è\u00120¶þ\bú;±\u000eö?Ñîö$Øûøþ\u001eÜÿ\n\u0001ñÿî#æê\u0001,Ô÷ÿö\u0006è\u00120¶þ\bú;±\u000eö?Ñîö(Ô÷ÿöÿî\u001eçì\u0012\u0006è\u00120Â÷>éÆ\u0002\f!Ìý\u000eå'×þ\u0001øþ\u001eÜÿ\n\u0001ñ\u0002*Æ\u0002\f!Ìý\u000eå\u0006è\u00120Â÷>èÔúù\u000b\u0001üó\u0004\u0000òó\nû:¸÷\u0003ü\fõ<âØ\u001eåõûúö2Üê2Ô\bëý$Ú\u000búüð\u0006è\u00120½\u0002÷>éÆ\u0002\f Ê\fýþð\u0006è\u00120¿\bð\u00046èÔ\bëý$Ú\u000búüð\u0002\u000eî\u0000òó\nû:¸÷\u0003ü\fõ<éÞë\u000b\u001eÜê2Ô\bëý$Ú\u000búüð\fê\t\u0019àóü\nê\bð\u000e\u0016à\u0004í\u000eìö2Øô\nÿì\u0002ú\u0006\u0001ï\nê\bð\u000e\u0016à\u0004í\u000eìö&ìê\t Ö\u0004õ\u0005ô÷þÿî.Ñÿúþþ\u0006ô÷\u001dØ\u0006\b\u0012õ\u0015õú\u000bú\u001eÔ\bëýñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:ëøÚ5Å\u0013\fö$»Ëëý\u000bîþAÉñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:Ç)Ò(\u0003Ïüûüü\u0000þ(Î2øÏ4\u0012ö\u0014õ·üL·\u0002òý\u0007þûõõP±\u0004üïHÿî$Ûþ\u0006î\bì\u0016ê\b÷þ\u001dæîú\u0005ú\u0004".getBytes("ISO-8859-1"), 0, bArr2, 0, 1176);
            $$a = bArr2;
            i10 = 166;
        }
        $$b = i10;
    }
}
