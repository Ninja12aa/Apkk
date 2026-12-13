package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class c implements N7.b, Serializable {
    public static final Object NO_RECEIVER = b.f13722a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient N7.b reflected;
    private final String signature;

    public c(Object obj, Class cls, String str, String str2, boolean z8) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z8;
    }

    @Override // N7.b
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // N7.b
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public N7.b compute() {
        N7.b bVar = this.reflected;
        if (bVar != null) {
            return bVar;
        }
        N7.b computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public abstract N7.b computeReflected();

    @Override // N7.a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // N7.b
    public String getName() {
        return this.name;
    }

    public N7.d getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return s.a(cls);
        }
        s.f13731a.getClass();
        return new m(cls);
    }

    @Override // N7.b
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract N7.b getReflected();

    @Override // N7.b
    public N7.h getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // N7.b
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // N7.b
    public N7.i getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // N7.b
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // N7.b
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // N7.b
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
