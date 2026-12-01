package com.grupopakar.zapateriaspakarapp.enums;

import androidx.core.app.NotificationCompat;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StatusOrder.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001fB!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001e¨\u0006 "}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/enums/StatusOrder;", "", "value", "", "valueString", "", "color", "Landroidx/compose/ui/graphics/Color;", "<init>", "(Ljava/lang/String;IILjava/lang/String;J)V", "getValue", "()I", "getValueString", "()Ljava/lang/String;", "getColor-0d7_KjU", "()J", "J", "SM", "PEDIDO", "ELIMINADO", "PROCESADO", "NUEVO", "INCOMPLETO", "PENDIENTE", "PAGADO", "EN_PROCESO", "GUIA_GENERADA", "DISPONIBLE", "EVALUADA", "PAGO_RECHAZADO", "INDEFINIDO", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class StatusOrder {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StatusOrder[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final long color;
    private final int value;
    private final String valueString;
    public static final StatusOrder SM = new StatusOrder("SM", 0, -4, "SM", ColorsApp.INSTANCE.m8380getGray30d7_KjU());
    public static final StatusOrder PEDIDO = new StatusOrder("PEDIDO", 1, -3, Strings.lb_pedido, ColorsApp.INSTANCE.m8380getGray30d7_KjU());
    public static final StatusOrder ELIMINADO = new StatusOrder("ELIMINADO", 2, -2, "Eliminado", ColorsApp.INSTANCE.m8384getRed0d7_KjU());
    public static final StatusOrder PROCESADO = new StatusOrder("PROCESADO", 3, -1, "Procesado", ColorsApp.INSTANCE.m8380getGray30d7_KjU());
    public static final StatusOrder NUEVO = new StatusOrder("NUEVO", 4, 1, "Nuevo", ColorsApp.INSTANCE.m8380getGray30d7_KjU());
    public static final StatusOrder INCOMPLETO = new StatusOrder("INCOMPLETO", 5, 2, "Incompleto", ColorsApp.INSTANCE.m8384getRed0d7_KjU());
    public static final StatusOrder PENDIENTE = new StatusOrder("PENDIENTE", 6, 3, "Pendiente", ColorsApp.INSTANCE.m8383getOrange0d7_KjU());
    public static final StatusOrder PAGADO = new StatusOrder("PAGADO", 7, 4, "Pagado", ColorsApp.INSTANCE.m8381getGreen0d7_KjU());
    public static final StatusOrder EN_PROCESO = new StatusOrder("EN_PROCESO", 8, 5, "En Proceso", ColorsApp.INSTANCE.m8380getGray30d7_KjU());
    public static final StatusOrder GUIA_GENERADA = new StatusOrder("GUIA_GENERADA", 9, 6, "Guía generada", ColorsApp.INSTANCE.m8381getGreen0d7_KjU());
    public static final StatusOrder DISPONIBLE = new StatusOrder("DISPONIBLE", 10, 7, "Disponible en tienda", ColorsApp.INSTANCE.m8381getGreen0d7_KjU());
    public static final StatusOrder EVALUADA = new StatusOrder("EVALUADA", 11, 8, "Evaluada", ColorsApp.INSTANCE.m8381getGreen0d7_KjU());
    public static final StatusOrder PAGO_RECHAZADO = new StatusOrder("PAGO_RECHAZADO", 12, 9, "Pago Rechazado", ColorsApp.INSTANCE.m8384getRed0d7_KjU());
    public static final StatusOrder INDEFINIDO = new StatusOrder("INDEFINIDO", 13, 0, "Indefinido", ColorsApp.INSTANCE.m8380getGray30d7_KjU());

    private static final /* synthetic */ StatusOrder[] $values() {
        return new StatusOrder[]{SM, PEDIDO, ELIMINADO, PROCESADO, NUEVO, INCOMPLETO, PENDIENTE, PAGADO, EN_PROCESO, GUIA_GENERADA, DISPONIBLE, EVALUADA, PAGO_RECHAZADO, INDEFINIDO};
    }

    public static EnumEntries<StatusOrder> getEntries() {
        return $ENTRIES;
    }

    public static StatusOrder valueOf(String str) {
        return (StatusOrder) Enum.valueOf(StatusOrder.class, str);
    }

    public static StatusOrder[] values() {
        return (StatusOrder[]) $VALUES.clone();
    }

    private StatusOrder(String str, int i, int i2, String str2, long j) {
        this.value = i2;
        this.valueString = str2;
        this.color = j;
    }

    /* renamed from: getColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getColor() {
        return this.color;
    }

    public final int getValue() {
        return this.value;
    }

    public final String getValueString() {
        return this.valueString;
    }

    static {
        StatusOrder[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: StatusOrder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/enums/StatusOrder$Companion;", "", "<init>", "()V", "getStatudValid", "Lcom/grupopakar/zapateriaspakarapp/enums/StatusOrder;", NotificationCompat.CATEGORY_STATUS, "", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final StatusOrder getStatudValid(String status) {
            Object obj;
            Intrinsics.checkNotNullParameter(status, "status");
            Iterator<E> it = StatusOrder.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (StringsKt.equals(((StatusOrder) obj).getValueString(), status, true)) {
                    break;
                }
            }
            StatusOrder statusOrder = (StatusOrder) obj;
            return statusOrder == null ? StatusOrder.INDEFINIDO : statusOrder;
        }
    }
}
