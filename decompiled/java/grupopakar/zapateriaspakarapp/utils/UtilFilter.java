package com.grupopakar.zapateriaspakarapp.utils;

import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.enums.ColorsEnum;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: UtilFilter.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\n\u001a\u00020\u000bJT\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002J&\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00160\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/utils/UtilFilter;", "", "<init>", "()V", "REGEX_COLOR", "Lkotlin/text/Regex;", "ordenarProductos", "", "Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;", "productos", "ordenGuardado", "", "filtrarProductos", "colores", "marcas", "tipo", "precioMinimo", "", "precioMaximo", "normalizarTexto", "texto", "obtenerColores", "Lkotlin/Pair;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class UtilFilter {
    public static final UtilFilter INSTANCE = new UtilFilter();
    private static final Regex REGEX_COLOR = new Regex("[,\\s]+");
    public static final int $stable = 8;

    private UtilFilter() {
    }

    public final List<ProductDTO> ordenarProductos(List<ProductDTO> productos, String ordenGuardado) {
        Intrinsics.checkNotNullParameter(productos, "productos");
        Intrinsics.checkNotNullParameter(ordenGuardado, "ordenGuardado");
        switch (ordenGuardado.hashCode()) {
            case -1108674739:
                return !ordenGuardado.equals(Strings.lb_filtro_menor) ? productos : CollectionsKt.sortedWith(productos, new Comparator() { // from class: com.grupopakar.zapateriaspakarapp.utils.UtilFilter$ordenarProductos$$inlined$sortedBy$3
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Double.valueOf(((ProductDTO) t).getPrecio()), Double.valueOf(((ProductDTO) t2).getPrecio()));
                    }
                });
            case -377485154:
                return !ordenGuardado.equals(Strings.lb_filtro_mayor) ? productos : CollectionsKt.sortedWith(productos, new Comparator() { // from class: com.grupopakar.zapateriaspakarapp.utils.UtilFilter$ordenarProductos$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Double.valueOf(((ProductDTO) t2).getPrecio()), Double.valueOf(((ProductDTO) t).getPrecio()));
                    }
                });
            case 2606932:
                return !ordenGuardado.equals(Strings.lb_filtro_tipo) ? productos : CollectionsKt.sortedWith(productos, new Comparator() { // from class: com.grupopakar.zapateriaspakarapp.utils.UtilFilter$ordenarProductos$$inlined$sortedBy$4
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(((ProductDTO) t).getTipo(), ((ProductDTO) t2).getTipo());
                    }
                });
            case 65290051:
                return !ordenGuardado.equals("Color") ? productos : CollectionsKt.sortedWith(productos, new Comparator() { // from class: com.grupopakar.zapateriaspakarapp.utils.UtilFilter$ordenarProductos$$inlined$sortedBy$2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(((ProductDTO) t).getColor(), ((ProductDTO) t2).getColor());
                    }
                });
            case 74113564:
                return !ordenGuardado.equals("Marca") ? productos : CollectionsKt.sortedWith(productos, new Comparator() { // from class: com.grupopakar.zapateriaspakarapp.utils.UtilFilter$ordenarProductos$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(((ProductDTO) t).getMarca(), ((ProductDTO) t2).getMarca());
                    }
                });
            default:
                return productos;
        }
    }

    public final List<ProductDTO> filtrarProductos(List<ProductDTO> productos, final List<String> colores, final List<String> marcas, final List<String> tipo, final double precioMinimo, final double precioMaximo) {
        Intrinsics.checkNotNullParameter(productos, "productos");
        Intrinsics.checkNotNullParameter(colores, "colores");
        Intrinsics.checkNotNullParameter(marcas, "marcas");
        Intrinsics.checkNotNullParameter(tipo, "tipo");
        List<String> list = colores;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.normalizarTexto((String) it.next()));
        }
        final ArrayList arrayList2 = arrayList;
        return SequencesKt.toList(SequencesKt.filter(CollectionsKt.asSequence(productos), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.utils.UtilFilter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean filtrarProductos$lambda$7;
                filtrarProductos$lambda$7 = UtilFilter.filtrarProductos$lambda$7(colores, arrayList2, marcas, tipo, precioMinimo, precioMaximo, (ProductDTO) obj);
                return Boolean.valueOf(filtrarProductos$lambda$7);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean filtrarProductos$lambda$7(List list, List list2, List list3, List list4, double d, double d2, ProductDTO producto) {
        Intrinsics.checkNotNullParameter(producto, "producto");
        String normalizarTexto = INSTANCE.normalizarTexto(producto.getNombreColor());
        if (!list.isEmpty()) {
            List list5 = list2;
            if ((list5 instanceof Collection) && list5.isEmpty()) {
                return false;
            }
            Iterator it = list5.iterator();
            while (it.hasNext()) {
                if (StringsKt.contains$default((CharSequence) normalizarTexto, (CharSequence) it.next(), false, 2, (Object) null)) {
                }
            }
            return false;
        }
        if (!list3.isEmpty() && !list3.contains(producto.getNombreMarca())) {
            return false;
        }
        if (!list4.isEmpty() && !CollectionsKt.contains(list4, producto.getTipo())) {
            return false;
        }
        double precio = producto.getPrecio();
        return d <= precio && precio <= d2;
    }

    private final String normalizarTexto(String texto) {
        Map mapOf = MapsKt.mapOf(TuplesKt.to((char) 225, 'a'), TuplesKt.to((char) 233, 'e'), TuplesKt.to((char) 237, 'i'), TuplesKt.to((char) 243, 'o'), TuplesKt.to((char) 250, Character.valueOf(AbstractJsonLexerKt.UNICODE_ESC)), TuplesKt.to((char) 193, 'A'), TuplesKt.to((char) 201, 'E'), TuplesKt.to((char) 205, 'I'), TuplesKt.to((char) 211, 'O'), TuplesKt.to((char) 218, 'U'), TuplesKt.to((char) 241, 'n'), TuplesKt.to((char) 209, 'N'));
        String str = texto;
        ArrayList arrayList = new ArrayList(str.length());
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            Character ch = (Character) mapOf.get(Character.valueOf(charAt));
            if (ch != null) {
                charAt = ch.charValue();
            }
            arrayList.add(Character.valueOf(charAt));
        }
        String lowerCase = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public final List<Pair<String, String>> obtenerColores(List<ProductDTO> productos) {
        Intrinsics.checkNotNullParameter(productos, "productos");
        ArrayList arrayList = new ArrayList();
        List<ProductDTO> list = productos;
        for (ProductDTO productDTO : list) {
            String obj = StringsKt.trim((CharSequence) productDTO.getNombreColor()).toString();
            String hexColor = productDTO.getHexColor();
            if (hexColor == null) {
                hexColor = "#FFFFFF";
            }
            String str = obj;
            if (!StringsKt.contains$default((CharSequence) str, (CharSequence) ",", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) str, (CharSequence) ServerSentEventKt.SPACE, false, 2, (Object) null)) {
                ColorsEnum estatus = ColorsEnum.INSTANCE.getEstatus(obj);
                if (Intrinsics.areEqual(hexColor, "#FFFFFF")) {
                    hexColor = estatus.getHexa();
                }
                arrayList.add(new Pair(hexColor, estatus.getNombreColor()));
            }
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<String> split = REGEX_COLOR.split(((ProductDTO) it.next()).getNombreColor(), 0);
            ArrayList<String> arrayList2 = new ArrayList();
            for (Object obj2 : split) {
                if (((String) obj2).length() > 0) {
                    arrayList2.add(obj2);
                }
            }
            for (String str2 : arrayList2) {
                ArrayList arrayList3 = arrayList;
                if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        if (StringsKt.equals((String) ((Pair) it2.next()).getSecond(), str2, true)) {
                            break;
                        }
                    }
                }
                ColorsEnum estatus2 = ColorsEnum.INSTANCE.getEstatus(str2);
                arrayList.add(new Pair(estatus2.getHexa(), estatus2.getNombreColor()));
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (hashSet.add((String) ((Pair) obj3).getSecond())) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }
}
