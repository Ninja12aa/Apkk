package com.grupopakar.zapateriaspakarapp.enums;

import com.grupopakar.zapateriaspakarapp.utils.Strings;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PermisssionRequiredType.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/enums/PermisssionRequiredType;", "", LinkHeader.Parameters.Title, "", "content", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getContent", "CAMARA", "NOTIFICACIONES", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PermisssionRequiredType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PermisssionRequiredType[] $VALUES;
    public static final PermisssionRequiredType CAMARA = new PermisssionRequiredType("CAMARA", 0, Strings.titulo_add_permiso, Strings.lb_permiso_camara);
    public static final PermisssionRequiredType NOTIFICACIONES = new PermisssionRequiredType("NOTIFICACIONES", 1, Strings.titulo_add_permiso, Strings.lb_permiso_noti);
    private final String content;
    private final String title;

    private static final /* synthetic */ PermisssionRequiredType[] $values() {
        return new PermisssionRequiredType[]{CAMARA, NOTIFICACIONES};
    }

    public static EnumEntries<PermisssionRequiredType> getEntries() {
        return $ENTRIES;
    }

    public static PermisssionRequiredType valueOf(String str) {
        return (PermisssionRequiredType) Enum.valueOf(PermisssionRequiredType.class, str);
    }

    public static PermisssionRequiredType[] values() {
        return (PermisssionRequiredType[]) $VALUES.clone();
    }

    private PermisssionRequiredType(String str, int i, String str2, String str3) {
        this.title = str2;
        this.content = str3;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getTitle() {
        return this.title;
    }

    static {
        PermisssionRequiredType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
