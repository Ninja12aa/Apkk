package s8;

import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class f implements q8.b, Serializable {
    private static final long serialVersionUID = 7535258609338176893L;

    public Object readResolve() {
        return q8.d.c("NOP");
    }
}
