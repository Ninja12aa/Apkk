package com.grupopakar.zapateriaspakarapp.dto;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: ClienteNotificacionesDTO.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u00029:Bq\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010B{\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000f\u0010\u0014J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jy\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010-\u001a\u00020\t2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0003HÖ\u0001J\t\u00100\u001a\u00020\u0005HÖ\u0001J%\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u00002\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0001¢\u0006\u0002\b8R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018¨\u0006;"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/ClienteNotificacionesDTO;", "", "idNotificacion", "", "titulo", "", "notificacion", "fechaProgramada", "leido", "", "fechaLeido", "pantalla", "metadata", "topico", "clientesEspecificos", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIdNotificacion", "()I", "getTitulo", "()Ljava/lang/String;", "getNotificacion", "getFechaProgramada", "getLeido", "()Z", "getFechaLeido", "getPantalla", "getMetadata", "getTopico", "getClientesEspecificos", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class ClienteNotificacionesDTO {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String clientesEspecificos;
    private final String fechaLeido;
    private final String fechaProgramada;
    private final int idNotificacion;
    private final boolean leido;
    private final String metadata;
    private final String notificacion;
    private final String pantalla;
    private final String titulo;
    private final String topico;

    /* renamed from: component1, reason: from getter */
    public final int getIdNotificacion() {
        return this.idNotificacion;
    }

    /* renamed from: component10, reason: from getter */
    public final String getClientesEspecificos() {
        return this.clientesEspecificos;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitulo() {
        return this.titulo;
    }

    /* renamed from: component3, reason: from getter */
    public final String getNotificacion() {
        return this.notificacion;
    }

    /* renamed from: component4, reason: from getter */
    public final String getFechaProgramada() {
        return this.fechaProgramada;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getLeido() {
        return this.leido;
    }

    /* renamed from: component6, reason: from getter */
    public final String getFechaLeido() {
        return this.fechaLeido;
    }

    /* renamed from: component7, reason: from getter */
    public final String getPantalla() {
        return this.pantalla;
    }

    /* renamed from: component8, reason: from getter */
    public final String getMetadata() {
        return this.metadata;
    }

    /* renamed from: component9, reason: from getter */
    public final String getTopico() {
        return this.topico;
    }

    public final ClienteNotificacionesDTO copy(int idNotificacion, String titulo, String notificacion, String fechaProgramada, boolean leido, String fechaLeido, String pantalla, String metadata, String topico, String clientesEspecificos) {
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(notificacion, "notificacion");
        return new ClienteNotificacionesDTO(idNotificacion, titulo, notificacion, fechaProgramada, leido, fechaLeido, pantalla, metadata, topico, clientesEspecificos);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClienteNotificacionesDTO)) {
            return false;
        }
        ClienteNotificacionesDTO clienteNotificacionesDTO = (ClienteNotificacionesDTO) other;
        return this.idNotificacion == clienteNotificacionesDTO.idNotificacion && Intrinsics.areEqual(this.titulo, clienteNotificacionesDTO.titulo) && Intrinsics.areEqual(this.notificacion, clienteNotificacionesDTO.notificacion) && Intrinsics.areEqual(this.fechaProgramada, clienteNotificacionesDTO.fechaProgramada) && this.leido == clienteNotificacionesDTO.leido && Intrinsics.areEqual(this.fechaLeido, clienteNotificacionesDTO.fechaLeido) && Intrinsics.areEqual(this.pantalla, clienteNotificacionesDTO.pantalla) && Intrinsics.areEqual(this.metadata, clienteNotificacionesDTO.metadata) && Intrinsics.areEqual(this.topico, clienteNotificacionesDTO.topico) && Intrinsics.areEqual(this.clientesEspecificos, clienteNotificacionesDTO.clientesEspecificos);
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.idNotificacion) * 31) + this.titulo.hashCode()) * 31) + this.notificacion.hashCode()) * 31;
        String str = this.fechaProgramada;
        int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.leido)) * 31;
        String str2 = this.fechaLeido;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pantalla;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.metadata;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.topico;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.clientesEspecificos;
        return hashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "ClienteNotificacionesDTO(idNotificacion=" + this.idNotificacion + ", titulo=" + this.titulo + ", notificacion=" + this.notificacion + ", fechaProgramada=" + this.fechaProgramada + ", leido=" + this.leido + ", fechaLeido=" + this.fechaLeido + ", pantalla=" + this.pantalla + ", metadata=" + this.metadata + ", topico=" + this.topico + ", clientesEspecificos=" + this.clientesEspecificos + ")";
    }

    /* compiled from: ClienteNotificacionesDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/ClienteNotificacionesDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/ClienteNotificacionesDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ClienteNotificacionesDTO> serializer() {
            return ClienteNotificacionesDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ClienteNotificacionesDTO(int i, int i2, String str, String str2, String str3, boolean z, String str4, String str5, String str6, String str7, String str8, SerializationConstructorMarker serializationConstructorMarker) {
        if (22 != (i & 22)) {
            PluginExceptionsKt.throwMissingFieldException(i, 22, ClienteNotificacionesDTO$$serializer.INSTANCE.getDescriptor());
        }
        this.idNotificacion = (i & 1) == 0 ? 0 : i2;
        this.titulo = str;
        this.notificacion = str2;
        if ((i & 8) == 0) {
            this.fechaProgramada = null;
        } else {
            this.fechaProgramada = str3;
        }
        this.leido = z;
        if ((i & 32) == 0) {
            this.fechaLeido = null;
        } else {
            this.fechaLeido = str4;
        }
        if ((i & 64) == 0) {
            this.pantalla = null;
        } else {
            this.pantalla = str5;
        }
        if ((i & 128) == 0) {
            this.metadata = null;
        } else {
            this.metadata = str6;
        }
        if ((i & 256) == 0) {
            this.topico = null;
        } else {
            this.topico = str7;
        }
        if ((i & 512) == 0) {
            this.clientesEspecificos = null;
        } else {
            this.clientesEspecificos = str8;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(ClienteNotificacionesDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.idNotificacion != 0) {
            output.encodeIntElement(serialDesc, 0, self.idNotificacion);
        }
        output.encodeStringElement(serialDesc, 1, self.titulo);
        output.encodeStringElement(serialDesc, 2, self.notificacion);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.fechaProgramada != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.fechaProgramada);
        }
        output.encodeBooleanElement(serialDesc, 4, self.leido);
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.fechaLeido != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.fechaLeido);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.pantalla != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.pantalla);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.metadata != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.metadata);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.topico != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.topico);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 9) && self.clientesEspecificos == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.clientesEspecificos);
    }

    public ClienteNotificacionesDTO(int i, String titulo, String notificacion, String str, boolean z, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(notificacion, "notificacion");
        this.idNotificacion = i;
        this.titulo = titulo;
        this.notificacion = notificacion;
        this.fechaProgramada = str;
        this.leido = z;
        this.fechaLeido = str2;
        this.pantalla = str3;
        this.metadata = str4;
        this.topico = str5;
        this.clientesEspecificos = str6;
    }

    public /* synthetic */ ClienteNotificacionesDTO(int i, String str, String str2, String str3, boolean z, String str4, String str5, String str6, String str7, String str8, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, str, str2, (i2 & 8) != 0 ? null : str3, z, (i2 & 32) != 0 ? null : str4, (i2 & 64) != 0 ? null : str5, (i2 & 128) != 0 ? null : str6, (i2 & 256) != 0 ? null : str7, (i2 & 512) != 0 ? null : str8);
    }

    public final int getIdNotificacion() {
        return this.idNotificacion;
    }

    public final String getTitulo() {
        return this.titulo;
    }

    public final String getNotificacion() {
        return this.notificacion;
    }

    public final String getFechaProgramada() {
        return this.fechaProgramada;
    }

    public final boolean getLeido() {
        return this.leido;
    }

    public final String getFechaLeido() {
        return this.fechaLeido;
    }

    public final String getPantalla() {
        return this.pantalla;
    }

    public final String getMetadata() {
        return this.metadata;
    }

    public final String getTopico() {
        return this.topico;
    }

    public final String getClientesEspecificos() {
        return this.clientesEspecificos;
    }
}
