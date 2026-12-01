package com.grupopakar.zapateriaspakarapp.dto;

import com.grupopakar.zapateriaspakarapp.enums.UserGender;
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

/* compiled from: UserGeneralDTO.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ?2\u00020\u0001:\u0002>?Bc\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rBu\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0012J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003Je\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\u000fHÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001J%\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u00002\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<H\u0001¢\u0006\u0002\b=R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u0016R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016¨\u0006@"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/UserGeneralDTO;", "", "idCliente", "", "nombre", "apellido", "genero", "fechaNacimiento", "telefonoPrincipal", "rfc", "correo", "codigoPostal", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIdCliente", "()Ljava/lang/String;", "setIdCliente", "(Ljava/lang/String;)V", "getNombre", "setNombre", "getApellido", "setApellido", "getGenero", "setGenero", "getFechaNacimiento", "setFechaNacimiento", "getTelefonoPrincipal", "setTelefonoPrincipal", "getRfc", "setRfc", "getCorreo", "setCorreo", "getCodigoPostal", "setCodigoPostal", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class UserGeneralDTO {
    private String apellido;
    private String codigoPostal;
    private String correo;
    private String fechaNacimiento;
    private String genero;
    private String idCliente;
    private String nombre;
    private String rfc;
    private String telefonoPrincipal;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public UserGeneralDTO() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 511, (DefaultConstructorMarker) null);
    }

    /* renamed from: component1, reason: from getter */
    public final String getIdCliente() {
        return this.idCliente;
    }

    /* renamed from: component2, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* renamed from: component3, reason: from getter */
    public final String getApellido() {
        return this.apellido;
    }

    /* renamed from: component4, reason: from getter */
    public final String getGenero() {
        return this.genero;
    }

    /* renamed from: component5, reason: from getter */
    public final String getFechaNacimiento() {
        return this.fechaNacimiento;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTelefonoPrincipal() {
        return this.telefonoPrincipal;
    }

    /* renamed from: component7, reason: from getter */
    public final String getRfc() {
        return this.rfc;
    }

    /* renamed from: component8, reason: from getter */
    public final String getCorreo() {
        return this.correo;
    }

    /* renamed from: component9, reason: from getter */
    public final String getCodigoPostal() {
        return this.codigoPostal;
    }

    public final UserGeneralDTO copy(String idCliente, String nombre, String apellido, String genero, String fechaNacimiento, String telefonoPrincipal, String rfc, String correo, String codigoPostal) {
        Intrinsics.checkNotNullParameter(idCliente, "idCliente");
        Intrinsics.checkNotNullParameter(nombre, "nombre");
        Intrinsics.checkNotNullParameter(apellido, "apellido");
        Intrinsics.checkNotNullParameter(genero, "genero");
        Intrinsics.checkNotNullParameter(fechaNacimiento, "fechaNacimiento");
        Intrinsics.checkNotNullParameter(telefonoPrincipal, "telefonoPrincipal");
        Intrinsics.checkNotNullParameter(rfc, "rfc");
        Intrinsics.checkNotNullParameter(correo, "correo");
        return new UserGeneralDTO(idCliente, nombre, apellido, genero, fechaNacimiento, telefonoPrincipal, rfc, correo, codigoPostal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserGeneralDTO)) {
            return false;
        }
        UserGeneralDTO userGeneralDTO = (UserGeneralDTO) other;
        return Intrinsics.areEqual(this.idCliente, userGeneralDTO.idCliente) && Intrinsics.areEqual(this.nombre, userGeneralDTO.nombre) && Intrinsics.areEqual(this.apellido, userGeneralDTO.apellido) && Intrinsics.areEqual(this.genero, userGeneralDTO.genero) && Intrinsics.areEqual(this.fechaNacimiento, userGeneralDTO.fechaNacimiento) && Intrinsics.areEqual(this.telefonoPrincipal, userGeneralDTO.telefonoPrincipal) && Intrinsics.areEqual(this.rfc, userGeneralDTO.rfc) && Intrinsics.areEqual(this.correo, userGeneralDTO.correo) && Intrinsics.areEqual(this.codigoPostal, userGeneralDTO.codigoPostal);
    }

    public int hashCode() {
        int hashCode = ((((((((((((((this.idCliente.hashCode() * 31) + this.nombre.hashCode()) * 31) + this.apellido.hashCode()) * 31) + this.genero.hashCode()) * 31) + this.fechaNacimiento.hashCode()) * 31) + this.telefonoPrincipal.hashCode()) * 31) + this.rfc.hashCode()) * 31) + this.correo.hashCode()) * 31;
        String str = this.codigoPostal;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "UserGeneralDTO(idCliente=" + this.idCliente + ", nombre=" + this.nombre + ", apellido=" + this.apellido + ", genero=" + this.genero + ", fechaNacimiento=" + this.fechaNacimiento + ", telefonoPrincipal=" + this.telefonoPrincipal + ", rfc=" + this.rfc + ", correo=" + this.correo + ", codigoPostal=" + this.codigoPostal + ")";
    }

    /* compiled from: UserGeneralDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/UserGeneralDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/UserGeneralDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<UserGeneralDTO> serializer() {
            return UserGeneralDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ UserGeneralDTO(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.idCliente = "";
        } else {
            this.idCliente = str;
        }
        if ((i & 2) == 0) {
            this.nombre = "";
        } else {
            this.nombre = str2;
        }
        if ((i & 4) == 0) {
            this.apellido = "";
        } else {
            this.apellido = str3;
        }
        if ((i & 8) == 0) {
            this.genero = UserGender.SIN_GENERO.toString();
        } else {
            this.genero = str4;
        }
        if ((i & 16) == 0) {
            this.fechaNacimiento = "";
        } else {
            this.fechaNacimiento = str5;
        }
        if ((i & 32) == 0) {
            this.telefonoPrincipal = "";
        } else {
            this.telefonoPrincipal = str6;
        }
        if ((i & 64) == 0) {
            this.rfc = "";
        } else {
            this.rfc = str7;
        }
        if ((i & 128) == 0) {
            this.correo = "";
        } else {
            this.correo = str8;
        }
        if ((i & 256) == 0) {
            this.codigoPostal = null;
        } else {
            this.codigoPostal = str9;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(UserGeneralDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.idCliente, "")) {
            output.encodeStringElement(serialDesc, 0, self.idCliente);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.nombre, "")) {
            output.encodeStringElement(serialDesc, 1, self.nombre);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.apellido, "")) {
            output.encodeStringElement(serialDesc, 2, self.apellido);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.genero, UserGender.SIN_GENERO.toString())) {
            output.encodeStringElement(serialDesc, 3, self.genero);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.fechaNacimiento, "")) {
            output.encodeStringElement(serialDesc, 4, self.fechaNacimiento);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.telefonoPrincipal, "")) {
            output.encodeStringElement(serialDesc, 5, self.telefonoPrincipal);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.rfc, "")) {
            output.encodeStringElement(serialDesc, 6, self.rfc);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.correo, "")) {
            output.encodeStringElement(serialDesc, 7, self.correo);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 8) && self.codigoPostal == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.codigoPostal);
    }

    public UserGeneralDTO(String idCliente, String nombre, String apellido, String genero, String fechaNacimiento, String telefonoPrincipal, String rfc, String correo, String str) {
        Intrinsics.checkNotNullParameter(idCliente, "idCliente");
        Intrinsics.checkNotNullParameter(nombre, "nombre");
        Intrinsics.checkNotNullParameter(apellido, "apellido");
        Intrinsics.checkNotNullParameter(genero, "genero");
        Intrinsics.checkNotNullParameter(fechaNacimiento, "fechaNacimiento");
        Intrinsics.checkNotNullParameter(telefonoPrincipal, "telefonoPrincipal");
        Intrinsics.checkNotNullParameter(rfc, "rfc");
        Intrinsics.checkNotNullParameter(correo, "correo");
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.apellido = apellido;
        this.genero = genero;
        this.fechaNacimiento = fechaNacimiento;
        this.telefonoPrincipal = telefonoPrincipal;
        this.rfc = rfc;
        this.correo = correo;
        this.codigoPostal = str;
    }

    public /* synthetic */ UserGeneralDTO(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? UserGender.SIN_GENERO.toString() : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) == 0 ? str8 : "", (i & 256) != 0 ? null : str9);
    }

    public final String getIdCliente() {
        return this.idCliente;
    }

    public final void setIdCliente(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.idCliente = str;
    }

    public final String getNombre() {
        return this.nombre;
    }

    public final void setNombre(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nombre = str;
    }

    public final String getApellido() {
        return this.apellido;
    }

    public final void setApellido(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.apellido = str;
    }

    public final String getGenero() {
        return this.genero;
    }

    public final void setGenero(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.genero = str;
    }

    public final String getFechaNacimiento() {
        return this.fechaNacimiento;
    }

    public final void setFechaNacimiento(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fechaNacimiento = str;
    }

    public final String getTelefonoPrincipal() {
        return this.telefonoPrincipal;
    }

    public final void setTelefonoPrincipal(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.telefonoPrincipal = str;
    }

    public final String getRfc() {
        return this.rfc;
    }

    public final void setRfc(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rfc = str;
    }

    public final String getCorreo() {
        return this.correo;
    }

    public final void setCorreo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.correo = str;
    }

    public final String getCodigoPostal() {
        return this.codigoPostal;
    }

    public final void setCodigoPostal(String str) {
        this.codigoPostal = str;
    }
}
