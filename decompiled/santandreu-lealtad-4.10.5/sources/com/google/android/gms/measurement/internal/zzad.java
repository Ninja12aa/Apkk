package com.google.android.gms.measurement.internal;

import java.util.Map;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-measurement@@23.2.0 */
/* loaded from: classes3.dex */
final class zzad extends zzos {
    private String zza;
    private Set zzb;
    private Map zzc;
    private Long zzd;
    private Long zze;

    zzad(zzpg zzpgVar) {
        super(zzpgVar);
    }

    private final zzy zzc(Integer num) {
        if (this.zzc.containsKey(num)) {
            return (zzy) this.zzc.get(num);
        }
        zzy zzyVar = new zzy(this, this.zza, null);
        this.zzc.put(num, zzyVar);
        return zzyVar;
    }

    private final boolean zzd(int i, int i2) {
        zzy zzyVar = (zzy) this.zzc.get(Integer.valueOf(i));
        if (zzyVar == null) {
            return false;
        }
        return zzyVar.zzc().get(i2);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:0|1|(2:2|(2:4|(2:6|7)(1:558))(2:559|560))|8|(3:10|11|12)|16|(1:557)(7:19|20|21|22|23|24|(16:(8:26|27|28|29|30|(1:32)(3:525|(2:527|528)(1:530)|529)|33|(1:36)(1:35))|(1:38)|39|40|41|42|43|44|(3:46|(1:48)|49)(4:483|(6:484|485|486|487|488|(1:491)(1:490))|(1:493)|494)|50|(5:312|(9:314|315|316|317|318|319|320|321|(1:(4:323|(1:325)|326|(1:329)(1:328)))(1:467))(1:482)|377|(10:380|(3:384|(4:387|(5:389|390|(1:392)(1:396)|393|394)(1:397)|395|385)|398)|399|(3:403|(4:406|(3:411|412|413)|414|404)|417)|418|(3:420|(6:423|(2:425|(3:427|428|429))(1:432)|430|431|429|421)|433)|434|(3:443|(8:446|(1:448)|449|(1:451)|452|(3:454|455|456)(1:458)|457|444)|459)|460|378)|466)|52|53|(3:193|(4:196|(3:198|199|(8:201|202|(15:204|205|206|207|208|209|210|211|212|213|214|215|216|(4:218|(10:219|220|221|222|223|224|(3:226|227|228)(1:267)|229|230|(1:233)(1:232))|(1:235)|236)(3:287|288|(1:290))|237)(1:308)|238|(4:241|(3:259|260|261)(6:243|244|(2:245|(2:247|(1:249)(2:250|251))(2:257|258))|(1:253)|254|255)|256|239)|262|263|264)(1:309))(1:310)|265|194)|311)|55|(6:57|(3:59|(6:62|(7:64|65|66|67|68|(3:(9:70|71|72|73|74|(1:76)(1:143)|77|78|(1:81)(1:80))|(1:83)|84)(3:150|151|(1:153))|85)(1:164)|86|(2:87|(2:89|(3:125|126|127)(8:91|(2:92|(4:94|(3:96|(1:98)(1:121)|99)(1:122)|100|(1:1)(2:104|(1:106)(2:107|108)))(2:123|124))|115|(1:117)(1:119)|118|110|111|112))(0))|128|60)|165)|166|(10:169|170|171|172|173|174|176|(3:178|179|180)(1:182)|181|167)|189|190)(2:191|192))(2:542|543))|539|40|41|42|43|44|(0)(0)|50|(0)|52|53|(0)|55|(0)(0)|(3:(0)|(0)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0a09, code lost:
    
        if (r10 != false) goto L517;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x02ee, code lost:
    
        if (r2 != null) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x02f0, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x0323, code lost:
    
        com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r3);
        com.google.android.gms.common.internal.Preconditions.checkNotNull(r11);
        r2 = new androidx.collection.ArrayMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x0332, code lost:
    
        if (r11.isEmpty() == false) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x0336, code lost:
    
        r3 = r11.keySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x0342, code lost:
    
        if (r3.hasNext() == false) goto L546;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x0344, code lost:
    
        r4 = ((java.lang.Integer) r3.next()).intValue();
        r5 = java.lang.Integer.valueOf(r4);
        r6 = (com.google.android.gms.internal.measurement.zzii) r11.get(r5);
        r7 = (java.util.List) r0.get(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x035e, code lost:
    
        if (r7 == null) goto L550;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x0364, code lost:
    
        if (r7.isEmpty() == false) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x0368, code lost:
    
        r5 = r36.zzg;
        r19 = r0;
        r0 = r5.zzp().zzq(r6.zzc(), r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x037c, code lost:
    
        if (r0.isEmpty() != false) goto L547;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x041a, code lost:
    
        r0 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x037e, code lost:
    
        r8 = (com.google.android.gms.internal.measurement.zzih) r6.zzco();
        r8.zzd();
        r8.zzc(r0);
        r0 = r5.zzp().zzq(r6.zza(), r7);
        r8.zzb();
        r8.zza(r0);
        r0 = new java.util.ArrayList();
        r5 = r6.zze().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x03ad, code lost:
    
        if (r5.hasNext() == false) goto L554;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x03af, code lost:
    
        r22 = r3;
        r3 = (com.google.android.gms.internal.measurement.zzhq) r5.next();
        r23 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x03c7, code lost:
    
        if (r7.contains(java.lang.Integer.valueOf(r3.zzb())) != false) goto L556;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x03c9, code lost:
    
        r0.add(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x03cc, code lost:
    
        r3 = r22;
        r4 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x03d1, code lost:
    
        r22 = r3;
        r23 = r4;
        r8.zzf();
        r8.zze(r0);
        r0 = new java.util.ArrayList();
        r3 = r6.zzh().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x03ec, code lost:
    
        if (r3.hasNext() == false) goto L558;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x03ee, code lost:
    
        r4 = (com.google.android.gms.internal.measurement.zzik) r3.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x0400, code lost:
    
        if (r7.contains(java.lang.Integer.valueOf(r4.zzb())) != false) goto L560;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x0402, code lost:
    
        r0.add(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x0406, code lost:
    
        r8.zzh();
        r8.zzg(r0);
        r2.put(java.lang.Integer.valueOf(r23), (com.google.android.gms.internal.measurement.zzii) r8.zzbd());
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x0425, code lost:
    
        r0 = r19;
        r3 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x041e, code lost:
    
        r19 = r0;
        r22 = r3;
        r2.put(r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x042b, code lost:
    
        r0 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:468:0x02fa, code lost:
    
        if (r2 != null) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:471:0x0320, code lost:
    
        if (r2 == null) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:513:0x024d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:514:0x024e, code lost:
    
        r19 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:521:0x0257, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:522:0x0258, code lost:
    
        r19 = r2;
        r20 = "audience_id";
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:523:0x0253, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:524:0x0254, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:538:0x0196, code lost:
    
        if (r5 == null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:540:0x016a, code lost:
    
        r5.close();
        r7 = r7;
        r40 = r40;
        r41 = r41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:544:0x0168, code lost:
    
        if (r5 != null) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:140:0x08ea  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0ac4  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0745  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x072b  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01dd A[Catch: SQLiteException -> 0x024d, all -> 0x0aca, TRY_LEAVE, TryCatch #27 {all -> 0x0aca, blocks: (B:44:0x01d7, B:46:0x01dd, B:483:0x01ed, B:484:0x01f4, B:486:0x01fd, B:487:0x020d, B:488:0x0235, B:503:0x021a, B:506:0x0228, B:509:0x022e, B:497:0x025d), top: B:41:0x01b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:483:0x01ed A[Catch: SQLiteException -> 0x024d, all -> 0x0aca, TRY_ENTER, TryCatch #27 {all -> 0x0aca, blocks: (B:44:0x01d7, B:46:0x01dd, B:483:0x01ed, B:484:0x01f4, B:486:0x01fd, B:487:0x020d, B:488:0x0235, B:503:0x021a, B:506:0x0228, B:509:0x022e, B:497:0x025d), top: B:41:0x01b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:499:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0ace  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x07df  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x08fe  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v10, types: [com.google.android.gms.measurement.internal.zzy] */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28, types: [int] */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19, types: [int] */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r12v12, types: [com.google.android.gms.measurement.internal.zzaa, com.google.android.gms.measurement.internal.zzab] */
    /* JADX WARN: Type inference failed for: r17v25, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r18v12, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r18v15 */
    /* JADX WARN: Type inference failed for: r18v16 */
    /* JADX WARN: Type inference failed for: r18v17 */
    /* JADX WARN: Type inference failed for: r18v18 */
    /* JADX WARN: Type inference failed for: r18v19, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r18v20 */
    /* JADX WARN: Type inference failed for: r18v21 */
    /* JADX WARN: Type inference failed for: r18v22 */
    /* JADX WARN: Type inference failed for: r18v23 */
    /* JADX WARN: Type inference failed for: r18v24 */
    /* JADX WARN: Type inference failed for: r18v25, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r18v28 */
    /* JADX WARN: Type inference failed for: r18v38 */
    /* JADX WARN: Type inference failed for: r18v39 */
    /* JADX WARN: Type inference failed for: r18v41 */
    /* JADX WARN: Type inference failed for: r40v11 */
    /* JADX WARN: Type inference failed for: r40v12 */
    /* JADX WARN: Type inference failed for: r40v3 */
    /* JADX WARN: Type inference failed for: r41v18 */
    /* JADX WARN: Type inference failed for: r41v19 */
    /* JADX WARN: Type inference failed for: r41v3 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v65 */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v67, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v68, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v69 */
    /* JADX WARN: Type inference failed for: r5v70, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r5v71, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v75 */
    /* JADX WARN: Type inference failed for: r5v76 */
    /* JADX WARN: Type inference failed for: r5v77 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r6v35, types: [com.google.android.gms.measurement.internal.zzgs] */
    /* JADX WARN: Type inference failed for: r7v44, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v46, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v48, types: [java.lang.String] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.util.List zzb(java.lang.String r37, java.util.List r38, java.util.List r39, java.lang.Long r40, java.lang.Long r41, boolean r42) {
        /*
            Method dump skipped, instructions count: 2770
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzad.zzb(java.lang.String, java.util.List, java.util.List, java.lang.Long, java.lang.Long, boolean):java.util.List");
    }

    @Override // com.google.android.gms.measurement.internal.zzos
    protected final boolean zzbc() {
        return false;
    }
}
