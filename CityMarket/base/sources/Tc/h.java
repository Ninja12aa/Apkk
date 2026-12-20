package Tc;

import java.util.ArrayList;

/* JADX INFO: compiled from: LinkedArrayList.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f8198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f8199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile int f8200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8201e;

    public h(int i10) {
        this.f8197a = i10;
    }

    public final void a(Object obj) {
        if (this.f8200d == 0) {
            Object[] objArr = new Object[this.f8197a + 1];
            this.f8198b = objArr;
            this.f8199c = objArr;
            objArr[0] = obj;
            this.f8201e = 1;
            this.f8200d = 1;
            return;
        }
        int i10 = this.f8201e;
        int i11 = this.f8197a;
        if (i10 != i11) {
            this.f8199c[i10] = obj;
            this.f8201e = i10 + 1;
            this.f8200d++;
        } else {
            Object[] objArr2 = new Object[i11 + 1];
            objArr2[0] = obj;
            this.f8199c[i11] = objArr2;
            this.f8199c = objArr2;
            this.f8201e = 1;
            this.f8200d++;
        }
    }

    public final String toString() {
        int i10 = this.f8197a;
        int i11 = this.f8200d;
        ArrayList arrayList = new ArrayList(i11 + 1);
        Object[] objArr = this.f8198b;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            arrayList.add(objArr[i13]);
            i12++;
            i13++;
            if (i13 == i10) {
                objArr = (Object[]) objArr[i10];
                i13 = 0;
            }
        }
        return arrayList.toString();
    }
}
