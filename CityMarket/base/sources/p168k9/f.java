package p168k9;

import S9.a;
import java.lang.reflect.Constructor;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServiceRegistration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0013\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lk9/f;", "T", "Lk9/d;", "Ljava/lang/Class;", "clazz", "<init>", "(Ljava/lang/Class;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class f<T> extends d<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Class<?> f31080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public T f31081c;

    public f(@NotNull Class<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.f31080b = clazz;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p168k9.d
    @Nullable
    public final Object b(@NotNull c provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        T t10 = this.f31081c;
        if (t10 != null) {
            return t10;
        }
        Constructor<?>[] constructors = this.f31080b.getConstructors();
        Intrinsics.checkNotNullExpressionValue(constructors, "getConstructors(...)");
        loop0: for (Constructor<?> constructor : constructors) {
            Intrinsics.c(constructor);
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            Intrinsics.checkNotNullExpressionValue(genericParameterTypes, "getGenericParameterTypes(...)");
            int length = genericParameterTypes.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    ArrayList arrayList = new ArrayList();
                    Type[] genericParameterTypes2 = constructor.getGenericParameterTypes();
                    Intrinsics.checkNotNullExpressionValue(genericParameterTypes2, "getGenericParameterTypes(...)");
                    for (Type type : genericParameterTypes2) {
                        if (type instanceof ParameterizedType) {
                            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                            Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
                            Type type2 = (Type) C2978n.v(actualTypeArguments);
                            if (type2 instanceof WildcardType) {
                                Type[] upperBounds = ((WildcardType) type2).getUpperBounds();
                                Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
                                Type type3 = (Type) C2978n.u(upperBounds);
                                if (type3 instanceof Class) {
                                    arrayList.add(provider.a((Class) type3));
                                } else {
                                    arrayList.add(null);
                                }
                            } else if (type2 instanceof Class) {
                                arrayList.add(provider.a((Class) type2));
                            } else {
                                arrayList.add(null);
                            }
                        } else if (type instanceof Class) {
                            arrayList.add(provider.g((Class) type));
                        } else {
                            arrayList.add(null);
                        }
                    }
                    Object[] array = arrayList.toArray(new Object[0]);
                    this.f31081c = (T) constructor.newInstance(Arrays.copyOf(array, array.length));
                    break loop0;
                }
                Type type4 = genericParameterTypes[i10];
                if (!(type4 instanceof ParameterizedType)) {
                    if (!(type4 instanceof Class)) {
                        a.c("Constructor " + constructor + " could not identify param type: " + type4, null);
                        break;
                    }
                    if (!provider.c((Class) type4)) {
                        a.c("Constructor " + constructor + " could not find service: " + type4, null);
                        break;
                    }
                    i10++;
                } else {
                    Type[] actualTypeArguments2 = ((ParameterizedType) type4).getActualTypeArguments();
                    Intrinsics.checkNotNullExpressionValue(actualTypeArguments2, "getActualTypeArguments(...)");
                    Type type5 = (Type) C2978n.v(actualTypeArguments2);
                    if (type5 instanceof WildcardType) {
                        Type[] upperBounds2 = ((WildcardType) type5).getUpperBounds();
                        Intrinsics.checkNotNullExpressionValue(upperBounds2, "getUpperBounds(...)");
                        Type type6 = (Type) C2978n.u(upperBounds2);
                        if ((type6 instanceof Class) && !provider.c((Class) type6)) {
                            a.c("Constructor " + constructor + " could not find service: " + type6, null);
                            break;
                        }
                        i10++;
                    } else {
                        if (!(type5 instanceof Class)) {
                            break;
                        }
                        if (!provider.c((Class) type5)) {
                            a.c("Constructor " + constructor + " could not find service: " + type5, null);
                            break;
                        }
                        i10++;
                    }
                }
            }
        }
        return this.f31081c;
    }
}
