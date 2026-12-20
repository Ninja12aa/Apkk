package p107gc;

import p183l7.i;

/* JADX INFO: renamed from: gc.i4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2753i4 extends C2711b4 {
    public C2753i4(int i10, M m10) {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10 > 0 ? i.h("The expected key length is ", i10, " bits") : "Unexpected key length");
        if (m10 != null) {
            str = " (for " + m10 + " algorithm)";
        } else {
            str = "";
        }
        sb2.append(str);
        super(sb2.toString());
    }

    public C2753i4(String str) {
        super(str);
    }
}
