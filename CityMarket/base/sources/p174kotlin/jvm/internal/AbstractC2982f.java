package p174kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import p174kotlin.reflect.KParameter;
import p174kotlin.reflect.KVisibility;
import p174kotlin.reflect.b;
import p174kotlin.reflect.f;
import p174kotlin.reflect.n;
import p174kotlin.reflect.o;

/* JADX INFO: renamed from: kotlin.jvm.internal.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CallableReference.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2982f implements b, Serializable {
    public static final Object NO_RECEIVER = a.f31249a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient b reflected;
    private final String signature;

    /* JADX INFO: renamed from: kotlin.jvm.internal.f$a */
    /* JADX INFO: compiled from: CallableReference.java */
    public static class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f31249a = new a();

        private a() {
        }
    }

    public AbstractC2982f() {
        this(NO_RECEIVER);
    }

    public AbstractC2982f(Object obj) {
        this(obj, null, null, null, false);
    }

    public AbstractC2982f(Object obj, Class cls, String str, String str2, boolean z10) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z10;
    }

    @Override // p174kotlin.reflect.b
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // p174kotlin.reflect.b
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public b compute() {
        b bVar = this.reflected;
        if (bVar != null) {
            return bVar;
        }
        b bVarComputeReflected = computeReflected();
        this.reflected = bVarComputeReflected;
        return bVarComputeReflected;
    }

    public abstract b computeReflected();

    @Override // p174kotlin.reflect.a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // p174kotlin.reflect.b
    /* JADX INFO: renamed from: getName */
    public String getF31306h() {
        return this.name;
    }

    public f getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? J.f31221a.c(cls) : J.f31221a.b(cls);
    }

    @Override // p174kotlin.reflect.b
    public List<KParameter> getParameters() {
        return getReflected().getParameters();
    }

    public b getReflected() {
        b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute;
        }
        throw new p188ld.b();
    }

    @Override // p174kotlin.reflect.b
    public n getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // p174kotlin.reflect.b
    public List<o> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // p174kotlin.reflect.b
    public KVisibility getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // p174kotlin.reflect.b
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // p174kotlin.reflect.b
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // p174kotlin.reflect.b
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // p174kotlin.reflect.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }
}
