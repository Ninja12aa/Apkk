package com.grupopakar.zapateriaspakarapp.enums;

import androidx.exifinterface.media.ExifInterface;
import coil3.disk.DiskLruCache;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: UserGender.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/enums/UserGender;", "", "valor", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValor", "()Ljava/lang/String;", "HOMBRE", "MUJER", "SIN_GENERO", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class UserGender {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UserGender[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final UserGender HOMBRE = new UserGender("HOMBRE", 0, DiskLruCache.VERSION);
    public static final UserGender MUJER = new UserGender("MUJER", 1, "0");
    public static final UserGender SIN_GENERO = new UserGender("SIN_GENERO", 2, ExifInterface.GPS_MEASUREMENT_2D);
    private final String valor;

    private static final /* synthetic */ UserGender[] $values() {
        return new UserGender[]{HOMBRE, MUJER, SIN_GENERO};
    }

    public static EnumEntries<UserGender> getEntries() {
        return $ENTRIES;
    }

    public static UserGender valueOf(String str) {
        return (UserGender) Enum.valueOf(UserGender.class, str);
    }

    public static UserGender[] values() {
        return (UserGender[]) $VALUES.clone();
    }

    private UserGender(String str, int i, String str2) {
        this.valor = str2;
    }

    public final String getValor() {
        return this.valor;
    }

    static {
        UserGender[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: UserGender.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/enums/UserGender$Companion;", "", "<init>", "()V", "getValor", "", "genero", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getValor(String genero) {
            Object obj;
            String valor;
            Intrinsics.checkNotNullParameter(genero, "genero");
            Iterator<E> it = UserGender.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((UserGender) obj).name(), genero)) {
                    break;
                }
            }
            UserGender userGender = (UserGender) obj;
            return (userGender == null || (valor = userGender.getValor()) == null) ? UserGender.SIN_GENERO.getValor() : valor;
        }
    }
}
