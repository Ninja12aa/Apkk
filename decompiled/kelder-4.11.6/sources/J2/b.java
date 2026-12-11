package J2;

import java.util.Comparator;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Comparator {

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ b f2160T = new b(0);

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ b f2161U = new b(4);

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f2162S;

    public /* synthetic */ b(int i5) {
        this.f2162S = i5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        if (r0 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0035, code lost:
    
        if (r0 != false) goto L20;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int compare(java.lang.Object r6, java.lang.Object r7) {
        /*
            r5 = this;
            int r0 = r5.f2162S
            switch(r0) {
                case 0: goto L6c;
                case 1: goto L57;
                case 2: goto L4d;
                case 3: goto L16;
                default: goto L5;
            }
        L5:
            java.lang.Long r7 = (java.lang.Long) r7
            java.lang.Long r6 = (java.lang.Long) r6
            long r0 = r6.longValue()
            long r6 = r7.longValue()
            int r6 = java.lang.Long.compare(r0, r6)
            return r6
        L16:
            a1.g r6 = (a1.C0608g) r6
            a1.g r7 = (a1.C0608g) r7
            androidx.recyclerview.widget.RecyclerView r0 = r6.f5199d
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L22
            r3 = r2
            goto L23
        L22:
            r3 = r1
        L23:
            androidx.recyclerview.widget.RecyclerView r4 = r7.f5199d
            if (r4 != 0) goto L29
            r4 = r2
            goto L2a
        L29:
            r4 = r1
        L2a:
            if (r3 == r4) goto L2f
            if (r0 != 0) goto L37
            goto L39
        L2f:
            boolean r0 = r6.f5196a
            boolean r3 = r7.f5196a
            if (r0 == r3) goto L3b
            if (r0 == 0) goto L39
        L37:
            r1 = -1
            goto L4c
        L39:
            r1 = r2
            goto L4c
        L3b:
            int r0 = r7.f5197b
            int r2 = r6.f5197b
            int r0 = r0 - r2
            if (r0 == 0) goto L44
            r1 = r0
            goto L4c
        L44:
            int r6 = r6.f5198c
            int r7 = r7.f5198c
            int r6 = r6 - r7
            if (r6 == 0) goto L4c
            r1 = r6
        L4c:
            return r1
        L4d:
            V3.e r6 = (V3.e) r6
            V3.e r7 = (V3.e) r7
            int r6 = r6.f3548d
            int r7 = r7.f3548d
            int r6 = r6 - r7
            return r6
        L57:
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r6 = r6.getValue()
            java.lang.Integer r6 = (java.lang.Integer) r6
            java.lang.Object r7 = r7.getValue()
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r6.compareTo(r7)
            return r6
        L6c:
            C2.d r7 = (C2.d) r7
            C2.d r6 = (C2.d) r6
            java.lang.String r0 = r6.f814S
            java.lang.String r1 = r7.f814S
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L83
            java.lang.String r6 = r6.f814S
            java.lang.String r7 = r7.f814S
            int r6 = r6.compareTo(r7)
            goto L8f
        L83:
            long r0 = r6.a()
            long r6 = r7.a()
            int r6 = java.lang.Long.compare(r0, r6)
        L8f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: J2.b.compare(java.lang.Object, java.lang.Object):int");
    }
}
