package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class X0 implements Iterable, InterfaceC1858s4, P3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TreeMap f17807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TreeMap f17808b;

    public X0() {
        this.f17807a = new TreeMap();
        this.f17808b = new TreeMap();
    }

    public X0(List list) {
        this();
        if (list != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                q(i10, (InterfaceC1858s4) list.get(i10));
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.P3
    public final InterfaceC1858s4 b(String str) {
        InterfaceC1858s4 interfaceC1858s4;
        if ("length".equals(str)) {
            return new C1839r2(Double.valueOf(i()));
        }
        return (!f(str) || (interfaceC1858s4 = (InterfaceC1858s4) this.f17808b.get(str)) == null) ? InterfaceC1858s4.f18327X2 : interfaceC1858s4;
    }

    @Override // com.google.android.gms.internal.measurement.P3
    public final void c(String str, InterfaceC1858s4 interfaceC1858s4) {
        TreeMap treeMap = this.f17808b;
        if (interfaceC1858s4 == null) {
            treeMap.remove(str);
        } else {
            treeMap.put(str, interfaceC1858s4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:101:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:103:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:106:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:107:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:109:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:112:0x01db  */
    /* JADX WARN: Code duplicated, block: B:113:0x01df  */
    /* JADX WARN: Code duplicated, block: B:115:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ec A[PHI: r3 r8
      0x01ec: PHI (r3v63 java.lang.String) = (r3v4 java.lang.String), (r3v64 java.lang.String) binds: [B:114:0x01e7, B:54:0x011a] A[DONT_GENERATE, DONT_INLINE]
      0x01ec: PHI (r8v19 java.lang.String) = (r8v1 java.lang.String), (r8v20 java.lang.String) binds: [B:114:0x01e7, B:54:0x011a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:119:0x020b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0213  */
    /* JADX WARN: Code duplicated, block: B:123:0x0219  */
    /* JADX WARN: Code duplicated, block: B:126:0x0228  */
    /* JADX WARN: Code duplicated, block: B:128:0x023a A[LOOP:0: B:124:0x0222->B:128:0x023a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:134:0x0258 A[LOOP:1: B:132:0x0252->B:134:0x0258, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:138:0x027c A[LOOP:2: B:136:0x0276->B:138:0x027c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:140:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:141:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:143:0x02be  */
    /* JADX WARN: Code duplicated, block: B:144:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:146:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:147:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:149:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:152:0x0306  */
    /* JADX WARN: Code duplicated, block: B:154:0x0326  */
    /* JADX WARN: Code duplicated, block: B:157:0x032f A[LOOP:3: B:155:0x0327->B:157:0x032f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:160:0x0347  */
    /* JADX WARN: Code duplicated, block: B:163:0x034e  */
    /* JADX WARN: Code duplicated, block: B:165:0x035c  */
    /* JADX WARN: Code duplicated, block: B:167:0x0362  */
    /* JADX WARN: Code duplicated, block: B:169:0x0368  */
    /* JADX WARN: Code duplicated, block: B:170:0x036d  */
    /* JADX WARN: Code duplicated, block: B:172:0x0379  */
    /* JADX WARN: Code duplicated, block: B:174:0x0386  */
    /* JADX WARN: Code duplicated, block: B:182:0x03ba A[ADDED_TO_REGION, LOOP:6: B:182:0x03ba->B:183:0x03bc, LOOP_START, PHI: r0
      0x03ba: PHI (r0v112 int) = (r0v111 int), (r0v113 int) binds: [B:151:0x0304, B:183:0x03bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:183:0x03bc A[LOOP:6: B:182:0x03ba->B:183:0x03bc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:185:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:187:0x03df  */
    /* JADX WARN: Code duplicated, block: B:189:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:191:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:192:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:197:0x041e A[LOOP:7: B:195:0x0418->B:197:0x041e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:198:0x042c  */
    /* JADX WARN: Code duplicated, block: B:200:0x0445  */
    /* JADX WARN: Code duplicated, block: B:203:0x044f  */
    /* JADX WARN: Code duplicated, block: B:206:0x045b  */
    /* JADX WARN: Code duplicated, block: B:211:0x049b  */
    /* JADX WARN: Code duplicated, block: B:213:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:215:0x04af  */
    /* JADX WARN: Code duplicated, block: B:216:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:218:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:219:0x04df  */
    /* JADX WARN: Code duplicated, block: B:222:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:224:0x0509  */
    /* JADX WARN: Code duplicated, block: B:225:0x050f  */
    /* JADX WARN: Code duplicated, block: B:229:0x051e A[LOOP:9: B:227:0x0519->B:229:0x051e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:230:0x052c  */
    /* JADX WARN: Code duplicated, block: B:233:0x053c  */
    /* JADX WARN: Code duplicated, block: B:234:0x0545  */
    /* JADX WARN: Code duplicated, block: B:236:0x0551  */
    /* JADX WARN: Code duplicated, block: B:239:0x0557  */
    /* JADX WARN: Code duplicated, block: B:241:0x055d  */
    /* JADX WARN: Code duplicated, block: B:243:0x056e  */
    /* JADX WARN: Code duplicated, block: B:247:0x057f  */
    /* JADX WARN: Code duplicated, block: B:248:0x058a  */
    /* JADX WARN: Code duplicated, block: B:249:0x0595  */
    /* JADX WARN: Code duplicated, block: B:251:0x059f  */
    /* JADX WARN: Code duplicated, block: B:254:0x05a9 A[LOOP:11: B:252:0x05a3->B:254:0x05a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:256:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:259:0x05db  */
    /* JADX WARN: Code duplicated, block: B:260:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:262:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:264:0x0605  */
    /* JADX WARN: Code duplicated, block: B:265:0x060c  */
    /* JADX WARN: Code duplicated, block: B:266:0x0614  */
    /* JADX WARN: Code duplicated, block: B:268:0x061a  */
    /* JADX WARN: Code duplicated, block: B:270:0x0628  */
    /* JADX WARN: Code duplicated, block: B:273:0x0644  */
    /* JADX WARN: Code duplicated, block: B:275:0x065e  */
    /* JADX WARN: Code duplicated, block: B:277:0x0668  */
    /* JADX WARN: Code duplicated, block: B:280:0x0679  */
    /* JADX WARN: Code duplicated, block: B:281:0x0680  */
    /* JADX WARN: Code duplicated, block: B:284:0x0687  */
    /* JADX WARN: Code duplicated, block: B:285:0x0692  */
    /* JADX WARN: Code duplicated, block: B:287:0x069e  */
    /* JADX WARN: Code duplicated, block: B:295:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:297:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:298:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:300:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:306:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:308:0x070b  */
    /* JADX WARN: Code duplicated, block: B:310:0x071b  */
    /* JADX WARN: Code duplicated, block: B:313:0x0731  */
    /* JADX WARN: Code duplicated, block: B:315:0x0752  */
    /* JADX WARN: Code duplicated, block: B:316:0x075d  */
    /* JADX WARN: Code duplicated, block: B:318:0x0763  */
    /* JADX WARN: Code duplicated, block: B:319:0x076b  */
    /* JADX WARN: Code duplicated, block: B:320:0x076d  */
    /* JADX WARN: Code duplicated, block: B:324:0x077a  */
    /* JADX WARN: Code duplicated, block: B:330:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:332:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:335:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:336:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:338:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:340:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:342:0x07fa  */
    /* JADX WARN: Code duplicated, block: B:343:0x0801  */
    /* JADX WARN: Code duplicated, block: B:346:0x081e A[LOOP:14: B:344:0x0818->B:346:0x081e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:347:0x0834  */
    /* JADX WARN: Code duplicated, block: B:349:0x083a  */
    /* JADX WARN: Code duplicated, block: B:351:0x0855  */
    /* JADX WARN: Code duplicated, block: B:354:0x085d  */
    /* JADX WARN: Code duplicated, block: B:357:0x0873  */
    /* JADX WARN: Code duplicated, block: B:359:0x0879  */
    /* JADX WARN: Code duplicated, block: B:361:0x0889  */
    /* JADX WARN: Code duplicated, block: B:364:0x0893  */
    /* JADX WARN: Code duplicated, block: B:366:0x08a3  */
    /* JADX WARN: Code duplicated, block: B:371:0x08b7 A[LOOP:16: B:369:0x08b1->B:371:0x08b7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:378:0x0242 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:383:0x03b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:384:0x0397 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:389:0x038e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:401:0x0578 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:415:0x08d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:0x08ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:417:0x08ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:421:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:422:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:423:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:424:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:425:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:426:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:427:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:428:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:430:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:431:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:432:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:433:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:434:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:435:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:436:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:437:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0118  */
    /* JADX WARN: Code duplicated, block: B:54:0x011a A[PHI: r3
      0x011a: PHI (r3v64 java.lang.String) = 
      (r3v5 java.lang.String)
      (r3v6 java.lang.String)
      (r3v8 java.lang.String)
      (r3v10 java.lang.String)
      (r3v11 java.lang.String)
      (r3v13 java.lang.String)
      (r3v14 java.lang.String)
      (r3v15 java.lang.String)
      (r3v16 java.lang.String)
      (r3v17 java.lang.String)
      (r3v18 java.lang.String)
      (r3v19 java.lang.String)
      (r3v20 java.lang.String)
      (r3v21 java.lang.String)
      (r3v23 java.lang.String)
      (r3v24 java.lang.String)
      (r3v25 java.lang.String)
      (r3v26 java.lang.String)
      (r3v28 java.lang.String)
      (r3v65 java.lang.String)
     binds: [B:111:0x01d9, B:108:0x01cb, B:437:?, B:436:?, B:435:?, B:434:?, B:433:?, B:432:?, B:431:?, B:430:?, B:429:?, B:428:?, B:427:?, B:426:?, B:425:?, B:424:?, B:423:?, B:422:?, B:421:?, B:53:0x0118] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x011e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0124  */
    /* JADX WARN: Code duplicated, block: B:59:0x012b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0131  */
    /* JADX WARN: Code duplicated, block: B:62:0x0134  */
    /* JADX WARN: Code duplicated, block: B:64:0x013a  */
    /* JADX WARN: Code duplicated, block: B:65:0x013d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0143  */
    /* JADX WARN: Code duplicated, block: B:68:0x0146  */
    /* JADX WARN: Code duplicated, block: B:70:0x014c  */
    /* JADX WARN: Code duplicated, block: B:71:0x014f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0155  */
    /* JADX WARN: Code duplicated, block: B:74:0x015c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0162  */
    /* JADX WARN: Code duplicated, block: B:77:0x0165  */
    /* JADX WARN: Code duplicated, block: B:79:0x016b  */
    /* JADX WARN: Code duplicated, block: B:80:0x016e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0174  */
    /* JADX WARN: Code duplicated, block: B:83:0x0177  */
    /* JADX WARN: Code duplicated, block: B:85:0x017d  */
    /* JADX WARN: Code duplicated, block: B:86:0x017f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0185  */
    /* JADX WARN: Code duplicated, block: B:89:0x0188  */
    /* JADX WARN: Code duplicated, block: B:91:0x018e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0190  */
    /* JADX WARN: Code duplicated, block: B:94:0x0196  */
    /* JADX WARN: Code duplicated, block: B:95:0x0199  */
    /* JADX WARN: Code duplicated, block: B:97:0x019f  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a1  */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x086f, code lost:
    
        if (com.google.android.gms.internal.measurement.C1969yd.d(r27, r29, (com.google.android.gms.internal.measurement.C1841r4) r0, java.lang.Boolean.FALSE, java.lang.Boolean.TRUE).i() != i()) goto L202;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v81, types: [com.google.android.gms.internal.measurement.s4] */
    /* JADX WARN: Type inference failed for: r28v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.measurement.X0] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v34, types: [com.google.android.gms.internal.measurement.r2] */
    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.internal.measurement.InterfaceC1858s4 d(java.lang.String r28, com.google.android.gms.internal.measurement.P6 r29, java.util.ArrayList r30) {
        /*
            Method dump skipped, instruction units count: 2394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.X0.d(java.lang.String, com.google.android.gms.internal.measurement.P6, java.util.ArrayList):com.google.android.gms.internal.measurement.s4");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof X0)) {
            return false;
        }
        X0 x10 = (X0) obj;
        if (i() != x10.i()) {
            return false;
        }
        TreeMap treeMap = this.f17807a;
        if (treeMap.isEmpty()) {
            return x10.f17807a.isEmpty();
        }
        for (int iIntValue = ((Integer) treeMap.firstKey()).intValue(); iIntValue <= ((Integer) treeMap.lastKey()).intValue(); iIntValue++) {
            if (!p(iIntValue).equals(x10.p(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.P3
    public final boolean f(String str) {
        return "length".equals(str) || this.f17808b.containsKey(str);
    }

    public final List g() {
        ArrayList arrayList = new ArrayList(i());
        for (int i10 = 0; i10 < i(); i10++) {
            arrayList.add(p(i10));
        }
        return arrayList;
    }

    public final Iterator h() {
        return this.f17807a.keySet().iterator();
    }

    public final int hashCode() {
        return this.f17807a.hashCode() * 31;
    }

    public final int i() {
        TreeMap treeMap = this.f17807a;
        if (treeMap.isEmpty()) {
            return 0;
        }
        return ((Integer) treeMap.lastKey()).intValue() + 1;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new B0(this);
    }

    public final InterfaceC1858s4 p(int i10) {
        InterfaceC1858s4 interfaceC1858s4;
        if (i10 < i()) {
            return (!s(i10) || (interfaceC1858s4 = (InterfaceC1858s4) this.f17807a.get(Integer.valueOf(i10))) == null) ? InterfaceC1858s4.f18327X2 : interfaceC1858s4;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    public final void q(int i10, InterfaceC1858s4 interfaceC1858s4) {
        if (i10 > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(p183l7.h.i(new StringBuilder(String.valueOf(i10).length() + 21), "Out of bounds index: ", i10));
        }
        TreeMap treeMap = this.f17807a;
        if (interfaceC1858s4 == null) {
            treeMap.remove(Integer.valueOf(i10));
        } else {
            treeMap.put(Integer.valueOf(i10), interfaceC1858s4);
        }
    }

    public final boolean s(int i10) {
        if (i10 >= 0) {
            TreeMap treeMap = this.f17807a;
            if (i10 <= ((Integer) treeMap.lastKey()).intValue()) {
                return treeMap.containsKey(Integer.valueOf(i10));
            }
        }
        throw new IndexOutOfBoundsException(p183l7.h.i(new StringBuilder(String.valueOf(i10).length() + 21), "Out of bounds index: ", i10));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final InterfaceC1858s4 t() {
        X0 x10 = new X0();
        for (Map.Entry entry : this.f17807a.entrySet()) {
            boolean z10 = entry.getValue() instanceof P3;
            TreeMap treeMap = x10.f17807a;
            if (z10) {
                treeMap.put((Integer) entry.getKey(), (InterfaceC1858s4) entry.getValue());
            } else {
                treeMap.put((Integer) entry.getKey(), ((InterfaceC1858s4) entry.getValue()).t());
            }
        }
        return x10;
    }

    public final String toString() {
        return w(",");
    }

    public final void v(int i10) {
        TreeMap treeMap = this.f17807a;
        int iIntValue = ((Integer) treeMap.lastKey()).intValue();
        if (i10 > iIntValue || i10 < 0) {
            return;
        }
        treeMap.remove(Integer.valueOf(i10));
        if (i10 == iIntValue) {
            int i11 = i10 - 1;
            Integer numValueOf = Integer.valueOf(i11);
            if (treeMap.containsKey(numValueOf) || i11 < 0) {
                return;
            }
            treeMap.put(numValueOf, InterfaceC1858s4.f18327X2);
            return;
        }
        while (true) {
            i10++;
            if (i10 > ((Integer) treeMap.lastKey()).intValue()) {
                return;
            }
            Integer numValueOf2 = Integer.valueOf(i10);
            InterfaceC1858s4 interfaceC1858s4 = (InterfaceC1858s4) treeMap.get(numValueOf2);
            if (interfaceC1858s4 != null) {
                treeMap.put(Integer.valueOf(i10 - 1), interfaceC1858s4);
                treeMap.remove(numValueOf2);
            }
        }
    }

    public final String w(String str) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        if (!this.f17807a.isEmpty()) {
            int i10 = 0;
            while (true) {
                str2 = str == null ? "" : str;
                if (i10 >= i()) {
                    break;
                }
                InterfaceC1858s4 interfaceC1858s4P = p(i10);
                sb2.append(str2);
                if (!(interfaceC1858s4P instanceof C1943x4) && !(interfaceC1858s4P instanceof C1825q4)) {
                    sb2.append(interfaceC1858s4P.zzc());
                }
                i10++;
            }
            sb2.delete(0, str2.length());
        }
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final String zzc() {
        return w(",");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final Double zzd() {
        TreeMap treeMap = this.f17807a;
        if (treeMap.size() == 1) {
            return p(0).zzd();
        }
        return treeMap.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final Boolean zze() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final Iterator zzf() {
        return new Z(this, this.f17807a.keySet().iterator(), this.f17808b.keySet().iterator());
    }
}
