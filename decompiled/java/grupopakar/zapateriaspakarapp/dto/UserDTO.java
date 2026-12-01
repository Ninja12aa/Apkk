package com.grupopakar.zapateriaspakarapp.dto;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: UserDTO.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000267BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bBa\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003JU\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\rHÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001J%\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0001¢\u0006\u0002\b5R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014¨\u00068"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/UserDTO;", "", "nombre", "", "idCliente", "correo", "idPerfil", "telefono", "codigoPostal", "colorFavorito", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getNombre", "()Ljava/lang/String;", "setNombre", "(Ljava/lang/String;)V", "getIdCliente", "setIdCliente", "getCorreo", "setCorreo", "getIdPerfil", "setIdPerfil", "getTelefono", "setTelefono", "getCodigoPostal", "setCodigoPostal", "getColorFavorito", "setColorFavorito", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class UserDTO {
    private String codigoPostal;
    private String colorFavorito;
    private String correo;
    private String idCliente;
    private String idPerfil;
    private String nombre;
    private String telefono;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public UserDTO() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 127, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ UserDTO copy$default(UserDTO userDTO, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userDTO.nombre;
        }
        if ((i & 2) != 0) {
            str2 = userDTO.idCliente;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = userDTO.correo;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = userDTO.idPerfil;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = userDTO.telefono;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            str6 = userDTO.codigoPostal;
        }
        String str12 = str6;
        if ((i & 64) != 0) {
            str7 = userDTO.colorFavorito;
        }
        return userDTO.copy(str, str8, str9, str10, str11, str12, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* renamed from: component2, reason: from getter */
    public final String getIdCliente() {
        return this.idCliente;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCorreo() {
        return this.correo;
    }

    /* renamed from: component4, reason: from getter */
    public final String getIdPerfil() {
        return this.idPerfil;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTelefono() {
        return this.telefono;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCodigoPostal() {
        return this.codigoPostal;
    }

    /* renamed from: component7, reason: from getter */
    public final String getColorFavorito() {
        return this.colorFavorito;
    }

    public final UserDTO copy(String nombre, String idCliente, String correo, String idPerfil, String telefono, String codigoPostal, String colorFavorito) {
        Intrinsics.checkNotNullParameter(nombre, "nombre");
        Intrinsics.checkNotNullParameter(idCliente, "idCliente");
        Intrinsics.checkNotNullParameter(correo, "correo");
        Intrinsics.checkNotNullParameter(idPerfil, "idPerfil");
        return new UserDTO(nombre, idCliente, correo, idPerfil, telefono, codigoPostal, colorFavorito);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserDTO)) {
            return false;
        }
        UserDTO userDTO = (UserDTO) other;
        return Intrinsics.areEqual(this.nombre, userDTO.nombre) && Intrinsics.areEqual(this.idCliente, userDTO.idCliente) && Intrinsics.areEqual(this.correo, userDTO.correo) && Intrinsics.areEqual(this.idPerfil, userDTO.idPerfil) && Intrinsics.areEqual(this.telefono, userDTO.telefono) && Intrinsics.areEqual(this.codigoPostal, userDTO.codigoPostal) && Intrinsics.areEqual(this.colorFavorito, userDTO.colorFavorito);
    }

    public int hashCode() {
        int hashCode = ((((((this.nombre.hashCode() * 31) + this.idCliente.hashCode()) * 31) + this.correo.hashCode()) * 31) + this.idPerfil.hashCode()) * 31;
        String str = this.telefono;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.codigoPostal;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.colorFavorito;
        return hashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "UserDTO(nombre=" + this.nombre + ", idCliente=" + this.idCliente + ", correo=" + this.correo + ", idPerfil=" + this.idPerfil + ", telefono=" + this.telefono + ", codigoPostal=" + this.codigoPostal + ", colorFavorito=" + this.colorFavorito + ")";
    }

    /* compiled from: UserDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/UserDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/UserDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<UserDTO> serializer() {
            return UserDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ UserDTO(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.nombre = "";
        } else {
            this.nombre = str;
        }
        if ((i & 2) == 0) {
            this.idCliente = "";
        } else {
            this.idCliente = str2;
        }
        if ((i & 4) == 0) {
            this.correo = "";
        } else {
            this.correo = str3;
        }
        if ((i & 8) == 0) {
            this.idPerfil = "";
        } else {
            this.idPerfil = str4;
        }
        if ((i & 16) == 0) {
            this.telefono = null;
        } else {
            this.telefono = str5;
        }
        if ((i & 32) == 0) {
            this.codigoPostal = null;
        } else {
            this.codigoPostal = str6;
        }
        if ((i & 64) == 0) {
            this.colorFavorito = null;
        } else {
            this.colorFavorito = str7;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(UserDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.nombre, "")) {
            output.encodeStringElement(serialDesc, 0, self.nombre);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.idCliente, "")) {
            output.encodeStringElement(serialDesc, 1, self.idCliente);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.correo, "")) {
            output.encodeStringElement(serialDesc, 2, self.correo);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.idPerfil, "")) {
            output.encodeStringElement(serialDesc, 3, self.idPerfil);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.telefono != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.telefono);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.codigoPostal != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.codigoPostal);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 6) && self.colorFavorito == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.colorFavorito);
    }

    public UserDTO(String nombre, String idCliente, String correo, String idPerfil, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(nombre, "nombre");
        Intrinsics.checkNotNullParameter(idCliente, "idCliente");
        Intrinsics.checkNotNullParameter(correo, "correo");
        Intrinsics.checkNotNullParameter(idPerfil, "idPerfil");
        this.nombre = nombre;
        this.idCliente = idCliente;
        this.correo = correo;
        this.idPerfil = idPerfil;
        this.telefono = str;
        this.codigoPostal = str2;
        this.colorFavorito = str3;
    }

    public /* synthetic */ UserDTO(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) == 0 ? str4 : "", (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7);
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final void setNombre(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nombre = str;
    }

    public final String getIdCliente() {
        return this.idCliente;
    }

    public final void setIdCliente(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.idCliente = str;
    }

    public final String getCorreo() {
        return this.correo;
    }

    public final void setCorreo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.correo = str;
    }

    public final String getIdPerfil() {
        return this.idPerfil;
    }

    public final void setIdPerfil(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.idPerfil = str;
    }

    public final String getTelefono() {
        return this.telefono;
    }

    public final void setTelefono(String str) {
        this.telefono = str;
    }

    public final String getCodigoPostal() {
        return this.codigoPostal;
    }

    public final void setCodigoPostal(String str) {
        this.codigoPostal = str;
    }

    public final String getColorFavorito() {
        return this.colorFavorito;
    }

    public final void setColorFavorito(String str) {
        this.colorFavorito = str;
    }
}
