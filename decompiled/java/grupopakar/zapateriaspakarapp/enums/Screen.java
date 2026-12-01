package com.grupopakar.zapateriaspakarapp.enums;

import com.grupopakar.zapateriaspakarapp.utils.Account;
import com.grupopakar.zapateriaspakarapp.utils.Address;
import com.grupopakar.zapateriaspakarapp.utils.AddressAdd;
import com.grupopakar.zapateriaspakarapp.utils.AddressSelect;
import com.grupopakar.zapateriaspakarapp.utils.Bag;
import com.grupopakar.zapateriaspakarapp.utils.Categories;
import com.grupopakar.zapateriaspakarapp.utils.Configuration;
import com.grupopakar.zapateriaspakarapp.utils.Favorites;
import com.grupopakar.zapateriaspakarapp.utils.Help;
import com.grupopakar.zapateriaspakarapp.utils.Home;
import com.grupopakar.zapateriaspakarapp.utils.Invoicing;
import com.grupopakar.zapateriaspakarapp.utils.ListProducts;
import com.grupopakar.zapateriaspakarapp.utils.Login;
import com.grupopakar.zapateriaspakarapp.utils.News;
import com.grupopakar.zapateriaspakarapp.utils.Notifications;
import com.grupopakar.zapateriaspakarapp.utils.Offers;
import com.grupopakar.zapateriaspakarapp.utils.PaymentMethod;
import com.grupopakar.zapateriaspakarapp.utils.PaymentWebView;
import com.grupopakar.zapateriaspakarapp.utils.Points;
import com.grupopakar.zapateriaspakarapp.utils.PointsDetail;
import com.grupopakar.zapateriaspakarapp.utils.Product;
import com.grupopakar.zapateriaspakarapp.utils.ProductsShots;
import com.grupopakar.zapateriaspakarapp.utils.Purchase;
import com.grupopakar.zapateriaspakarapp.utils.PurchaseDetail;
import com.grupopakar.zapateriaspakarapp.utils.Refund;
import com.grupopakar.zapateriaspakarapp.utils.Search;
import com.grupopakar.zapateriaspakarapp.utils.Stores;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Update;
import com.grupopakar.zapateriaspakarapp.utils.WebView;
import io.ktor.http.LinkHeader;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Screen.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\b\u0086\u0081\u0002\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001)B\u001d\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(¨\u0006*"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/enums/Screen;", "", LinkHeader.Parameters.Title, "", "route", "Lkotlin/reflect/KClass;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lkotlin/reflect/KClass;)V", "getTitle", "()Ljava/lang/String;", "getRoute", "()Lkotlin/reflect/KClass;", "START", "NEWS", "SEARCH", "FAVORITES", "OFFERS", "CATEGORIES", "PURCHASE", "POINTS", "STORES", "NOTIFICATIONS", "HELP", "CONFIGURATIONS", "ACCOUNT", "BAG", "LOGIN", "ADDRESS_SELECT", "ADDRESS", "ADDRESS_ADD", "PRODUCT", "LIST_PRODUCTS", "PRODUCT_SHOTS", "PURCHASE_DETAIL", "REFUND", "INVOICING", "PAYMENT_METHOD", "PAYMENT_WEB_VIEW", "WEB_VIEW", "POINTS_DETAIL", "UPDATE_SCREEN", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Screen {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Screen[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final KClass<?> route;
    private final String title;
    public static final Screen START = new Screen("START", 0, "Inicio", Reflection.getOrCreateKotlinClass(Home.class));
    public static final Screen NEWS = new Screen("NEWS", 1, Strings.accion_novedades, Reflection.getOrCreateKotlinClass(News.class));
    public static final Screen SEARCH = new Screen("SEARCH", 2, "Buscar", Reflection.getOrCreateKotlinClass(Search.class));
    public static final Screen FAVORITES = new Screen("FAVORITES", 3, "Mis Favoritos", Reflection.getOrCreateKotlinClass(Favorites.class));
    public static final Screen OFFERS = new Screen("OFFERS", 4, Strings.lb_ofertas, Reflection.getOrCreateKotlinClass(Offers.class));
    public static final Screen CATEGORIES = new Screen("CATEGORIES", 5, "Categorías", Reflection.getOrCreateKotlinClass(Categories.class));
    public static final Screen PURCHASE = new Screen("PURCHASE", 6, "Mis Compras", Reflection.getOrCreateKotlinClass(Purchase.class));
    public static final Screen POINTS = new Screen("POINTS", 7, "Club Cliente Frecuente", Reflection.getOrCreateKotlinClass(Points.class));
    public static final Screen STORES = new Screen("STORES", 8, "Tiendas", Reflection.getOrCreateKotlinClass(Stores.class));
    public static final Screen NOTIFICATIONS = new Screen("NOTIFICATIONS", 9, "Notificaciones", Reflection.getOrCreateKotlinClass(Notifications.class));
    public static final Screen HELP = new Screen("HELP", 10, "Ayuda", Reflection.getOrCreateKotlinClass(Help.class));
    public static final Screen CONFIGURATIONS = new Screen("CONFIGURATIONS", 11, "Configuración", Reflection.getOrCreateKotlinClass(Configuration.class));
    public static final Screen ACCOUNT = new Screen("ACCOUNT", 12, "Mi cuenta", Reflection.getOrCreateKotlinClass(Account.class));
    public static final Screen BAG = new Screen("BAG", 13, "Bolsa de compras", Reflection.getOrCreateKotlinClass(Bag.class));
    public static final Screen LOGIN = new Screen("LOGIN", 14, "Login", Reflection.getOrCreateKotlinClass(Login.class));
    public static final Screen ADDRESS_SELECT = new Screen("ADDRESS_SELECT", 15, "Selecciona dirección", Reflection.getOrCreateKotlinClass(AddressSelect.class));
    public static final Screen ADDRESS = new Screen("ADDRESS", 16, "Mis direcciones", Reflection.getOrCreateKotlinClass(Address.class));
    public static final Screen ADDRESS_ADD = new Screen("ADDRESS_ADD", 17, "Dirección", Reflection.getOrCreateKotlinClass(AddressAdd.class));
    public static final Screen PRODUCT = new Screen("PRODUCT", 18, "Producto", Reflection.getOrCreateKotlinClass(Product.class));
    public static final Screen LIST_PRODUCTS = new Screen("LIST_PRODUCTS", 19, "Lista", Reflection.getOrCreateKotlinClass(ListProducts.class));
    public static final Screen PRODUCT_SHOTS = new Screen("PRODUCT_SHOTS", 20, "Tomas producto", Reflection.getOrCreateKotlinClass(ProductsShots.class));
    public static final Screen PURCHASE_DETAIL = new Screen("PURCHASE_DETAIL", 21, "Detalle de compra", Reflection.getOrCreateKotlinClass(PurchaseDetail.class));
    public static final Screen REFUND = new Screen("REFUND", 22, "Portal de devolución", Reflection.getOrCreateKotlinClass(Refund.class));
    public static final Screen INVOICING = new Screen("INVOICING", 23, Strings.desc_factura_compra, Reflection.getOrCreateKotlinClass(Invoicing.class));
    public static final Screen PAYMENT_METHOD = new Screen("PAYMENT_METHOD", 24, "¿Como quiere pagar?", Reflection.getOrCreateKotlinClass(PaymentMethod.class));
    public static final Screen PAYMENT_WEB_VIEW = new Screen("PAYMENT_WEB_VIEW", 25, "Web View", Reflection.getOrCreateKotlinClass(PaymentWebView.class));
    public static final Screen WEB_VIEW = new Screen("WEB_VIEW", 26, "Web View", Reflection.getOrCreateKotlinClass(WebView.class));
    public static final Screen POINTS_DETAIL = new Screen("POINTS_DETAIL", 27, "Mis Puntos", Reflection.getOrCreateKotlinClass(PointsDetail.class));
    public static final Screen UPDATE_SCREEN = new Screen("UPDATE_SCREEN", 28, "Actualiza App", Reflection.getOrCreateKotlinClass(Update.class));

    private static final /* synthetic */ Screen[] $values() {
        return new Screen[]{START, NEWS, SEARCH, FAVORITES, OFFERS, CATEGORIES, PURCHASE, POINTS, STORES, NOTIFICATIONS, HELP, CONFIGURATIONS, ACCOUNT, BAG, LOGIN, ADDRESS_SELECT, ADDRESS, ADDRESS_ADD, PRODUCT, LIST_PRODUCTS, PRODUCT_SHOTS, PURCHASE_DETAIL, REFUND, INVOICING, PAYMENT_METHOD, PAYMENT_WEB_VIEW, WEB_VIEW, POINTS_DETAIL, UPDATE_SCREEN};
    }

    public static EnumEntries<Screen> getEntries() {
        return $ENTRIES;
    }

    public static Screen valueOf(String str) {
        return (Screen) Enum.valueOf(Screen.class, str);
    }

    public static Screen[] values() {
        return (Screen[]) $VALUES.clone();
    }

    private Screen(String str, int i, String str2, KClass kClass) {
        this.title = str2;
        this.route = kClass;
    }

    public final KClass<?> getRoute() {
        return this.route;
    }

    public final String getTitle() {
        return this.title;
    }

    static {
        Screen[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: Screen.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0001J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/enums/Screen$Companion;", "", "<init>", "()V", "fromObject", "Lcom/grupopakar/zapateriaspakarapp/enums/Screen;", "obj", "fromTitle", LinkHeader.Parameters.Title, "", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Screen fromObject(Object obj) {
            Object obj2;
            Intrinsics.checkNotNullParameter(obj, "obj");
            Iterator<E> it = Screen.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                if (((Screen) obj2).getRoute().isInstance(obj)) {
                    break;
                }
            }
            return (Screen) obj2;
        }

        public final Screen fromTitle(String title) {
            Object obj;
            Intrinsics.checkNotNullParameter(title, "title");
            Iterator<E> it = Screen.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((Screen) obj).getTitle(), title)) {
                    break;
                }
            }
            return (Screen) obj;
        }
    }
}
