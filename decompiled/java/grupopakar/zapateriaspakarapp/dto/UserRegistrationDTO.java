package com.grupopakar.zapateriaspakarapp.dto;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: UserRegistrationDTO.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0002<=BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rBi\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0012J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u000bHÆ\u0003JY\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u00100\u001a\u00020\u000b2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\u000fHÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001J%\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0001¢\u0006\u0002\b;R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006>"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/UserRegistrationDTO;", "", "nombre", "", "apellido", HintConstants.AUTOFILL_HINT_PASSWORD, "correo", "telefono", "codigoPostal", "fechaNacimiento", "apiLogin", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getNombre", "()Ljava/lang/String;", "setNombre", "(Ljava/lang/String;)V", "getApellido", "setApellido", "getPassword", "setPassword", "getCorreo", "setCorreo", "getTelefono", "setTelefono", "getCodigoPostal", "setCodigoPostal", "getFechaNacimiento", "setFechaNacimiento", "getApiLogin", "()Z", "setApiLogin", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class UserRegistrationDTO {
    private String apellido;
    private boolean apiLogin;
    private String codigoPostal;
    private String correo;
    private String fechaNacimiento;
    private String nombre;
    private String password;
    private String telefono;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public UserRegistrationDTO() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 255, (DefaultConstructorMarker) null);
    }

    /* renamed from: component1, reason: from getter */
    public final String getNombre() {
        return this.nombre;
    }

    /* renamed from: component2, reason: from getter */
    public final String getApellido() {
        return this.apellido;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCorreo() {
        return this.correo;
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
    public final String getFechaNacimiento() {
        return this.fechaNacimiento;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getApiLogin() {
        return this.apiLogin;
    }

    public final UserRegistrationDTO copy(String nombre, String apellido, String password, String correo, String telefono, String codigoPostal, String fechaNacimiento, boolean apiLogin) {
        Intrinsics.checkNotNullParameter(nombre, "nombre");
        Intrinsics.checkNotNullParameter(apellido, "apellido");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(correo, "correo");
        Intrinsics.checkNotNullParameter(telefono, "telefono");
        Intrinsics.checkNotNullParameter(codigoPostal, "codigoPostal");
        Intrinsics.checkNotNullParameter(fechaNacimiento, "fechaNacimiento");
        return new UserRegistrationDTO(nombre, apellido, password, correo, telefono, codigoPostal, fechaNacimiento, apiLogin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserRegistrationDTO)) {
            return false;
        }
        UserRegistrationDTO userRegistrationDTO = (UserRegistrationDTO) other;
        return Intrinsics.areEqual(this.nombre, userRegistrationDTO.nombre) && Intrinsics.areEqual(this.apellido, userRegistrationDTO.apellido) && Intrinsics.areEqual(this.password, userRegistrationDTO.password) && Intrinsics.areEqual(this.correo, userRegistrationDTO.correo) && Intrinsics.areEqual(this.telefono, userRegistrationDTO.telefono) && Intrinsics.areEqual(this.codigoPostal, userRegistrationDTO.codigoPostal) && Intrinsics.areEqual(this.fechaNacimiento, userRegistrationDTO.fechaNacimiento) && this.apiLogin == userRegistrationDTO.apiLogin;
    }

    public int hashCode() {
        return (((((((((((((this.nombre.hashCode() * 31) + this.apellido.hashCode()) * 31) + this.password.hashCode()) * 31) + this.correo.hashCode()) * 31) + this.telefono.hashCode()) * 31) + this.codigoPostal.hashCode()) * 31) + this.fechaNacimiento.hashCode()) * 31) + Boolean.hashCode(this.apiLogin);
    }

    public String toString() {
        return "UserRegistrationDTO(nombre=" + this.nombre + ", apellido=" + this.apellido + ", password=" + this.password + ", correo=" + this.correo + ", telefono=" + this.telefono + ", codigoPostal=" + this.codigoPostal + ", fechaNacimiento=" + this.fechaNacimiento + ", apiLogin=" + this.apiLogin + ")";
    }

    /* compiled from: UserRegistrationDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/UserRegistrationDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/UserRegistrationDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<UserRegistrationDTO> serializer() {
            return UserRegistrationDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ UserRegistrationDTO(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.nombre = "";
        } else {
            this.nombre = str;
        }
        if ((i & 2) == 0) {
            this.apellido = "";
        } else {
            this.apellido = str2;
        }
        if ((i & 4) == 0) {
            this.password = "";
        } else {
            this.password = str3;
        }
        if ((i & 8) == 0) {
            this.correo = "";
        } else {
            this.correo = str4;
        }
        if ((i & 16) == 0) {
            this.telefono = "";
        } else {
            this.telefono = str5;
        }
        if ((i & 32) == 0) {
            this.codigoPostal = "";
        } else {
            this.codigoPostal = str6;
        }
        if ((i & 64) == 0) {
            this.fechaNacimiento = "";
        } else {
            this.fechaNacimiento = str7;
        }
        if ((i & 128) == 0) {
            this.apiLogin = false;
        } else {
            this.apiLogin = z;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(UserRegistrationDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.nombre, "")) {
            output.encodeStringElement(serialDesc, 0, self.nombre);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.apellido, "")) {
            output.encodeStringElement(serialDesc, 1, self.apellido);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.password, "")) {
            output.encodeStringElement(serialDesc, 2, self.password);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.correo, "")) {
            output.encodeStringElement(serialDesc, 3, self.correo);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.telefono, "")) {
            output.encodeStringElement(serialDesc, 4, self.telefono);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.codigoPostal, "")) {
            output.encodeStringElement(serialDesc, 5, self.codigoPostal);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.fechaNacimiento, "")) {
            output.encodeStringElement(serialDesc, 6, self.fechaNacimiento);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.apiLogin) {
            output.encodeBooleanElement(serialDesc, 7, self.apiLogin);
        }
    }

    public UserRegistrationDTO(String nombre, String apellido, String password, String correo, String telefono, String codigoPostal, String fechaNacimiento, boolean z) {
        Intrinsics.checkNotNullParameter(nombre, "nombre");
        Intrinsics.checkNotNullParameter(apellido, "apellido");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(correo, "correo");
        Intrinsics.checkNotNullParameter(telefono, "telefono");
        Intrinsics.checkNotNullParameter(codigoPostal, "codigoPostal");
        Intrinsics.checkNotNullParameter(fechaNacimiento, "fechaNacimiento");
        this.nombre = nombre;
        this.apellido = apellido;
        this.password = password;
        this.correo = correo;
        this.telefono = telefono;
        this.codigoPostal = codigoPostal;
        this.fechaNacimiento = fechaNacimiento;
        this.apiLogin = z;
    }

    public /* synthetic */ UserRegistrationDTO(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) == 0 ? str7 : "", (i & 128) != 0 ? false : z);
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

    public final String getPassword() {
        return this.password;
    }

    public final void setPassword(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.password = str;
    }

    public final String getCorreo() {
        return this.correo;
    }

    public final void setCorreo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.correo = str;
    }

    public final String getTelefono() {
        return this.telefono;
    }

    public final void setTelefono(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.telefono = str;
    }

    public final String getCodigoPostal() {
        return this.codigoPostal;
    }

    public final void setCodigoPostal(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.codigoPostal = str;
    }

    public final String getFechaNacimiento() {
        return this.fechaNacimiento;
    }

    public final void setFechaNacimiento(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fechaNacimiento = str;
    }

    public final boolean getApiLogin() {
        return this.apiLogin;
    }

    public final void setApiLogin(boolean z) {
        this.apiLogin = z;
    }
}
