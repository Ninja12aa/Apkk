package Pb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p136i9.f;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: IdentityModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R$\u0010\n\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR(\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u000e"}, d2 = {"LPb/a;", "Li9/f;", "", "<init>", "()V", "value", "getOnesignalId", "()Ljava/lang/String;", "setOnesignalId", "(Ljava/lang/String;)V", "onesignalId", "getExternalId", "setExternalId", "externalId", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a extends f<String> {
    public a() {
        super(null, null, 3, null);
    }

    @Override // p136i9.f, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof String) {
            return super.containsValue((String) obj);
        }
        return false;
    }

    @Nullable
    public final String getExternalId() {
        return O("external_id", null);
    }

    @NotNull
    public final String getOnesignalId() {
        return P("onesignal_id", null);
    }
}
