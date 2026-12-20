package com.onesignal.common.threading;

import com.onesignal.features.FeatureActivationMode;
import com.onesignal.features.FeatureFlag;
import com.onesignal.features.StartupFlagsSource;
import kotlin.NoWhenBranchMatchedException;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoolChoice.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class B {

    /* JADX INFO: compiled from: PoolChoice.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25609a;

        static {
            int[] iArr = new int[StartupFlagsSource.values().length];
            try {
                iArr[StartupFlagsSource.STORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StartupFlagsSource.MISSING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StartupFlagsSource.UNREADABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StartupFlagsSource.NO_STORE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f25609a = iArr;
        }
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object, java.util.Set] */
    public static final A a(y context) {
        String str;
        p406z9.a.f38286e.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        p406z9.d.f38297a.getClass();
        U9.r rVarA = p406z9.d.a(context);
        FeatureFlag flag = FeatureFlag.SDK_DISPATCHER_BOOTSTRAP;
        rVarA.getClass();
        Intrinsics.checkNotNullParameter(flag, "flag");
        boolean z10 = flag.getActivationMode() == FeatureActivationMode.APP_STARTUP && rVarA.f8381b.contains(flag.getKey());
        int[] iArr = a.f25609a;
        StartupFlagsSource startupFlagsSource = rVarA.f8380a;
        int i10 = iArr[startupFlagsSource.ordinal()];
        if (i10 == 1) {
            str = z10 ? "on" : "off, flag not in cache";
        } else if (i10 == 2) {
            str = "off, no cache yet";
        } else if (i10 == 3) {
            str = "off, cache unreadable";
        } else {
            if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            str = "off, no application";
        }
        return new A(z10 ? new C2640b() : new r(), str, startupFlagsSource == StartupFlagsSource.NO_STORE || startupFlagsSource == StartupFlagsSource.UNREADABLE, null, 8, null);
    }
}
