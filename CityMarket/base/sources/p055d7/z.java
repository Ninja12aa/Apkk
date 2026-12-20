package p055d7;

import V6.m;
import com.google.crypto.tink.d;

/* JADX INFO: compiled from: ParametersSerializer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class z<ParametersT extends m> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<ParametersT> f26560a;

    /* JADX INFO: compiled from: ParametersSerializer.java */
    public interface a<ParametersT extends m> {
        d d(ParametersT parameterst);
    }

    private z(Class<ParametersT> cls, Class<d> cls2) {
        this.f26560a = cls;
    }

    public /* synthetic */ z(Class cls, Class cls2, int i10) {
        this(cls, cls2);
    }

    public static y a(a aVar, Class cls) {
        return new y(cls, d.class, aVar);
    }

    public abstract d b(ParametersT parameterst);
}
