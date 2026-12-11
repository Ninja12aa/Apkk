package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class c implements Y4.b, Serializable {
    public static final Object NO_RECEIVER = b.f10551S;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient Y4.b reflected;
    private final String signature;

    public c(Object obj, Class cls, String str, String str2, boolean z2) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z2;
    }

    @Override // Y4.b
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // Y4.b
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public Y4.b compute() {
        Y4.b bVar = this.reflected;
        if (bVar != null) {
            return bVar;
        }
        Y4.b computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public abstract Y4.b computeReflected();

    @Override // Y4.a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public Y4.d getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return v.a(cls);
        }
        v.f10559a.getClass();
        return new n(cls);
    }

    @Override // Y4.b
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract Y4.b getReflected();

    @Override // Y4.b
    public Y4.k getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // Y4.b
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // Y4.b
    public Y4.l getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // Y4.b
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // Y4.b
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // Y4.b
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // Y4.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }
}
