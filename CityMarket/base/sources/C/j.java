package C;

import android.os.Build;
import androidx.camera.camera2.impl.C1302a;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.m;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.v;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.M;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamUseCaseUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LC/j;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final j f904a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final androidx.camera.core.impl.d f905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final p013ad.d f906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final p013ad.d f907d;

    /* JADX INFO: compiled from: StreamUseCaseUtil.kt */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f908a;

        static {
            int[] iArr = new int[UseCaseConfigFactory.CaptureType.values().length];
            try {
                iArr[UseCaseConfigFactory.CaptureType.IMAGE_CAPTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UseCaseConfigFactory.CaptureType.VIDEO_CAPTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UseCaseConfigFactory.CaptureType.STREAM_SHARING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[UseCaseConfigFactory.CaptureType.PREVIEW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[UseCaseConfigFactory.CaptureType.IMAGE_ANALYSIS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f908a = iArr;
        }
    }

    static {
        Class cls = Long.TYPE;
        Intrinsics.c(cls);
        androidx.camera.core.impl.d dVarA = Config.a.a(cls, "camera2.streamSpec.streamUseCase");
        Intrinsics.checkNotNullExpressionValue(dVarA, "create(...)");
        f905b = dVarA;
        p013ad.d builder = new p013ad.d();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            UseCaseConfigFactory.CaptureType captureType = UseCaseConfigFactory.CaptureType.PREVIEW;
            UseCaseConfigFactory.CaptureType captureType2 = UseCaseConfigFactory.CaptureType.METERING_REPEATING;
            UseCaseConfigFactory.CaptureType captureType3 = UseCaseConfigFactory.CaptureType.IMAGE_ANALYSIS;
            UseCaseConfigFactory.CaptureType[] elements = {captureType, captureType2, captureType3};
            Intrinsics.checkNotNullParameter(elements, "elements");
            builder.put(4L, C2978n.I(elements));
            UseCaseConfigFactory.CaptureType[] elements2 = {captureType, captureType2, captureType3};
            Intrinsics.checkNotNullParameter(elements2, "elements");
            builder.put(1L, C2978n.I(elements2));
            builder.put(2L, M.b(UseCaseConfigFactory.CaptureType.IMAGE_CAPTURE));
            builder.put(3L, M.b(UseCaseConfigFactory.CaptureType.VIDEO_CAPTURE));
        }
        Intrinsics.checkNotNullParameter(builder, "builder");
        f906c = builder.c();
        p013ad.d builder2 = new p013ad.d();
        if (i10 >= 33) {
            UseCaseConfigFactory.CaptureType captureType4 = UseCaseConfigFactory.CaptureType.PREVIEW;
            UseCaseConfigFactory.CaptureType captureType5 = UseCaseConfigFactory.CaptureType.IMAGE_CAPTURE;
            UseCaseConfigFactory.CaptureType captureType6 = UseCaseConfigFactory.CaptureType.VIDEO_CAPTURE;
            UseCaseConfigFactory.CaptureType[] elements3 = {captureType4, captureType5, captureType6};
            Intrinsics.checkNotNullParameter(elements3, "elements");
            builder2.put(4L, C2978n.I(elements3));
            UseCaseConfigFactory.CaptureType[] elements4 = {captureType4, captureType6};
            Intrinsics.checkNotNullParameter(elements4, "elements");
            builder2.put(3L, C2978n.I(elements4));
        }
        Intrinsics.checkNotNullParameter(builder2, "builder");
        f907d = builder2.c();
    }

    private j() {
    }

    public static C1302a a(Config config, Long l9) {
        androidx.camera.core.impl.d dVar = f905b;
        if (config.b(dVar) && Intrinsics.a(config.a(dVar), l9)) {
            return null;
        }
        q qVarX = q.X(config);
        Intrinsics.checkNotNullExpressionValue(qVarX, "from(...)");
        qVarX.s(dVar, l9);
        return new C1302a(qVarX);
    }

    public static boolean b(UseCaseConfigFactory.CaptureType captureType, long j10, List list) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        if (captureType == UseCaseConfigFactory.CaptureType.STREAM_SHARING) {
            Long lValueOf = Long.valueOf(j10);
            p013ad.d dVar = f907d;
            if (!dVar.containsKey(lValueOf)) {
                return false;
            }
            Object obj = dVar.get(Long.valueOf(j10));
            Intrinsics.c(obj);
            Set set = (Set) obj;
            if (list.size() != set.size()) {
                return false;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!set.contains((UseCaseConfigFactory.CaptureType) it.next())) {
                    return false;
                }
            }
        } else {
            Long lValueOf2 = Long.valueOf(j10);
            p013ad.d dVar2 = f906c;
            if (!dVar2.containsKey(lValueOf2)) {
                return false;
            }
            Object obj2 = dVar2.get(Long.valueOf(j10));
            Intrinsics.c(obj2);
            if (!((Set) obj2).contains(captureType)) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(Config config, UseCaseConfigFactory.CaptureType captureType) {
        Object objE = config.e(v.f13843H, Boolean.FALSE);
        Intrinsics.c(objE);
        if (((Boolean) objE).booleanValue()) {
            return false;
        }
        androidx.camera.core.impl.d dVar = m.f13758Q;
        if (!config.b(dVar)) {
            return false;
        }
        Object objA = config.a(dVar);
        Intrinsics.c(objA);
        int iIntValue = ((Number) objA).intValue();
        int i10 = a.f908a[captureType.ordinal()];
        if (i10 != 1) {
            return (i10 == 2 || i10 == 3 || i10 == 4) ? false : false;
        }
        return iIntValue == 2;
    }
}
