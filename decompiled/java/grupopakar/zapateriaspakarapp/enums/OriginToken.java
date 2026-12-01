package com.grupopakar.zapateriaspakarapp.enums;

import com.google.android.gms.fido.u2f.api.common.ClientData;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OriginToken.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/enums/OriginToken;", "", "idToken", "", ClientData.KEY_ORIGIN, "", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getIdToken", "()I", "getOrigin", "()Ljava/lang/String;", "NO_ACTIVO", "ANDROID", "IOS", "HUAWEI", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class OriginToken {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OriginToken[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int idToken;
    private final String origin;
    public static final OriginToken NO_ACTIVO = new OriginToken("NO_ACTIVO", 0, 0, "No activo");
    public static final OriginToken ANDROID = new OriginToken("ANDROID", 1, 1, "Android");
    public static final OriginToken IOS = new OriginToken("IOS", 2, 2, "iOS");
    public static final OriginToken HUAWEI = new OriginToken("HUAWEI", 3, 3, "HUAWEI");

    private static final /* synthetic */ OriginToken[] $values() {
        return new OriginToken[]{NO_ACTIVO, ANDROID, IOS, HUAWEI};
    }

    public static EnumEntries<OriginToken> getEntries() {
        return $ENTRIES;
    }

    public static OriginToken valueOf(String str) {
        return (OriginToken) Enum.valueOf(OriginToken.class, str);
    }

    public static OriginToken[] values() {
        return (OriginToken[]) $VALUES.clone();
    }

    private OriginToken(String str, int i, int i2, String str2) {
        this.idToken = i2;
        this.origin = str2;
    }

    public final int getIdToken() {
        return this.idToken;
    }

    public final String getOrigin() {
        return this.origin;
    }

    static {
        OriginToken[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: OriginToken.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/enums/OriginToken$Companion;", "", "<init>", "()V", "getOrigin", "Lcom/grupopakar/zapateriaspakarapp/enums/OriginToken;", ClientData.KEY_ORIGIN, "", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OriginToken getOrigin(int origin) {
            Object obj;
            Iterator<E> it = OriginToken.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((OriginToken) obj).getIdToken() == origin) {
                    break;
                }
            }
            OriginToken originToken = (OriginToken) obj;
            return originToken == null ? OriginToken.NO_ACTIVO : originToken;
        }
    }
}
