package G5;

import java.io.Serializable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class j implements f, Serializable {
    private final int arity;

    public j(int i6) {
        this.arity = i6;
    }

    @Override // G5.f
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        q.f1132a.getClass();
        String obj = getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            obj = obj.substring(21);
        }
        i.e("renderLambdaToString(...)", obj);
        return obj;
    }
}
