package Ke;

import Je.AbstractC0874a;
import Je.InterfaceC0878e;
import java.lang.annotation.Annotation;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Polymorphic.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class E {

    /* JADX INFO: compiled from: Polymorphic.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4437a;

        static {
            int[] iArr = new int[ClassDiscriminatorMode.values().length];
            try {
                iArr[ClassDiscriminatorMode.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ClassDiscriminatorMode.POLYMORPHIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ClassDiscriminatorMode.ALL_JSON_OBJECTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4437a = iArr;
        }
    }

    @NotNull
    public static final String a(@NotNull Ge.f fVar, @NotNull AbstractC0874a json) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        for (Annotation annotation : fVar.getAnnotations()) {
            if (annotation instanceof InterfaceC0878e) {
                return ((InterfaceC0878e) annotation).discriminator();
            }
        }
        return json.f4044a.f4079j;
    }
}
