package com.grupopakar.zapateriaspakarapp.enums;

import androidx.camera.video.AudioStats;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RangeLoyalty.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0017B1\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0018"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/enums/RangeLoyalty;", "", "type", "", "minValue", "", "maxValue", "valuePointPorcentaje", "", "order", "<init>", "(Ljava/lang/String;ILjava/lang/String;DDII)V", "getType", "()Ljava/lang/String;", "getMinValue", "()D", "getMaxValue", "getValuePointPorcentaje", "()I", "getOrder", "QUERIDO", "FAVORITO", "EXCLUSIVO", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RangeLoyalty {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RangeLoyalty[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final double maxValue;
    private final double minValue;
    private final int order;
    private final String type;
    private final int valuePointPorcentaje;
    public static final RangeLoyalty QUERIDO = new RangeLoyalty("QUERIDO", 0, "Querido", 1.0d, 1499.0d, 5, 1);
    public static final RangeLoyalty FAVORITO = new RangeLoyalty("FAVORITO", 1, "Favorito", 1500.0d, 9999.0d, 10, 2);
    public static final RangeLoyalty EXCLUSIVO = new RangeLoyalty("EXCLUSIVO", 2, "Exclusivo", 10000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, 12, 3);

    private static final /* synthetic */ RangeLoyalty[] $values() {
        return new RangeLoyalty[]{QUERIDO, FAVORITO, EXCLUSIVO};
    }

    public static EnumEntries<RangeLoyalty> getEntries() {
        return $ENTRIES;
    }

    public static RangeLoyalty valueOf(String str) {
        return (RangeLoyalty) Enum.valueOf(RangeLoyalty.class, str);
    }

    public static RangeLoyalty[] values() {
        return (RangeLoyalty[]) $VALUES.clone();
    }

    private RangeLoyalty(String str, int i, String str2, double d, double d2, int i2, int i3) {
        this.type = str2;
        this.minValue = d;
        this.maxValue = d2;
        this.valuePointPorcentaje = i2;
        this.order = i3;
    }

    public final double getMaxValue() {
        return this.maxValue;
    }

    public final double getMinValue() {
        return this.minValue;
    }

    public final int getOrder() {
        return this.order;
    }

    public final String getType() {
        return this.type;
    }

    public final int getValuePointPorcentaje() {
        return this.valuePointPorcentaje;
    }

    static {
        RangeLoyalty[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: RangeLoyalty.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/enums/RangeLoyalty$Companion;", "", "<init>", "()V", "getScheme", "Lcom/grupopakar/zapateriaspakarapp/enums/RangeLoyalty;", "scheme", "", "compareScheme", "acumulado", "", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RangeLoyalty getScheme(String scheme) {
            Object obj;
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            Iterator<E> it = RangeLoyalty.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (StringsKt.equals(((RangeLoyalty) obj).getType(), scheme, true)) {
                    break;
                }
            }
            RangeLoyalty rangeLoyalty = (RangeLoyalty) obj;
            return rangeLoyalty == null ? RangeLoyalty.QUERIDO : rangeLoyalty;
        }

        public final String compareScheme(String scheme, double acumulado) {
            Object next;
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            RangeLoyalty scheme2 = getScheme(scheme);
            EnumEntries<RangeLoyalty> entries = RangeLoyalty.getEntries();
            ArrayList arrayList = new ArrayList();
            for (Object obj : entries) {
                if (((RangeLoyalty) obj).getOrder() > scheme2.getOrder()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            Double d = null;
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int order = ((RangeLoyalty) next).getOrder();
                    do {
                        Object next2 = it.next();
                        int order2 = ((RangeLoyalty) next2).getOrder();
                        if (order > order2) {
                            next = next2;
                            order = order2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            RangeLoyalty rangeLoyalty = (RangeLoyalty) next;
            if (rangeLoyalty != null) {
                Double valueOf = Double.valueOf(rangeLoyalty.getMinValue() - acumulado);
                if (valueOf.doubleValue() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                    d = valueOf;
                }
            }
            if (d != null) {
                return "*Te faltan " + Util.toPrecio$default(Util.INSTANCE, d.doubleValue(), null, 1, null) + " de compra para ser Cliente " + rangeLoyalty.getType() + " y ganar " + rangeLoyalty.getValuePointPorcentaje() + "% de puntos por cada compra que realices";
            }
            return Strings.lb_te_faltan_puntos;
        }
    }
}
