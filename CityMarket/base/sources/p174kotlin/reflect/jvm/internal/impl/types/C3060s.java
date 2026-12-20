package p174kotlin.reflect.jvm.internal.impl.types;

import Td.i;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p394yd.InterfaceC3364b;
import p394yd.W;
import p394yd.Y;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassTypeConstructorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class C3060s extends AbstractC3037b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC3364b f32833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<Y> f32834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Collection<P> f32835e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3060s(@NotNull InterfaceC3364b interfaceC3364b, @NotNull List<? extends Y> list, @NotNull Collection<P> collection, @NotNull n nVar) {
        super(nVar);
        if (interfaceC3364b == null) {
            j(0);
            throw null;
        }
        if (list == null) {
            j(1);
            throw null;
        }
        if (collection == null) {
            j(2);
            throw null;
        }
        if (nVar == null) {
            j(3);
            throw null;
        }
        this.f32833c = interfaceC3364b;
        this.f32834d = Collections.unmodifiableList(new ArrayList(list));
        this.f32835e = Collections.unmodifiableCollection(collection);
    }

    public static /* synthetic */ void j(int i10) {
        String str = (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = Constants.PARAMETERS;
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getParameters";
        } else if (i10 == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i10 == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i10 != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3056n
    @NotNull
    public final Collection<P> c() {
        Collection<P> collection = this.f32835e;
        if (collection != null) {
            return collection;
        }
        j(6);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3056n
    @NotNull
    public final W f() {
        W.a aVar = W.a.f38020a;
        if (aVar != null) {
            return aVar;
        }
        j(7);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    @NotNull
    public final List<Y> getParameters() {
        List<Y> list = this.f32834d;
        if (list != null) {
            return list;
        }
        j(4);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3037b, p174kotlin.reflect.jvm.internal.impl.types.p0
    @NotNull
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final InterfaceC3364b q() {
        InterfaceC3364b interfaceC3364b = this.f32833c;
        if (interfaceC3364b != null) {
            return interfaceC3364b;
        }
        j(5);
        throw null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    public final boolean r() {
        return true;
    }

    public final String toString() {
        return i.g(this.f32833c).f32394a;
    }
}
