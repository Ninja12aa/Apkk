package com.grupopakar.zapateriaspakarapp.dto;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: UserAddressDTO.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\bQ\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 y2\u00020\u0001:\u0002xyBã\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001b\u0010\u001cBë\u0001\b\u0010\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0010\u0012\u0006\u0010\u0018\u001a\u00020\u0010\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u001b\u0010 J\u0010\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\"J\t\u0010U\u001a\u00020\u0005HÆ\u0003J\t\u0010V\u001a\u00020\u0005HÆ\u0003J\t\u0010W\u001a\u00020\u0005HÆ\u0003J\t\u0010X\u001a\u00020\u0005HÆ\u0003J\t\u0010Y\u001a\u00020\u0005HÆ\u0003J\t\u0010Z\u001a\u00020\u0005HÆ\u0003J\t\u0010[\u001a\u00020\u0005HÆ\u0003J\t\u0010\\\u001a\u00020\u0005HÆ\u0003J\t\u0010]\u001a\u00020\u0005HÆ\u0003J\t\u0010^\u001a\u00020\u0005HÆ\u0003J\t\u0010_\u001a\u00020\u0010HÆ\u0003J\t\u0010`\u001a\u00020\u0005HÆ\u0003J\t\u0010a\u001a\u00020\u0005HÆ\u0003J\t\u0010b\u001a\u00020\u0005HÆ\u0003J\t\u0010c\u001a\u00020\u0010HÆ\u0003J\t\u0010d\u001a\u00020\u0010HÆ\u0003J\t\u0010e\u001a\u00020\u0010HÆ\u0003J\t\u0010f\u001a\u00020\u0010HÆ\u0003J\t\u0010g\u001a\u00020\u0010HÆ\u0003J\t\u0010h\u001a\u00020\u0005HÆ\u0003J\t\u0010i\u001a\u00020\u0005HÆ\u0003Jì\u0001\u0010j\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u00102\b\b\u0002\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010kJ\u0013\u0010l\u001a\u00020\u00102\b\u0010m\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010n\u001a\u00020\u0003HÖ\u0001J\t\u0010o\u001a\u00020\u0005HÖ\u0001J%\u0010p\u001a\u00020q2\u0006\u0010r\u001a\u00020\u00002\u0006\u0010s\u001a\u00020t2\u0006\u0010u\u001a\u00020vH\u0001¢\u0006\u0002\bwR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010'\"\u0004\b+\u0010)R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010'\"\u0004\b-\u0010)R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010'\"\u0004\b/\u0010)R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010'\"\u0004\b1\u0010)R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010'\"\u0004\b3\u0010)R\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010'\"\u0004\b5\u0010)R\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010'\"\u0004\b7\u0010)R\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010'\"\u0004\b9\u0010)R\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010'\"\u0004\b;\u0010)R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010'\"\u0004\bA\u0010)R\u001a\u0010\u0012\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010'\"\u0004\bC\u0010)R\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010'\"\u0004\bE\u0010)R\u001a\u0010\u0014\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010=\"\u0004\bG\u0010?R\u001a\u0010\u0015\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010=\"\u0004\bI\u0010?R\u001a\u0010\u0016\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010=\"\u0004\bK\u0010?R\u001a\u0010\u0017\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010=\"\u0004\bM\u0010?R\u001a\u0010\u0018\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010=\"\u0004\bO\u0010?R\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010'\"\u0004\bQ\u0010)R\u001a\u0010\u001a\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010'\"\u0004\bS\u0010)¨\u0006z"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/UserAddressDTO;", "", "idDireccion", "", "idCliente", "", "alias", "nombreCompleto", "telefono", "fechaCreacion", "codigoPostal", "colonia", "calle", "numExt", "numInt", "sn", "", "municipio", "estado", "referencia", "principal", "casa", "trabajo", "tienda", "otro", "entreCalles", "abbCamino", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZZLjava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZZLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIdDireccion", "()Ljava/lang/Integer;", "setIdDireccion", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getIdCliente", "()Ljava/lang/String;", "setIdCliente", "(Ljava/lang/String;)V", "getAlias", "setAlias", "getNombreCompleto", "setNombreCompleto", "getTelefono", "setTelefono", "getFechaCreacion", "setFechaCreacion", "getCodigoPostal", "setCodigoPostal", "getColonia", "setColonia", "getCalle", "setCalle", "getNumExt", "setNumExt", "getNumInt", "setNumInt", "getSn", "()Z", "setSn", "(Z)V", "getMunicipio", "setMunicipio", "getEstado", "setEstado", "getReferencia", "setReferencia", "getPrincipal", "setPrincipal", "getCasa", "setCasa", "getTrabajo", "setTrabajo", "getTienda", "setTienda", "getOtro", "setOtro", "getEntreCalles", "setEntreCalles", "getAbbCamino", "setAbbCamino", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZZLjava/lang/String;Ljava/lang/String;)Lcom/grupopakar/zapateriaspakarapp/dto/UserAddressDTO;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class UserAddressDTO {
    private String abbCamino;
    private String alias;
    private String calle;
    private boolean casa;
    private String codigoPostal;
    private String colonia;
    private String entreCalles;
    private String estado;
    private String fechaCreacion;
    private String idCliente;
    private Integer idDireccion;
    private String municipio;
    private String nombreCompleto;
    private String numExt;
    private String numInt;
    private boolean otro;
    private boolean principal;
    private String referencia;
    private boolean sn;
    private String telefono;
    private boolean tienda;
    private boolean trabajo;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* renamed from: component1, reason: from getter */
    public final Integer getIdDireccion() {
        return this.idDireccion;
    }

    /* renamed from: component10, reason: from getter */
    public final String getNumExt() {
        return this.numExt;
    }

    /* renamed from: component11, reason: from getter */
    public final String getNumInt() {
        return this.numInt;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getSn() {
        return this.sn;
    }

    /* renamed from: component13, reason: from getter */
    public final String getMunicipio() {
        return this.municipio;
    }

    /* renamed from: component14, reason: from getter */
    public final String getEstado() {
        return this.estado;
    }

    /* renamed from: component15, reason: from getter */
    public final String getReferencia() {
        return this.referencia;
    }

    /* renamed from: component16, reason: from getter */
    public final boolean getPrincipal() {
        return this.principal;
    }

    /* renamed from: component17, reason: from getter */
    public final boolean getCasa() {
        return this.casa;
    }

    /* renamed from: component18, reason: from getter */
    public final boolean getTrabajo() {
        return this.trabajo;
    }

    /* renamed from: component19, reason: from getter */
    public final boolean getTienda() {
        return this.tienda;
    }

    /* renamed from: component2, reason: from getter */
    public final String getIdCliente() {
        return this.idCliente;
    }

    /* renamed from: component20, reason: from getter */
    public final boolean getOtro() {
        return this.otro;
    }

    /* renamed from: component21, reason: from getter */
    public final String getEntreCalles() {
        return this.entreCalles;
    }

    /* renamed from: component22, reason: from getter */
    public final String getAbbCamino() {
        return this.abbCamino;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAlias() {
        return this.alias;
    }

    /* renamed from: component4, reason: from getter */
    public final String getNombreCompleto() {
        return this.nombreCompleto;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTelefono() {
        return this.telefono;
    }

    /* renamed from: component6, reason: from getter */
    public final String getFechaCreacion() {
        return this.fechaCreacion;
    }

    /* renamed from: component7, reason: from getter */
    public final String getCodigoPostal() {
        return this.codigoPostal;
    }

    /* renamed from: component8, reason: from getter */
    public final String getColonia() {
        return this.colonia;
    }

    /* renamed from: component9, reason: from getter */
    public final String getCalle() {
        return this.calle;
    }

    public final UserAddressDTO copy(Integer idDireccion, String idCliente, String alias, String nombreCompleto, String telefono, String fechaCreacion, String codigoPostal, String colonia, String calle, String numExt, String numInt, boolean sn, String municipio, String estado, String referencia, boolean principal, boolean casa, boolean trabajo, boolean tienda, boolean otro, String entreCalles, String abbCamino) {
        Intrinsics.checkNotNullParameter(idCliente, "idCliente");
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(nombreCompleto, "nombreCompleto");
        Intrinsics.checkNotNullParameter(telefono, "telefono");
        Intrinsics.checkNotNullParameter(fechaCreacion, "fechaCreacion");
        Intrinsics.checkNotNullParameter(codigoPostal, "codigoPostal");
        Intrinsics.checkNotNullParameter(colonia, "colonia");
        Intrinsics.checkNotNullParameter(calle, "calle");
        Intrinsics.checkNotNullParameter(numExt, "numExt");
        Intrinsics.checkNotNullParameter(numInt, "numInt");
        Intrinsics.checkNotNullParameter(municipio, "municipio");
        Intrinsics.checkNotNullParameter(estado, "estado");
        Intrinsics.checkNotNullParameter(referencia, "referencia");
        Intrinsics.checkNotNullParameter(entreCalles, "entreCalles");
        Intrinsics.checkNotNullParameter(abbCamino, "abbCamino");
        return new UserAddressDTO(idDireccion, idCliente, alias, nombreCompleto, telefono, fechaCreacion, codigoPostal, colonia, calle, numExt, numInt, sn, municipio, estado, referencia, principal, casa, trabajo, tienda, otro, entreCalles, abbCamino);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserAddressDTO)) {
            return false;
        }
        UserAddressDTO userAddressDTO = (UserAddressDTO) other;
        return Intrinsics.areEqual(this.idDireccion, userAddressDTO.idDireccion) && Intrinsics.areEqual(this.idCliente, userAddressDTO.idCliente) && Intrinsics.areEqual(this.alias, userAddressDTO.alias) && Intrinsics.areEqual(this.nombreCompleto, userAddressDTO.nombreCompleto) && Intrinsics.areEqual(this.telefono, userAddressDTO.telefono) && Intrinsics.areEqual(this.fechaCreacion, userAddressDTO.fechaCreacion) && Intrinsics.areEqual(this.codigoPostal, userAddressDTO.codigoPostal) && Intrinsics.areEqual(this.colonia, userAddressDTO.colonia) && Intrinsics.areEqual(this.calle, userAddressDTO.calle) && Intrinsics.areEqual(this.numExt, userAddressDTO.numExt) && Intrinsics.areEqual(this.numInt, userAddressDTO.numInt) && this.sn == userAddressDTO.sn && Intrinsics.areEqual(this.municipio, userAddressDTO.municipio) && Intrinsics.areEqual(this.estado, userAddressDTO.estado) && Intrinsics.areEqual(this.referencia, userAddressDTO.referencia) && this.principal == userAddressDTO.principal && this.casa == userAddressDTO.casa && this.trabajo == userAddressDTO.trabajo && this.tienda == userAddressDTO.tienda && this.otro == userAddressDTO.otro && Intrinsics.areEqual(this.entreCalles, userAddressDTO.entreCalles) && Intrinsics.areEqual(this.abbCamino, userAddressDTO.abbCamino);
    }

    public int hashCode() {
        Integer num = this.idDireccion;
        return ((((((((((((((((((((((((((((((((((((((((((num == null ? 0 : num.hashCode()) * 31) + this.idCliente.hashCode()) * 31) + this.alias.hashCode()) * 31) + this.nombreCompleto.hashCode()) * 31) + this.telefono.hashCode()) * 31) + this.fechaCreacion.hashCode()) * 31) + this.codigoPostal.hashCode()) * 31) + this.colonia.hashCode()) * 31) + this.calle.hashCode()) * 31) + this.numExt.hashCode()) * 31) + this.numInt.hashCode()) * 31) + Boolean.hashCode(this.sn)) * 31) + this.municipio.hashCode()) * 31) + this.estado.hashCode()) * 31) + this.referencia.hashCode()) * 31) + Boolean.hashCode(this.principal)) * 31) + Boolean.hashCode(this.casa)) * 31) + Boolean.hashCode(this.trabajo)) * 31) + Boolean.hashCode(this.tienda)) * 31) + Boolean.hashCode(this.otro)) * 31) + this.entreCalles.hashCode()) * 31) + this.abbCamino.hashCode();
    }

    public String toString() {
        return "UserAddressDTO(idDireccion=" + this.idDireccion + ", idCliente=" + this.idCliente + ", alias=" + this.alias + ", nombreCompleto=" + this.nombreCompleto + ", telefono=" + this.telefono + ", fechaCreacion=" + this.fechaCreacion + ", codigoPostal=" + this.codigoPostal + ", colonia=" + this.colonia + ", calle=" + this.calle + ", numExt=" + this.numExt + ", numInt=" + this.numInt + ", sn=" + this.sn + ", municipio=" + this.municipio + ", estado=" + this.estado + ", referencia=" + this.referencia + ", principal=" + this.principal + ", casa=" + this.casa + ", trabajo=" + this.trabajo + ", tienda=" + this.tienda + ", otro=" + this.otro + ", entreCalles=" + this.entreCalles + ", abbCamino=" + this.abbCamino + ")";
    }

    /* compiled from: UserAddressDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/UserAddressDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/UserAddressDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<UserAddressDTO> serializer() {
            return UserAddressDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ UserAddressDTO(int i, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, String str11, String str12, String str13, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str14, String str15, SerializationConstructorMarker serializationConstructorMarker) {
        if (32768 != (i & 32768)) {
            PluginExceptionsKt.throwMissingFieldException(i, 32768, UserAddressDTO$$serializer.INSTANCE.getDescriptor());
        }
        this.idDireccion = (i & 1) == 0 ? null : num;
        if ((i & 2) == 0) {
            this.idCliente = "";
        } else {
            this.idCliente = str;
        }
        if ((i & 4) == 0) {
            this.alias = "";
        } else {
            this.alias = str2;
        }
        if ((i & 8) == 0) {
            this.nombreCompleto = "";
        } else {
            this.nombreCompleto = str3;
        }
        if ((i & 16) == 0) {
            this.telefono = "";
        } else {
            this.telefono = str4;
        }
        if ((i & 32) == 0) {
            this.fechaCreacion = "";
        } else {
            this.fechaCreacion = str5;
        }
        if ((i & 64) == 0) {
            this.codigoPostal = "";
        } else {
            this.codigoPostal = str6;
        }
        if ((i & 128) == 0) {
            this.colonia = "";
        } else {
            this.colonia = str7;
        }
        if ((i & 256) == 0) {
            this.calle = "";
        } else {
            this.calle = str8;
        }
        if ((i & 512) == 0) {
            this.numExt = "";
        } else {
            this.numExt = str9;
        }
        if ((i & 1024) == 0) {
            this.numInt = "";
        } else {
            this.numInt = str10;
        }
        if ((i & 2048) == 0) {
            this.sn = false;
        } else {
            this.sn = z;
        }
        if ((i & 4096) == 0) {
            this.municipio = "";
        } else {
            this.municipio = str11;
        }
        if ((i & 8192) == 0) {
            this.estado = "";
        } else {
            this.estado = str12;
        }
        if ((i & 16384) == 0) {
            this.referencia = "";
        } else {
            this.referencia = str13;
        }
        this.principal = z2;
        if ((65536 & i) == 0) {
            this.casa = false;
        } else {
            this.casa = z3;
        }
        if ((131072 & i) == 0) {
            this.trabajo = false;
        } else {
            this.trabajo = z4;
        }
        if ((262144 & i) == 0) {
            this.tienda = false;
        } else {
            this.tienda = z5;
        }
        if ((524288 & i) == 0) {
            this.otro = false;
        } else {
            this.otro = z6;
        }
        if ((1048576 & i) == 0) {
            this.entreCalles = "";
        } else {
            this.entreCalles = str14;
        }
        if ((i & 2097152) == 0) {
            this.abbCamino = "";
        } else {
            this.abbCamino = str15;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(UserAddressDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.idDireccion != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, IntSerializer.INSTANCE, self.idDireccion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.idCliente, "")) {
            output.encodeStringElement(serialDesc, 1, self.idCliente);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.alias, "")) {
            output.encodeStringElement(serialDesc, 2, self.alias);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.nombreCompleto, "")) {
            output.encodeStringElement(serialDesc, 3, self.nombreCompleto);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.telefono, "")) {
            output.encodeStringElement(serialDesc, 4, self.telefono);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.fechaCreacion, "")) {
            output.encodeStringElement(serialDesc, 5, self.fechaCreacion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.codigoPostal, "")) {
            output.encodeStringElement(serialDesc, 6, self.codigoPostal);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.colonia, "")) {
            output.encodeStringElement(serialDesc, 7, self.colonia);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.calle, "")) {
            output.encodeStringElement(serialDesc, 8, self.calle);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || !Intrinsics.areEqual(self.numExt, "")) {
            output.encodeStringElement(serialDesc, 9, self.numExt);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || !Intrinsics.areEqual(self.numInt, "")) {
            output.encodeStringElement(serialDesc, 10, self.numInt);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.sn) {
            output.encodeBooleanElement(serialDesc, 11, self.sn);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || !Intrinsics.areEqual(self.municipio, "")) {
            output.encodeStringElement(serialDesc, 12, self.municipio);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || !Intrinsics.areEqual(self.estado, "")) {
            output.encodeStringElement(serialDesc, 13, self.estado);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || !Intrinsics.areEqual(self.referencia, "")) {
            output.encodeStringElement(serialDesc, 14, self.referencia);
        }
        output.encodeBooleanElement(serialDesc, 15, self.principal);
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.casa) {
            output.encodeBooleanElement(serialDesc, 16, self.casa);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.trabajo) {
            output.encodeBooleanElement(serialDesc, 17, self.trabajo);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || self.tienda) {
            output.encodeBooleanElement(serialDesc, 18, self.tienda);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 19) || self.otro) {
            output.encodeBooleanElement(serialDesc, 19, self.otro);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 20) || !Intrinsics.areEqual(self.entreCalles, "")) {
            output.encodeStringElement(serialDesc, 20, self.entreCalles);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 21) && Intrinsics.areEqual(self.abbCamino, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 21, self.abbCamino);
    }

    public UserAddressDTO(Integer num, String idCliente, String alias, String nombreCompleto, String telefono, String fechaCreacion, String codigoPostal, String colonia, String calle, String numExt, String numInt, boolean z, String municipio, String estado, String referencia, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String entreCalles, String abbCamino) {
        Intrinsics.checkNotNullParameter(idCliente, "idCliente");
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(nombreCompleto, "nombreCompleto");
        Intrinsics.checkNotNullParameter(telefono, "telefono");
        Intrinsics.checkNotNullParameter(fechaCreacion, "fechaCreacion");
        Intrinsics.checkNotNullParameter(codigoPostal, "codigoPostal");
        Intrinsics.checkNotNullParameter(colonia, "colonia");
        Intrinsics.checkNotNullParameter(calle, "calle");
        Intrinsics.checkNotNullParameter(numExt, "numExt");
        Intrinsics.checkNotNullParameter(numInt, "numInt");
        Intrinsics.checkNotNullParameter(municipio, "municipio");
        Intrinsics.checkNotNullParameter(estado, "estado");
        Intrinsics.checkNotNullParameter(referencia, "referencia");
        Intrinsics.checkNotNullParameter(entreCalles, "entreCalles");
        Intrinsics.checkNotNullParameter(abbCamino, "abbCamino");
        this.idDireccion = num;
        this.idCliente = idCliente;
        this.alias = alias;
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.fechaCreacion = fechaCreacion;
        this.codigoPostal = codigoPostal;
        this.colonia = colonia;
        this.calle = calle;
        this.numExt = numExt;
        this.numInt = numInt;
        this.sn = z;
        this.municipio = municipio;
        this.estado = estado;
        this.referencia = referencia;
        this.principal = z2;
        this.casa = z3;
        this.trabajo = z4;
        this.tienda = z5;
        this.otro = z6;
        this.entreCalles = entreCalles;
        this.abbCamino = abbCamino;
    }

    public /* synthetic */ UserAddressDTO(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, String str11, String str12, String str13, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str14, String str15, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5, (i & 64) != 0 ? "" : str6, (i & 128) != 0 ? "" : str7, (i & 256) != 0 ? "" : str8, (i & 512) != 0 ? "" : str9, (i & 1024) != 0 ? "" : str10, (i & 2048) != 0 ? false : z, (i & 4096) != 0 ? "" : str11, (i & 8192) != 0 ? "" : str12, (i & 16384) != 0 ? "" : str13, z2, (65536 & i) != 0 ? false : z3, (131072 & i) != 0 ? false : z4, (262144 & i) != 0 ? false : z5, (524288 & i) != 0 ? false : z6, (1048576 & i) != 0 ? "" : str14, (i & 2097152) != 0 ? "" : str15);
    }

    public final Integer getIdDireccion() {
        return this.idDireccion;
    }

    public final void setIdDireccion(Integer num) {
        this.idDireccion = num;
    }

    public final String getIdCliente() {
        return this.idCliente;
    }

    public final void setIdCliente(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.idCliente = str;
    }

    public final String getAlias() {
        return this.alias;
    }

    public final void setAlias(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.alias = str;
    }

    public final String getNombreCompleto() {
        return this.nombreCompleto;
    }

    public final void setNombreCompleto(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nombreCompleto = str;
    }

    public final String getTelefono() {
        return this.telefono;
    }

    public final void setTelefono(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.telefono = str;
    }

    public final String getFechaCreacion() {
        return this.fechaCreacion;
    }

    public final void setFechaCreacion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fechaCreacion = str;
    }

    public final String getCodigoPostal() {
        return this.codigoPostal;
    }

    public final void setCodigoPostal(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.codigoPostal = str;
    }

    public final String getColonia() {
        return this.colonia;
    }

    public final void setColonia(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.colonia = str;
    }

    public final String getCalle() {
        return this.calle;
    }

    public final void setCalle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.calle = str;
    }

    public final String getNumExt() {
        return this.numExt;
    }

    public final void setNumExt(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.numExt = str;
    }

    public final String getNumInt() {
        return this.numInt;
    }

    public final void setNumInt(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.numInt = str;
    }

    public final boolean getSn() {
        return this.sn;
    }

    public final void setSn(boolean z) {
        this.sn = z;
    }

    public final String getMunicipio() {
        return this.municipio;
    }

    public final void setMunicipio(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.municipio = str;
    }

    public final String getEstado() {
        return this.estado;
    }

    public final void setEstado(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.estado = str;
    }

    public final String getReferencia() {
        return this.referencia;
    }

    public final void setReferencia(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.referencia = str;
    }

    public final boolean getPrincipal() {
        return this.principal;
    }

    public final void setPrincipal(boolean z) {
        this.principal = z;
    }

    public final boolean getCasa() {
        return this.casa;
    }

    public final void setCasa(boolean z) {
        this.casa = z;
    }

    public final boolean getTrabajo() {
        return this.trabajo;
    }

    public final void setTrabajo(boolean z) {
        this.trabajo = z;
    }

    public final boolean getTienda() {
        return this.tienda;
    }

    public final void setTienda(boolean z) {
        this.tienda = z;
    }

    public final boolean getOtro() {
        return this.otro;
    }

    public final void setOtro(boolean z) {
        this.otro = z;
    }

    public final String getEntreCalles() {
        return this.entreCalles;
    }

    public final void setEntreCalles(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.entreCalles = str;
    }

    public final String getAbbCamino() {
        return this.abbCamino;
    }

    public final void setAbbCamino(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.abbCamino = str;
    }
}
