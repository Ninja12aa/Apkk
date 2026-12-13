package V5;

/* loaded from: classes.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public final float f7104a;

    /* renamed from: b, reason: collision with root package name */
    public final float f7105b;

    public o(float f9, float f10) {
        this.f7104a = f9;
        this.f7105b = f10;
    }

    public static float a(o oVar, o oVar2) {
        float f9 = oVar.f7104a - oVar2.f7104a;
        float f10 = oVar.f7105b - oVar2.f7105b;
        return (float) Math.sqrt((f10 * f10) + (f9 * f9));
    }

    public static void b(o[] oVarArr) {
        o oVar;
        o oVar2;
        o oVar3;
        float a2 = a(oVarArr[0], oVarArr[1]);
        float a4 = a(oVarArr[1], oVarArr[2]);
        float a6 = a(oVarArr[0], oVarArr[2]);
        if (a4 >= a2 && a4 >= a6) {
            oVar = oVarArr[0];
            oVar2 = oVarArr[1];
            oVar3 = oVarArr[2];
        } else if (a6 < a4 || a6 < a2) {
            oVar = oVarArr[2];
            oVar2 = oVarArr[0];
            oVar3 = oVarArr[1];
        } else {
            oVar = oVarArr[1];
            oVar2 = oVarArr[0];
            oVar3 = oVarArr[2];
        }
        float f9 = oVar.f7104a;
        float f10 = oVar3.f7104a - f9;
        float f11 = oVar2.f7105b;
        float f12 = oVar.f7105b;
        if (((f11 - f12) * f10) - ((oVar2.f7104a - f9) * (oVar3.f7105b - f12)) < 0.0f) {
            o oVar4 = oVar3;
            oVar3 = oVar2;
            oVar2 = oVar4;
        }
        oVarArr[0] = oVar2;
        oVarArr[1] = oVar;
        oVarArr[2] = oVar3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f7104a == oVar.f7104a && this.f7105b == oVar.f7105b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f7105b) + (Float.floatToIntBits(this.f7104a) * 31);
    }

    public final String toString() {
        return "(" + this.f7104a + ',' + this.f7105b + ')';
    }
}
