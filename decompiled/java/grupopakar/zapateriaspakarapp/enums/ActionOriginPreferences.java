package com.grupopakar.zapateriaspakarapp.enums;

import com.grupopakar.zapateriaspakarapp.utils.Strings;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ActionOriginPreferences.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0087\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/enums/ActionOriginPreferences;", "", "valor", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValor", "()Ljava/lang/String;", "PF", "VT", "FV", "CK", "RE", "OT", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final class ActionOriginPreferences {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ActionOriginPreferences[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String valor;
    public static final ActionOriginPreferences PF = new ActionOriginPreferences("PF", 0, "Preferencias");
    public static final ActionOriginPreferences VT = new ActionOriginPreferences("VT", 1, "Venta");
    public static final ActionOriginPreferences FV = new ActionOriginPreferences("FV", 2, Strings.accion_favoritos);
    public static final ActionOriginPreferences CK = new ActionOriginPreferences("CK", 3, "Click");
    public static final ActionOriginPreferences RE = new ActionOriginPreferences("RE", 4, "Recomendado");
    public static final ActionOriginPreferences OT = new ActionOriginPreferences("OT", 5, Strings.lb_otro);

    private static final /* synthetic */ ActionOriginPreferences[] $values() {
        return new ActionOriginPreferences[]{PF, VT, FV, CK, RE, OT};
    }

    public static EnumEntries<ActionOriginPreferences> getEntries() {
        return $ENTRIES;
    }

    public static ActionOriginPreferences valueOf(String str) {
        return (ActionOriginPreferences) Enum.valueOf(ActionOriginPreferences.class, str);
    }

    public static ActionOriginPreferences[] values() {
        return (ActionOriginPreferences[]) $VALUES.clone();
    }

    private ActionOriginPreferences(String str, int i, String str2) {
        this.valor = str2;
    }

    public final String getValor() {
        return this.valor;
    }

    static {
        ActionOriginPreferences[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.grupopakar.zapateriaspakarapp.enums.ActionOriginPreferences$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _init_$_anonymous_;
                _init_$_anonymous_ = ActionOriginPreferences._init_$_anonymous_();
                return _init_$_anonymous_;
            }
        });
    }

    /* compiled from: ActionOriginPreferences.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¨\u0006\n"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/enums/ActionOriginPreferences$Companion;", "", "<init>", "()V", "getValor", "", "accion", "Lcom/grupopakar/zapateriaspakarapp/enums/ActionOriginPreferences;", "serializer", "Lkotlinx/serialization/KSerializer;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) ActionOriginPreferences.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<ActionOriginPreferences> serializer() {
            return get$cachedSerializer();
        }

        public final String getValor(ActionOriginPreferences accion) {
            Intrinsics.checkNotNullParameter(accion, "accion");
            return accion.getValor();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createSimpleEnumSerializer("com.grupopakar.zapateriaspakarapp.enums.ActionOriginPreferences", values());
    }
}
