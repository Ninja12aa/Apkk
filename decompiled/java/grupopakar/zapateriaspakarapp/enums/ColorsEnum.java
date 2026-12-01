package com.grupopakar.zapateriaspakarapp.enums;

import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ColorsEnum.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b)\b\u0086\u0081\u0002\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001+B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*¨\u0006,"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/enums/ColorsEnum;", "", "nombreColor", "", "hexa", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getNombreColor", "()Ljava/lang/String;", "getHexa", "AMARILLO", "ANTE", "AZUL", "BEIGE", "BLANCO", "CHAROL", "CAFE", "CAMEL", "CORAL", "CRISTAL", "FIUSHA", "GRIS", "LILA", "MAQUILLAJE", "MARINO", "MEZCLILLA", "MORADO", "MULTICOLOR", "NARANJA", "NEGRO", "NEUTRO", "OLIVO", "ORO", "PLATA", "REY", "ROJO", "ROSA", "TORNASOL", "UNICO", "VERDE", "LATTE", "VINO", "SATIN", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ColorsEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ColorsEnum[] $VALUES;
    public static final ColorsEnum AMARILLO = new ColorsEnum("AMARILLO", 0, "Amarillo", "#ffd900");
    public static final ColorsEnum ANTE;
    public static final ColorsEnum AZUL;
    public static final ColorsEnum BEIGE;
    public static final ColorsEnum BLANCO;
    public static final ColorsEnum CAFE;
    public static final ColorsEnum CAMEL;
    public static final ColorsEnum CHAROL;
    public static final ColorsEnum CORAL;
    public static final ColorsEnum CRISTAL;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final ColorsEnum FIUSHA;
    public static final ColorsEnum GRIS;
    public static final ColorsEnum LATTE;
    public static final ColorsEnum LILA;
    public static final ColorsEnum MAQUILLAJE;
    public static final ColorsEnum MARINO;
    public static final ColorsEnum MEZCLILLA;
    public static final ColorsEnum MORADO;
    public static final ColorsEnum MULTICOLOR;
    public static final ColorsEnum NARANJA;
    public static final ColorsEnum NEGRO;
    public static final ColorsEnum NEUTRO;
    public static final ColorsEnum OLIVO;
    public static final ColorsEnum ORO;
    public static final ColorsEnum PLATA;
    public static final ColorsEnum REY;
    public static final ColorsEnum ROJO;
    public static final ColorsEnum ROSA;
    public static final ColorsEnum SATIN;
    public static final ColorsEnum TORNASOL;
    public static final ColorsEnum UNICO;
    public static final ColorsEnum VERDE;
    public static final ColorsEnum VINO;
    private static final List<ColorsEnum> colorDistint;
    private final String hexa;
    private final String nombreColor;

    private static final /* synthetic */ ColorsEnum[] $values() {
        return new ColorsEnum[]{AMARILLO, ANTE, AZUL, BEIGE, BLANCO, CHAROL, CAFE, CAMEL, CORAL, CRISTAL, FIUSHA, GRIS, LILA, MAQUILLAJE, MARINO, MEZCLILLA, MORADO, MULTICOLOR, NARANJA, NEGRO, NEUTRO, OLIVO, ORO, PLATA, REY, ROJO, ROSA, TORNASOL, UNICO, VERDE, LATTE, VINO, SATIN};
    }

    public static EnumEntries<ColorsEnum> getEntries() {
        return $ENTRIES;
    }

    public static ColorsEnum valueOf(String str) {
        return (ColorsEnum) Enum.valueOf(ColorsEnum.class, str);
    }

    public static ColorsEnum[] values() {
        return (ColorsEnum[]) $VALUES.clone();
    }

    private ColorsEnum(String str, int i, String str2, String str3) {
        this.nombreColor = str2;
        this.hexa = str3;
    }

    public final String getHexa() {
        return this.hexa;
    }

    public final String getNombreColor() {
        return this.nombreColor;
    }

    static {
        ColorsEnum colorsEnum = new ColorsEnum("ANTE", 1, "Ante", "#0a0a03");
        ANTE = colorsEnum;
        AZUL = new ColorsEnum("AZUL", 2, "Azul", "#0a1bff");
        BEIGE = new ColorsEnum("BEIGE", 3, "Beige", "#ffce80");
        ColorsEnum colorsEnum2 = new ColorsEnum("BLANCO", 4, "Blanco", "#FFFFFF");
        BLANCO = colorsEnum2;
        ColorsEnum colorsEnum3 = new ColorsEnum("CHAROL", 5, "Charol", "#000000");
        CHAROL = colorsEnum3;
        CAFE = new ColorsEnum("CAFE", 6, "Café", "#6F4E37");
        CAMEL = new ColorsEnum("CAMEL", 7, "Camel", "#7d5407");
        CORAL = new ColorsEnum("CORAL", 8, "Coral", "#FF7F50");
        ColorsEnum colorsEnum4 = new ColorsEnum("CRISTAL", 9, "Cristal", "#E1F5FE");
        CRISTAL = colorsEnum4;
        FIUSHA = new ColorsEnum("FIUSHA", 10, "Fiusha", "#ff004c");
        GRIS = new ColorsEnum("GRIS", 11, "Gris", "#808080");
        LILA = new ColorsEnum("LILA", 12, "Lila", "#C8A2C8");
        MAQUILLAJE = new ColorsEnum("MAQUILLAJE", 13, "Maquillaje", "#FFE4E1");
        MARINO = new ColorsEnum("MARINO", 14, "Marino", "#000080");
        MEZCLILLA = new ColorsEnum("MEZCLILLA", 15, "Mezclilla", "#607D8B");
        MORADO = new ColorsEnum("MORADO", 16, "Morado", "#800080");
        ColorsEnum colorsEnum5 = new ColorsEnum("MULTICOLOR", 17, "Multicolor", "#FF6347");
        MULTICOLOR = colorsEnum5;
        NARANJA = new ColorsEnum("NARANJA", 18, "Naranja", "#FFA500");
        NEGRO = new ColorsEnum("NEGRO", 19, "Negro", "#000000");
        ColorsEnum colorsEnum6 = new ColorsEnum("NEUTRO", 20, "Neutro", "#F5F5F5");
        NEUTRO = colorsEnum6;
        OLIVO = new ColorsEnum("OLIVO", 21, "Olivo", "#808000");
        ORO = new ColorsEnum("ORO", 22, "Oro", "#ba8500");
        ColorsEnum colorsEnum7 = new ColorsEnum("PLATA", 23, "Plata", "#C0C0C0");
        PLATA = colorsEnum7;
        REY = new ColorsEnum("REY", 24, "Rey", "#4169E1");
        ROJO = new ColorsEnum("ROJO", 25, "Rojo", "#FF0000");
        ROSA = new ColorsEnum("ROSA", 26, "Rosa", "#FFC0CB");
        ColorsEnum colorsEnum8 = new ColorsEnum("TORNASOL", 27, "Tornasol", "#cdcfd1");
        TORNASOL = colorsEnum8;
        ColorsEnum colorsEnum9 = new ColorsEnum("UNICO", 28, "Único", "#A52A2A");
        UNICO = colorsEnum9;
        VERDE = new ColorsEnum("VERDE", 29, "Verde", "#00991c");
        LATTE = new ColorsEnum("LATTE", 30, "Latte", "#fcffde");
        VINO = new ColorsEnum("VINO", 31, "Vino", "#722F37");
        ColorsEnum colorsEnum10 = new ColorsEnum("SATIN", 32, "Satin", "#787373");
        SATIN = colorsEnum10;
        ColorsEnum[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
        colorDistint = CollectionsKt.listOf((Object[]) new ColorsEnum[]{colorsEnum10, colorsEnum3, colorsEnum2, colorsEnum5, colorsEnum9, colorsEnum, colorsEnum6, colorsEnum8, colorsEnum7, colorsEnum4});
    }

    /* compiled from: ColorsEnum.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000b0\u0005J\u0006\u0010\f\u001a\u00020\tR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/enums/ColorsEnum$Companion;", "", "<init>", "()V", "colorDistint", "", "Lcom/grupopakar/zapateriaspakarapp/enums/ColorsEnum;", "getEstatus", "nombreColor", "", "getColorsValid", "Lkotlin/Pair;", "getColorRamdom", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0058, code lost:
        
            if (r0 != null) goto L14;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final ColorsEnum getEstatus(String nombreColor) {
            Object obj;
            Intrinsics.checkNotNullParameter(nombreColor, "nombreColor");
            String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) nombreColor, new String[]{ServerSentEventKt.SPACE}, false, 0, 6, (Object) null));
            if (str != null) {
                if (str.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    char charAt = str.charAt(0);
                    StringBuilder append = sb.append((Object) (Character.isLowerCase(charAt) ? CharsKt.titlecase(charAt) : String.valueOf(charAt)));
                    String substring = str.substring(1);
                    Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                    str = append.append(substring).toString();
                }
            }
            str = "Blanco";
            Iterator<E> it = ColorsEnum.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (StringsKt.equals(((ColorsEnum) obj).getNombreColor(), str, true)) {
                    break;
                }
            }
            ColorsEnum colorsEnum = (ColorsEnum) obj;
            return colorsEnum == null ? ColorsEnum.BLANCO : colorsEnum;
        }

        public final List<Pair<String, String>> getColorsValid() {
            ArrayList arrayList = new ArrayList();
            EnumEntries<ColorsEnum> entries = ColorsEnum.getEntries();
            ArrayList<ColorsEnum> arrayList2 = new ArrayList();
            for (Object obj : entries) {
                if (!ColorsEnum.colorDistint.contains((ColorsEnum) obj)) {
                    arrayList2.add(obj);
                }
            }
            for (ColorsEnum colorsEnum : arrayList2) {
                arrayList.add(new Pair(colorsEnum.getHexa(), colorsEnum.getNombreColor()));
            }
            return arrayList;
        }

        public final String getColorRamdom() {
            return (String) ((Pair) CollectionsKt.random(getColorsValid(), Random.INSTANCE)).getFirst();
        }
    }
}
