package com.grupopakar.zapateriaspakarapp.enums;

import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StatusMiro.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0086\u0081\u0002\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\"B1\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fj\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!¨\u0006#"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/enums/StatusMiro;", "", "codigo", "", "descripcion", "", "color", "Landroidx/compose/ui/graphics/Color;", "order", "descUserVisible", "<init>", "(Ljava/lang/String;IILjava/lang/String;JILjava/lang/String;)V", "getCodigo", "()I", "getDescripcion", "()Ljava/lang/String;", "getColor-0d7_KjU", "()J", "J", "getOrder", "getDescUserVisible", "SIN_ESTATUS", "NUEVO", "PEDIDO", "SURTIDO", "ENVIADO", "RECIBIDO", "REVISADO", "VENDIDO", "ABANDONADO", "NEGADO_INVENTARIO", "NEGADO_OPERACION", "CANCELADO", "CANCELADO_OPERACION", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class StatusMiro {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StatusMiro[] $VALUES;
    public static final StatusMiro ABANDONADO;
    public static final StatusMiro CANCELADO;
    public static final StatusMiro CANCELADO_OPERACION;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final StatusMiro NEGADO_INVENTARIO;
    public static final StatusMiro NEGADO_OPERACION;
    private static final List<StatusMiro> statusImprevisto;
    private final int codigo;
    private final long color;
    private final String descUserVisible;
    private final String descripcion;
    private final int order;
    public static final StatusMiro SIN_ESTATUS = new StatusMiro("SIN_ESTATUS", 0, -1, "Sin estatus", ColorsApp.INSTANCE.m8380getGray30d7_KjU(), -1, "Sin estatus");
    public static final StatusMiro NUEVO = new StatusMiro("NUEVO", 1, 1, "Nuevo", ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 1, "Pendiente por confirmar");
    public static final StatusMiro PEDIDO = new StatusMiro("PEDIDO", 2, 2, Strings.lb_pedido, ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), 2, "Confirmado");
    public static final StatusMiro SURTIDO = new StatusMiro("SURTIDO", 3, 3, "Surtido", ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), 3, "Surtido por tienda origen");
    public static final StatusMiro ENVIADO = new StatusMiro("ENVIADO", 4, 4, "Enviado", ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), 4, "En camino");
    public static final StatusMiro RECIBIDO = new StatusMiro("RECIBIDO", 5, 5, "Recibido", ColorsApp.INSTANCE.m8381getGreen0d7_KjU(), 5, "Recibido en tienda destino");
    public static final StatusMiro REVISADO = new StatusMiro("REVISADO", 6, 6, "Revisado", ColorsApp.INSTANCE.m8381getGreen0d7_KjU(), 6, "Revisaste en tienda");
    public static final StatusMiro VENDIDO = new StatusMiro("VENDIDO", 7, 7, "Vendido", ColorsApp.INSTANCE.m8381getGreen0d7_KjU(), 7, "Finalizaste tu compra");

    private static final /* synthetic */ StatusMiro[] $values() {
        return new StatusMiro[]{SIN_ESTATUS, NUEVO, PEDIDO, SURTIDO, ENVIADO, RECIBIDO, REVISADO, VENDIDO, ABANDONADO, NEGADO_INVENTARIO, NEGADO_OPERACION, CANCELADO, CANCELADO_OPERACION};
    }

    public static EnumEntries<StatusMiro> getEntries() {
        return $ENTRIES;
    }

    public static StatusMiro valueOf(String str) {
        return (StatusMiro) Enum.valueOf(StatusMiro.class, str);
    }

    public static StatusMiro[] values() {
        return (StatusMiro[]) $VALUES.clone();
    }

    private StatusMiro(String str, int i, int i2, String str2, long j, int i3, String str3) {
        this.codigo = i2;
        this.descripcion = str2;
        this.color = j;
        this.order = i3;
        this.descUserVisible = str3;
    }

    public final int getCodigo() {
        return this.codigo;
    }

    /* renamed from: getColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getColor() {
        return this.color;
    }

    public final String getDescUserVisible() {
        return this.descUserVisible;
    }

    public final String getDescripcion() {
        return this.descripcion;
    }

    public final int getOrder() {
        return this.order;
    }

    static {
        StatusMiro statusMiro = new StatusMiro("ABANDONADO", 8, 9, "Abandonado", ColorsApp.INSTANCE.m8384getRed0d7_KjU(), 6, "Cancelaste tu pedido");
        ABANDONADO = statusMiro;
        StatusMiro statusMiro2 = new StatusMiro("NEGADO_INVENTARIO", 9, 10, "Negado inventario", ColorsApp.INSTANCE.m8384getRed0d7_KjU(), 3, "Agotado");
        NEGADO_INVENTARIO = statusMiro2;
        StatusMiro statusMiro3 = new StatusMiro("NEGADO_OPERACION", 10, 11, "Negado operación", ColorsApp.INSTANCE.m8384getRed0d7_KjU(), 3, "Agotado");
        NEGADO_OPERACION = statusMiro3;
        StatusMiro statusMiro4 = new StatusMiro("CANCELADO", 11, 12, "Cancelado", ColorsApp.INSTANCE.m8384getRed0d7_KjU(), 2, "Cancelado antes de confirmar");
        CANCELADO = statusMiro4;
        StatusMiro statusMiro5 = new StatusMiro("CANCELADO_OPERACION", 12, 13, "Cancelado Operación", ColorsApp.INSTANCE.m8383getOrange0d7_KjU(), 3, "Pendiente por surtir");
        CANCELADO_OPERACION = statusMiro5;
        StatusMiro[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
        statusImprevisto = CollectionsKt.listOf((Object[]) new StatusMiro[]{statusMiro, statusMiro2, statusMiro3, statusMiro4, statusMiro5});
    }

    /* compiled from: StatusMiro.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/enums/StatusMiro$Companion;", "", "<init>", "()V", "statusImprevisto", "", "Lcom/grupopakar/zapateriaspakarapp/enums/StatusMiro;", "statusMiroValid", "statusActual", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<StatusMiro> statusMiroValid(StatusMiro statusActual) {
            Intrinsics.checkNotNullParameter(statusActual, "statusActual");
            boolean contains = StatusMiro.statusImprevisto.contains(statusActual);
            int order = statusActual.getOrder();
            EnumEntries<StatusMiro> entries = StatusMiro.getEntries();
            ArrayList arrayList = new ArrayList();
            for (Object obj : entries) {
                int order2 = ((StatusMiro) obj).getOrder();
                if (1 <= order2 && order2 <= order) {
                    arrayList.add(obj);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : arrayList) {
                Integer valueOf = Integer.valueOf(((StatusMiro) obj2).getOrder());
                Object obj3 = linkedHashMap.get(valueOf);
                if (obj3 == null) {
                    obj3 = (List) new ArrayList();
                    linkedHashMap.put(valueOf, obj3);
                }
                ((List) obj3).add(obj2);
            }
            IntRange intRange = new IntRange(1, order);
            ArrayList arrayList2 = new ArrayList();
            Iterator<Integer> it = intRange.iterator();
            while (it.hasNext()) {
                int nextInt = ((IntIterator) it).nextInt();
                List list = (List) linkedHashMap.get(Integer.valueOf(nextInt));
                Object obj4 = null;
                if (list != null) {
                    if (contains && nextInt == order) {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next = it2.next();
                            if (((StatusMiro) next) == statusActual) {
                                obj4 = next;
                                break;
                            }
                        }
                        obj4 = (StatusMiro) obj4;
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj5 : list) {
                            if (!StatusMiro.statusImprevisto.contains((StatusMiro) obj5)) {
                                arrayList3.add(obj5);
                            }
                        }
                        Iterator it3 = arrayList3.iterator();
                        if (it3.hasNext()) {
                            obj4 = it3.next();
                            if (it3.hasNext()) {
                                int codigo = ((StatusMiro) obj4).getCodigo();
                                do {
                                    Object next2 = it3.next();
                                    int codigo2 = ((StatusMiro) next2).getCodigo();
                                    if (codigo < codigo2) {
                                        obj4 = next2;
                                        codigo = codigo2;
                                    }
                                } while (it3.hasNext());
                            }
                        }
                        obj4 = (StatusMiro) obj4;
                    }
                }
                if (obj4 != null) {
                    arrayList2.add(obj4);
                }
            }
            return arrayList2;
        }
    }
}
