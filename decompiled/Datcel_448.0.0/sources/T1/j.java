package T1;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
import x.C1427e;

/* loaded from: classes.dex */
public final class j extends k {

    /* renamed from: a, reason: collision with root package name */
    public final Matrix f6459a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f6460b;

    /* renamed from: c, reason: collision with root package name */
    public float f6461c;

    /* renamed from: d, reason: collision with root package name */
    public float f6462d;

    /* renamed from: e, reason: collision with root package name */
    public float f6463e;

    /* renamed from: f, reason: collision with root package name */
    public float f6464f;

    /* renamed from: g, reason: collision with root package name */
    public float f6465g;

    /* renamed from: h, reason: collision with root package name */
    public float f6466h;

    /* renamed from: i, reason: collision with root package name */
    public float f6467i;

    /* renamed from: j, reason: collision with root package name */
    public final Matrix f6468j;

    /* renamed from: k, reason: collision with root package name */
    public String f6469k;

    public j() {
        this.f6459a = new Matrix();
        this.f6460b = new ArrayList();
        this.f6461c = 0.0f;
        this.f6462d = 0.0f;
        this.f6463e = 0.0f;
        this.f6464f = 1.0f;
        this.f6465g = 1.0f;
        this.f6466h = 0.0f;
        this.f6467i = 0.0f;
        this.f6468j = new Matrix();
        this.f6469k = null;
    }

    @Override // T1.k
    public final boolean a() {
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f6460b;
            if (i9 >= arrayList.size()) {
                return false;
            }
            if (((k) arrayList.get(i9)).a()) {
                return true;
            }
            i9++;
        }
    }

    @Override // T1.k
    public final boolean b(int[] iArr) {
        int i9 = 0;
        boolean z8 = false;
        while (true) {
            ArrayList arrayList = this.f6460b;
            if (i9 >= arrayList.size()) {
                return z8;
            }
            z8 |= ((k) arrayList.get(i9)).b(iArr);
            i9++;
        }
    }

    public final void c() {
        Matrix matrix = this.f6468j;
        matrix.reset();
        matrix.postTranslate(-this.f6462d, -this.f6463e);
        matrix.postScale(this.f6464f, this.f6465g);
        matrix.postRotate(this.f6461c, 0.0f, 0.0f);
        matrix.postTranslate(this.f6466h + this.f6462d, this.f6467i + this.f6463e);
    }

    public String getGroupName() {
        return this.f6469k;
    }

    public Matrix getLocalMatrix() {
        return this.f6468j;
    }

    public float getPivotX() {
        return this.f6462d;
    }

    public float getPivotY() {
        return this.f6463e;
    }

    public float getRotation() {
        return this.f6461c;
    }

    public float getScaleX() {
        return this.f6464f;
    }

    public float getScaleY() {
        return this.f6465g;
    }

    public float getTranslateX() {
        return this.f6466h;
    }

    public float getTranslateY() {
        return this.f6467i;
    }

    public void setPivotX(float f9) {
        if (f9 != this.f6462d) {
            this.f6462d = f9;
            c();
        }
    }

    public void setPivotY(float f9) {
        if (f9 != this.f6463e) {
            this.f6463e = f9;
            c();
        }
    }

    public void setRotation(float f9) {
        if (f9 != this.f6461c) {
            this.f6461c = f9;
            c();
        }
    }

    public void setScaleX(float f9) {
        if (f9 != this.f6464f) {
            this.f6464f = f9;
            c();
        }
    }

    public void setScaleY(float f9) {
        if (f9 != this.f6465g) {
            this.f6465g = f9;
            c();
        }
    }

    public void setTranslateX(float f9) {
        if (f9 != this.f6466h) {
            this.f6466h = f9;
            c();
        }
    }

    public void setTranslateY(float f9) {
        if (f9 != this.f6467i) {
            this.f6467i = f9;
            c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j(j jVar, C1427e c1427e) {
        h hVar;
        this.f6459a = new Matrix();
        this.f6460b = new ArrayList();
        this.f6461c = 0.0f;
        this.f6462d = 0.0f;
        this.f6463e = 0.0f;
        this.f6464f = 1.0f;
        this.f6465g = 1.0f;
        this.f6466h = 0.0f;
        this.f6467i = 0.0f;
        Matrix matrix = new Matrix();
        this.f6468j = matrix;
        this.f6469k = null;
        this.f6461c = jVar.f6461c;
        this.f6462d = jVar.f6462d;
        this.f6463e = jVar.f6463e;
        this.f6464f = jVar.f6464f;
        this.f6465g = jVar.f6465g;
        this.f6466h = jVar.f6466h;
        this.f6467i = jVar.f6467i;
        String str = jVar.f6469k;
        this.f6469k = str;
        if (str != null) {
            c1427e.put(str, this);
        }
        matrix.set(jVar.f6468j);
        ArrayList arrayList = jVar.f6460b;
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            Object obj = arrayList.get(i9);
            if (obj instanceof j) {
                this.f6460b.add(new j((j) obj, c1427e));
            } else {
                if (obj instanceof i) {
                    i iVar = (i) obj;
                    i iVar2 = new i(iVar);
                    iVar2.f6451e = 0.0f;
                    iVar2.f6453g = 1.0f;
                    iVar2.f6454h = 1.0f;
                    iVar2.f6455i = 0.0f;
                    iVar2.f6456j = 1.0f;
                    iVar2.f6457k = 0.0f;
                    iVar2.l = Paint.Cap.BUTT;
                    iVar2.m = Paint.Join.MITER;
                    iVar2.f6458n = 4.0f;
                    iVar2.f6450d = iVar.f6450d;
                    iVar2.f6451e = iVar.f6451e;
                    iVar2.f6453g = iVar.f6453g;
                    iVar2.f6452f = iVar.f6452f;
                    iVar2.f6472c = iVar.f6472c;
                    iVar2.f6454h = iVar.f6454h;
                    iVar2.f6455i = iVar.f6455i;
                    iVar2.f6456j = iVar.f6456j;
                    iVar2.f6457k = iVar.f6457k;
                    iVar2.l = iVar.l;
                    iVar2.m = iVar.m;
                    iVar2.f6458n = iVar.f6458n;
                    hVar = iVar2;
                } else if (obj instanceof h) {
                    hVar = new h((h) obj);
                } else {
                    throw new IllegalStateException("Unknown object in the tree!");
                }
                this.f6460b.add(hVar);
                Object obj2 = hVar.f6471b;
                if (obj2 != null) {
                    c1427e.put(obj2, hVar);
                }
            }
        }
    }
}
