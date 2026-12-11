package X2;

import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class G4 {
    public static m3.j a(m3.j jVar) {
        return !(jVar instanceof m3.l) ? jVar instanceof m3.k ? jVar : jVar instanceof Serializable ? new m3.k(jVar) : new m3.l(jVar) : jVar;
    }
}
