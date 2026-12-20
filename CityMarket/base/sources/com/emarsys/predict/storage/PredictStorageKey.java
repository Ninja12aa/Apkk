package com.emarsys.predict.storage;

import B.l;
import com.emarsys.core.storage.j;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import p092fd.a;
import p092fd.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PredictStorageKey.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0006\u001a\u00020\u0007H\u0016j\u0002\b\u0005¨\u0006\b"}, d2 = {"Lcom/emarsys/predict/storage/PredictStorageKey;", "Lcom/emarsys/core/storage/StorageKey;", "", "<init>", "(Ljava/lang/String;I)V", "PREDICT_SERVICE_URL", "getKey", "", "predict_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum PredictStorageKey implements j {
    PREDICT_SERVICE_URL;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    public static a<PredictStorageKey> getEntries() {
        return $ENTRIES;
    }

    @Override // com.emarsys.core.storage.j
    @NotNull
    public String getKey() {
        String strName = name();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return l.k("predict_", lowerCase);
    }
}
