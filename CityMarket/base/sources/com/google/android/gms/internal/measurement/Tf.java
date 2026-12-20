package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Tf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f17725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rf f17726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rf f17727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17730f;

    private Tf(int[] iArr) {
        this.f17725a = iArr;
        Rf rf = new Rf(-1, -1, null);
        this.f17726b = rf;
        this.f17727c = rf;
    }

    public static Tf a(int[] iArr) {
        Tf tf = new Tf(iArr);
        for (int i10 = 0; i10 < iArr.length; i10++) {
            tf.f17730f++;
            int[] iArr2 = tf.f17725a;
            int i11 = iArr2[i10];
            while (true) {
                Rf rf = null;
                while (true) {
                    if (tf.f17730f <= 0) {
                        break;
                    }
                    if (tf.f17729e == 0) {
                        break;
                    }
                    int i12 = ((Rf) tf.f17727c.f17679d.get(Integer.valueOf(iArr2[tf.f17728d]))).f17676a;
                    int i13 = tf.f17729e;
                    if (iArr2[i12 + i13] == i11) {
                        if (rf != null) {
                            rf.f17678c = tf.f17727c;
                        }
                        tf.f17729e = i13 + 1;
                        tf.b();
                        break;
                    }
                    Rf rf2 = (Rf) tf.f17727c.f17679d.get(Integer.valueOf(iArr2[tf.f17728d]));
                    int i14 = rf2.f17676a;
                    Rf rf3 = new Rf(i14, (tf.f17729e + i14) - 1, null);
                    tf.f17727c.f17679d.put(Integer.valueOf(iArr2[tf.f17728d]), rf3);
                    HashMap map = rf3.f17679d;
                    int i15 = rf3.f17677b + 1;
                    map.put(Integer.valueOf(iArr2[i15]), rf2);
                    rf2.f17676a = i15;
                    if (rf != null) {
                        rf.f17678c = rf3;
                    }
                    map.put(Integer.valueOf(i11), new Rf(i10, 1073741824, null));
                    tf.f17730f--;
                    tf.c();
                    rf = rf3;
                }
                HashMap map2 = tf.f17727c.f17679d;
                Integer numValueOf = Integer.valueOf(i11);
                if (map2.containsKey(numValueOf)) {
                    if (rf != null) {
                        rf.f17678c = tf.f17727c;
                    }
                    tf.f17728d = i10;
                    tf.f17729e++;
                    tf.b();
                    break;
                }
                tf.f17727c.f17679d.put(numValueOf, new Rf(i10, 1073741824, null));
                if (rf != null) {
                    rf.f17678c = tf.f17727c;
                }
                tf.f17730f--;
                tf.c();
            }
        }
        return tf;
    }

    public final void b() {
        if (this.f17729e == 0) {
            return;
        }
        HashMap map = this.f17727c.f17679d;
        int i10 = this.f17728d;
        int[] iArr = this.f17725a;
        Rf rf = (Rf) map.get(Integer.valueOf(iArr[i10]));
        while (true) {
            int i11 = (rf.f17677b - rf.f17676a) + 1;
            int i12 = this.f17729e;
            if (i11 > i12) {
                return;
            }
            int i13 = this.f17728d + i11;
            this.f17728d = i13;
            this.f17727c = rf;
            int i14 = i12 - i11;
            this.f17729e = i14;
            if (i14 > 0) {
                rf = (Rf) rf.f17679d.get(Integer.valueOf(iArr[i13]));
            }
        }
    }

    public final void c() {
        Rf rf = this.f17727c.f17678c;
        if (rf != null) {
            this.f17727c = rf;
        } else {
            this.f17727c = this.f17726b;
            int i10 = this.f17729e;
            if (i10 > 0) {
                this.f17729e = i10 - 1;
            }
            if (this.f17730f > 0) {
                this.f17728d++;
            }
        }
        b();
    }

    public final void d(Rf rf, StringBuilder sb2) {
        for (Rf rf2 : rf.f17679d.values()) {
            sb2.append("  ");
            sb2.append(rf);
            sb2.append(" -> ");
            sb2.append(rf2);
            sb2.append(" [label=\"");
            int i10 = rf2.f17676a;
            int i11 = rf2.f17677b + 1;
            int[] iArr = this.f17725a;
            sb2.append(Arrays.toString(Arrays.copyOfRange(iArr, i10, Math.min(iArr.length, i11))));
            sb2.append("\"]\n");
            d(rf2, sb2);
        }
    }

    public final boolean e(int i10, int i11, int i12, int i13) {
        if (i10 >= 0 && i12 >= 0) {
            int[] iArr = this.f17725a;
            int length = iArr.length;
            int iMin = Math.min(length, i11);
            if (iMin - i10 == Math.min(length, i13) - i12) {
                for (int i14 = i10; i14 <= iMin; i14++) {
                    if (iArr[i14] != iArr[(i12 + i14) - i10]) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("digraph {\n");
        d(this.f17726b, sb2);
        sb2.append('}');
        return sb2.toString();
    }
}
