package com.grupopakar.zapateriaspakarapp.dto;

import androidx.camera.video.AudioStats;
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

/* compiled from: StoreDTO.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ^2\u00020\u0001:\u0002]^B¯\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003¢\u0006\u0004\b\u0014\u0010\u0015B·\u0001\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0014\u0010\u001aJ\b\u0010?\u001a\u00020\u0003H\u0016J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0006HÆ\u0003J\t\u0010C\u001a\u00020\u0006HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J±\u0001\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u0003HÆ\u0001J\u0013\u0010Q\u001a\u00020R2\b\u0010S\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010T\u001a\u00020\u0017HÖ\u0001J%\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020\u00002\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020[H\u0001¢\u0006\u0002\b\\R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\"\"\u0004\b&\u0010$R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001c\"\u0004\b(\u0010\u001eR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001c\"\u0004\b*\u0010\u001eR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001c\"\u0004\b,\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010\u001eR\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u0010\u001eR\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001c\"\u0004\b2\u0010\u001eR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001c\"\u0004\b4\u0010\u001eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001c\"\u0004\b6\u0010\u001eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001c\"\u0004\b8\u0010\u001eR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u001c\"\u0004\b:\u0010\u001eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u001c\"\u0004\b<\u0010\u001eR\u001a\u0010\u0013\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u001c\"\u0004\b>\u0010\u001e¨\u0006_"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/StoreDTO;", "", "idAlmacen", "", "nombrePublico", "latitud", "", "longitud", "whatsapp", "telefono", "telSinCosto", "horarioAtencion", "tipo", "direccion", "nombreEstado", "calle", "colonia", "municipio", "codigoPostal", "fotoFachada", "<init>", "(Ljava/lang/String;Ljava/lang/String;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIdAlmacen", "()Ljava/lang/String;", "setIdAlmacen", "(Ljava/lang/String;)V", "getNombrePublico", "setNombrePublico", "getLatitud", "()D", "setLatitud", "(D)V", "getLongitud", "setLongitud", "getWhatsapp", "setWhatsapp", "getTelefono", "setTelefono", "getTelSinCosto", "setTelSinCosto", "getHorarioAtencion", "setHorarioAtencion", "getTipo", "setTipo", "getDireccion", "setDireccion", "getNombreEstado", "setNombreEstado", "getCalle", "setCalle", "getColonia", "setColonia", "getMunicipio", "setMunicipio", "getCodigoPostal", "setCodigoPostal", "getFotoFachada", "setFotoFachada", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "", "other", "hashCode", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class StoreDTO {
    private String calle;
    private String codigoPostal;
    private String colonia;
    private String direccion;
    private String fotoFachada;
    private String horarioAtencion;
    private String idAlmacen;
    private double latitud;
    private double longitud;
    private String municipio;
    private String nombreEstado;
    private String nombrePublico;
    private String telSinCosto;
    private String telefono;
    private String tipo;
    private String whatsapp;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public StoreDTO() {
        this((String) null, (String) null, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 65535, (DefaultConstructorMarker) null);
    }

    /* renamed from: component1, reason: from getter */
    public final String getIdAlmacen() {
        return this.idAlmacen;
    }

    /* renamed from: component10, reason: from getter */
    public final String getDireccion() {
        return this.direccion;
    }

    /* renamed from: component11, reason: from getter */
    public final String getNombreEstado() {
        return this.nombreEstado;
    }

    /* renamed from: component12, reason: from getter */
    public final String getCalle() {
        return this.calle;
    }

    /* renamed from: component13, reason: from getter */
    public final String getColonia() {
        return this.colonia;
    }

    /* renamed from: component14, reason: from getter */
    public final String getMunicipio() {
        return this.municipio;
    }

    /* renamed from: component15, reason: from getter */
    public final String getCodigoPostal() {
        return this.codigoPostal;
    }

    /* renamed from: component16, reason: from getter */
    public final String getFotoFachada() {
        return this.fotoFachada;
    }

    /* renamed from: component2, reason: from getter */
    public final String getNombrePublico() {
        return this.nombrePublico;
    }

    /* renamed from: component3, reason: from getter */
    public final double getLatitud() {
        return this.latitud;
    }

    /* renamed from: component4, reason: from getter */
    public final double getLongitud() {
        return this.longitud;
    }

    /* renamed from: component5, reason: from getter */
    public final String getWhatsapp() {
        return this.whatsapp;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTelefono() {
        return this.telefono;
    }

    /* renamed from: component7, reason: from getter */
    public final String getTelSinCosto() {
        return this.telSinCosto;
    }

    /* renamed from: component8, reason: from getter */
    public final String getHorarioAtencion() {
        return this.horarioAtencion;
    }

    /* renamed from: component9, reason: from getter */
    public final String getTipo() {
        return this.tipo;
    }

    public final StoreDTO copy(String idAlmacen, String nombrePublico, double latitud, double longitud, String whatsapp, String telefono, String telSinCosto, String horarioAtencion, String tipo, String direccion, String nombreEstado, String calle, String colonia, String municipio, String codigoPostal, String fotoFachada) {
        Intrinsics.checkNotNullParameter(idAlmacen, "idAlmacen");
        Intrinsics.checkNotNullParameter(nombrePublico, "nombrePublico");
        Intrinsics.checkNotNullParameter(whatsapp, "whatsapp");
        Intrinsics.checkNotNullParameter(telefono, "telefono");
        Intrinsics.checkNotNullParameter(telSinCosto, "telSinCosto");
        Intrinsics.checkNotNullParameter(horarioAtencion, "horarioAtencion");
        Intrinsics.checkNotNullParameter(tipo, "tipo");
        Intrinsics.checkNotNullParameter(direccion, "direccion");
        Intrinsics.checkNotNullParameter(nombreEstado, "nombreEstado");
        Intrinsics.checkNotNullParameter(fotoFachada, "fotoFachada");
        return new StoreDTO(idAlmacen, nombrePublico, latitud, longitud, whatsapp, telefono, telSinCosto, horarioAtencion, tipo, direccion, nombreEstado, calle, colonia, municipio, codigoPostal, fotoFachada);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreDTO)) {
            return false;
        }
        StoreDTO storeDTO = (StoreDTO) other;
        return Intrinsics.areEqual(this.idAlmacen, storeDTO.idAlmacen) && Intrinsics.areEqual(this.nombrePublico, storeDTO.nombrePublico) && Double.compare(this.latitud, storeDTO.latitud) == 0 && Double.compare(this.longitud, storeDTO.longitud) == 0 && Intrinsics.areEqual(this.whatsapp, storeDTO.whatsapp) && Intrinsics.areEqual(this.telefono, storeDTO.telefono) && Intrinsics.areEqual(this.telSinCosto, storeDTO.telSinCosto) && Intrinsics.areEqual(this.horarioAtencion, storeDTO.horarioAtencion) && Intrinsics.areEqual(this.tipo, storeDTO.tipo) && Intrinsics.areEqual(this.direccion, storeDTO.direccion) && Intrinsics.areEqual(this.nombreEstado, storeDTO.nombreEstado) && Intrinsics.areEqual(this.calle, storeDTO.calle) && Intrinsics.areEqual(this.colonia, storeDTO.colonia) && Intrinsics.areEqual(this.municipio, storeDTO.municipio) && Intrinsics.areEqual(this.codigoPostal, storeDTO.codigoPostal) && Intrinsics.areEqual(this.fotoFachada, storeDTO.fotoFachada);
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((((((this.idAlmacen.hashCode() * 31) + this.nombrePublico.hashCode()) * 31) + Double.hashCode(this.latitud)) * 31) + Double.hashCode(this.longitud)) * 31) + this.whatsapp.hashCode()) * 31) + this.telefono.hashCode()) * 31) + this.telSinCosto.hashCode()) * 31) + this.horarioAtencion.hashCode()) * 31) + this.tipo.hashCode()) * 31) + this.direccion.hashCode()) * 31) + this.nombreEstado.hashCode()) * 31;
        String str = this.calle;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.colonia;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.municipio;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.codigoPostal;
        return ((hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.fotoFachada.hashCode();
    }

    /* compiled from: StoreDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/StoreDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/StoreDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<StoreDTO> serializer() {
            return StoreDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ StoreDTO(int i, String str, String str2, double d, double d2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.idAlmacen = "";
        } else {
            this.idAlmacen = str;
        }
        if ((i & 2) == 0) {
            this.nombrePublico = "";
        } else {
            this.nombrePublico = str2;
        }
        int i2 = i & 4;
        double d3 = AudioStats.AUDIO_AMPLITUDE_NONE;
        if (i2 == 0) {
            this.latitud = AudioStats.AUDIO_AMPLITUDE_NONE;
        } else {
            this.latitud = d;
        }
        this.longitud = (i & 8) != 0 ? d2 : d3;
        if ((i & 16) == 0) {
            this.whatsapp = "";
        } else {
            this.whatsapp = str3;
        }
        if ((i & 32) == 0) {
            this.telefono = "";
        } else {
            this.telefono = str4;
        }
        if ((i & 64) == 0) {
            this.telSinCosto = "";
        } else {
            this.telSinCosto = str5;
        }
        if ((i & 128) == 0) {
            this.horarioAtencion = "";
        } else {
            this.horarioAtencion = str6;
        }
        if ((i & 256) == 0) {
            this.tipo = "";
        } else {
            this.tipo = str7;
        }
        if ((i & 512) == 0) {
            this.direccion = "";
        } else {
            this.direccion = str8;
        }
        if ((i & 1024) == 0) {
            this.nombreEstado = "";
        } else {
            this.nombreEstado = str9;
        }
        if ((i & 2048) == 0) {
            this.calle = null;
        } else {
            this.calle = str10;
        }
        if ((i & 4096) == 0) {
            this.colonia = null;
        } else {
            this.colonia = str11;
        }
        if ((i & 8192) == 0) {
            this.municipio = null;
        } else {
            this.municipio = str12;
        }
        if ((i & 16384) == 0) {
            this.codigoPostal = null;
        } else {
            this.codigoPostal = str13;
        }
        if ((i & 32768) == 0) {
            this.fotoFachada = "";
        } else {
            this.fotoFachada = str14;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(StoreDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.idAlmacen, "")) {
            output.encodeStringElement(serialDesc, 0, self.idAlmacen);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.nombrePublico, "")) {
            output.encodeStringElement(serialDesc, 1, self.nombrePublico);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || Double.compare(self.latitud, AudioStats.AUDIO_AMPLITUDE_NONE) != 0) {
            output.encodeDoubleElement(serialDesc, 2, self.latitud);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || Double.compare(self.longitud, AudioStats.AUDIO_AMPLITUDE_NONE) != 0) {
            output.encodeDoubleElement(serialDesc, 3, self.longitud);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.whatsapp, "")) {
            output.encodeStringElement(serialDesc, 4, self.whatsapp);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.telefono, "")) {
            output.encodeStringElement(serialDesc, 5, self.telefono);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.telSinCosto, "")) {
            output.encodeStringElement(serialDesc, 6, self.telSinCosto);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.horarioAtencion, "")) {
            output.encodeStringElement(serialDesc, 7, self.horarioAtencion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.tipo, "")) {
            output.encodeStringElement(serialDesc, 8, self.tipo);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || !Intrinsics.areEqual(self.direccion, "")) {
            output.encodeStringElement(serialDesc, 9, self.direccion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || !Intrinsics.areEqual(self.nombreEstado, "")) {
            output.encodeStringElement(serialDesc, 10, self.nombreEstado);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.calle != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.calle);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.colonia != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, StringSerializer.INSTANCE, self.colonia);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.municipio != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, StringSerializer.INSTANCE, self.municipio);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.codigoPostal != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, StringSerializer.INSTANCE, self.codigoPostal);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 15) && Intrinsics.areEqual(self.fotoFachada, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 15, self.fotoFachada);
    }

    public StoreDTO(String idAlmacen, String nombrePublico, double d, double d2, String whatsapp, String telefono, String telSinCosto, String horarioAtencion, String tipo, String direccion, String nombreEstado, String str, String str2, String str3, String str4, String fotoFachada) {
        Intrinsics.checkNotNullParameter(idAlmacen, "idAlmacen");
        Intrinsics.checkNotNullParameter(nombrePublico, "nombrePublico");
        Intrinsics.checkNotNullParameter(whatsapp, "whatsapp");
        Intrinsics.checkNotNullParameter(telefono, "telefono");
        Intrinsics.checkNotNullParameter(telSinCosto, "telSinCosto");
        Intrinsics.checkNotNullParameter(horarioAtencion, "horarioAtencion");
        Intrinsics.checkNotNullParameter(tipo, "tipo");
        Intrinsics.checkNotNullParameter(direccion, "direccion");
        Intrinsics.checkNotNullParameter(nombreEstado, "nombreEstado");
        Intrinsics.checkNotNullParameter(fotoFachada, "fotoFachada");
        this.idAlmacen = idAlmacen;
        this.nombrePublico = nombrePublico;
        this.latitud = d;
        this.longitud = d2;
        this.whatsapp = whatsapp;
        this.telefono = telefono;
        this.telSinCosto = telSinCosto;
        this.horarioAtencion = horarioAtencion;
        this.tipo = tipo;
        this.direccion = direccion;
        this.nombreEstado = nombreEstado;
        this.calle = str;
        this.colonia = str2;
        this.municipio = str3;
        this.codigoPostal = str4;
        this.fotoFachada = fotoFachada;
    }

    public /* synthetic */ StoreDTO(String str, String str2, double d, double d2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? 0.0d : d, (i & 8) == 0 ? d2 : AudioStats.AUDIO_AMPLITUDE_NONE, (i & 16) != 0 ? "" : str3, (i & 32) != 0 ? "" : str4, (i & 64) != 0 ? "" : str5, (i & 128) != 0 ? "" : str6, (i & 256) != 0 ? "" : str7, (i & 512) != 0 ? "" : str8, (i & 1024) != 0 ? "" : str9, (i & 2048) != 0 ? null : str10, (i & 4096) != 0 ? null : str11, (i & 8192) != 0 ? null : str12, (i & 16384) == 0 ? str13 : null, (i & 32768) != 0 ? "" : str14);
    }

    public final String getIdAlmacen() {
        return this.idAlmacen;
    }

    public final void setIdAlmacen(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.idAlmacen = str;
    }

    public final String getNombrePublico() {
        return this.nombrePublico;
    }

    public final void setNombrePublico(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nombrePublico = str;
    }

    public final double getLatitud() {
        return this.latitud;
    }

    public final void setLatitud(double d) {
        this.latitud = d;
    }

    public final double getLongitud() {
        return this.longitud;
    }

    public final void setLongitud(double d) {
        this.longitud = d;
    }

    public final String getWhatsapp() {
        return this.whatsapp;
    }

    public final void setWhatsapp(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.whatsapp = str;
    }

    public final String getTelefono() {
        return this.telefono;
    }

    public final void setTelefono(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.telefono = str;
    }

    public final String getTelSinCosto() {
        return this.telSinCosto;
    }

    public final void setTelSinCosto(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.telSinCosto = str;
    }

    public final String getHorarioAtencion() {
        return this.horarioAtencion;
    }

    public final void setHorarioAtencion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.horarioAtencion = str;
    }

    public final String getTipo() {
        return this.tipo;
    }

    public final void setTipo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tipo = str;
    }

    public final String getDireccion() {
        return this.direccion;
    }

    public final void setDireccion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.direccion = str;
    }

    public final String getNombreEstado() {
        return this.nombreEstado;
    }

    public final void setNombreEstado(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nombreEstado = str;
    }

    public final String getCalle() {
        return this.calle;
    }

    public final void setCalle(String str) {
        this.calle = str;
    }

    public final String getColonia() {
        return this.colonia;
    }

    public final void setColonia(String str) {
        this.colonia = str;
    }

    public final String getMunicipio() {
        return this.municipio;
    }

    public final void setMunicipio(String str) {
        this.municipio = str;
    }

    public final String getCodigoPostal() {
        return this.codigoPostal;
    }

    public final void setCodigoPostal(String str) {
        this.codigoPostal = str;
    }

    public final String getFotoFachada() {
        return this.fotoFachada;
    }

    public final void setFotoFachada(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fotoFachada = str;
    }

    public String toString() {
        if (this.nombrePublico.length() == 0) {
            return this.direccion;
        }
        return this.nombrePublico + " / " + this.direccion;
    }
}
