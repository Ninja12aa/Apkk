package com.emarsys.common.feature;

import B.l;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import p092fd.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p272r2.a;

/* JADX INFO: compiled from: InnerFeature.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u0000 \r2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fj\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\u000e"}, d2 = {"Lcom/emarsys/common/feature/InnerFeature;", "Lcom/emarsys/core/api/experimental/FlipperFeature;", "", "<init>", "(Ljava/lang/String;I)V", "MOBILE_ENGAGE", "PREDICT", "EVENT_SERVICE_V4", "APP_EVENT_CACHE", "featureName", "", "getFeatureName", "()Ljava/lang/String;", "Companion", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum InnerFeature implements a {
    MOBILE_ENGAGE,
    PREDICT,
    EVENT_SERVICE_V4,
    APP_EVENT_CACHE;

    private static final /* synthetic */ p092fd.a $ENTRIES = b.a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.emarsys.common.feature.InnerFeature$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: InnerFeature.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/emarsys/common/feature/InnerFeature$Companion;", "", "<init>", "()V", "safeValueOf", "Lcom/emarsys/common/feature/InnerFeature;", "enumAsString", "", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @NotNull
    public static p092fd.a<InnerFeature> getEntries() {
        return $ENTRIES;
    }

    @Override // p272r2.a
    @NotNull
    public String getFeatureName() {
        String strName = name();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return l.k("inner_feature_", lowerCase);
    }
}
