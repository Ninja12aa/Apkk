package com.grupopakar.zapateriaspakarapp.dto;

import com.google.android.gms.common.internal.ImagesContract;
import com.grupopakar.zapateriaspakarapp.enums.ActionCollection;
import java.util.Iterator;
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

/* compiled from: CollectionDTO.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ]2\u00020\u0001:\u0002\\]B\u009f\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0015B£\u0001\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0014\u0010\u0019J\u0006\u0010>\u001a\u00020?J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0006HÆ\u0003J\t\u0010C\u001a\u00020\u0006HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0006HÆ\u0003J\t\u0010F\u001a\u00020\u0006HÆ\u0003J\t\u0010G\u001a\u00020\u0006HÆ\u0003J\t\u0010H\u001a\u00020\rHÆ\u0003J\t\u0010I\u001a\u00020\rHÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0006HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0006HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0006HÆ\u0003J¡\u0001\u0010O\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010P\u001a\u00020\r2\b\u0010Q\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010R\u001a\u00020\u0003HÖ\u0001J\t\u0010S\u001a\u00020\u0006HÖ\u0001J%\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020\u00002\u0006\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020ZH\u0001¢\u0006\u0002\b[R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001b\"\u0004\b'\u0010\u001dR\u001a\u0010\t\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R\u001a\u0010\n\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010!\"\u0004\b+\u0010#R\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010!\"\u0004\b-\u0010#R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u0010\u000e\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010/\"\u0004\b3\u00101R\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001b\"\u0004\b5\u0010\u001dR\u001a\u0010\u0010\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010!\"\u0004\b7\u0010#R\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001b\"\u0004\b9\u0010\u001dR\u001a\u0010\u0012\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010!\"\u0004\b;\u0010#R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010!\"\u0004\b=\u0010#¨\u0006^"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/CollectionDTO;", "", "idColeccion", "", "idLista", "titulo", "", "descripcion", "accion", "reglas", "estatus", ImagesContract.URL, "esCarrusel", "", "esCliente", "orden", "fechaCreacion", "plantillaMenu", "metadata", "carrusel", "<init>", "(IILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIdColeccion", "()I", "setIdColeccion", "(I)V", "getIdLista", "setIdLista", "getTitulo", "()Ljava/lang/String;", "setTitulo", "(Ljava/lang/String;)V", "getDescripcion", "setDescripcion", "getAccion", "setAccion", "getReglas", "setReglas", "getEstatus", "setEstatus", "getUrl", "setUrl", "getEsCarrusel", "()Z", "setEsCarrusel", "(Z)V", "getEsCliente", "setEsCliente", "getOrden", "setOrden", "getFechaCreacion", "setFechaCreacion", "getPlantillaMenu", "setPlantillaMenu", "getMetadata", "setMetadata", "getCarrusel", "setCarrusel", "getAccionEnum", "Lcom/grupopakar/zapateriaspakarapp/enums/ActionCollection;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class CollectionDTO {
    private int accion;
    private String carrusel;
    private String descripcion;
    private boolean esCarrusel;
    private boolean esCliente;
    private String estatus;
    private String fechaCreacion;
    private int idColeccion;
    private int idLista;
    private String metadata;
    private int orden;
    private int plantillaMenu;
    private String reglas;
    private String titulo;
    private String url;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public CollectionDTO() {
        this(0, 0, (String) null, (String) null, 0, (String) null, (String) null, (String) null, false, false, 0, (String) null, 0, (String) null, (String) null, 32767, (DefaultConstructorMarker) null);
    }

    /* renamed from: component1, reason: from getter */
    public final int getIdColeccion() {
        return this.idColeccion;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getEsCliente() {
        return this.esCliente;
    }

    /* renamed from: component11, reason: from getter */
    public final int getOrden() {
        return this.orden;
    }

    /* renamed from: component12, reason: from getter */
    public final String getFechaCreacion() {
        return this.fechaCreacion;
    }

    /* renamed from: component13, reason: from getter */
    public final int getPlantillaMenu() {
        return this.plantillaMenu;
    }

    /* renamed from: component14, reason: from getter */
    public final String getMetadata() {
        return this.metadata;
    }

    /* renamed from: component15, reason: from getter */
    public final String getCarrusel() {
        return this.carrusel;
    }

    /* renamed from: component2, reason: from getter */
    public final int getIdLista() {
        return this.idLista;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTitulo() {
        return this.titulo;
    }

    /* renamed from: component4, reason: from getter */
    public final String getDescripcion() {
        return this.descripcion;
    }

    /* renamed from: component5, reason: from getter */
    public final int getAccion() {
        return this.accion;
    }

    /* renamed from: component6, reason: from getter */
    public final String getReglas() {
        return this.reglas;
    }

    /* renamed from: component7, reason: from getter */
    public final String getEstatus() {
        return this.estatus;
    }

    /* renamed from: component8, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getEsCarrusel() {
        return this.esCarrusel;
    }

    public final CollectionDTO copy(int idColeccion, int idLista, String titulo, String descripcion, int accion, String reglas, String estatus, String url, boolean esCarrusel, boolean esCliente, int orden, String fechaCreacion, int plantillaMenu, String metadata, String carrusel) {
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(descripcion, "descripcion");
        Intrinsics.checkNotNullParameter(reglas, "reglas");
        Intrinsics.checkNotNullParameter(estatus, "estatus");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fechaCreacion, "fechaCreacion");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new CollectionDTO(idColeccion, idLista, titulo, descripcion, accion, reglas, estatus, url, esCarrusel, esCliente, orden, fechaCreacion, plantillaMenu, metadata, carrusel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectionDTO)) {
            return false;
        }
        CollectionDTO collectionDTO = (CollectionDTO) other;
        return this.idColeccion == collectionDTO.idColeccion && this.idLista == collectionDTO.idLista && Intrinsics.areEqual(this.titulo, collectionDTO.titulo) && Intrinsics.areEqual(this.descripcion, collectionDTO.descripcion) && this.accion == collectionDTO.accion && Intrinsics.areEqual(this.reglas, collectionDTO.reglas) && Intrinsics.areEqual(this.estatus, collectionDTO.estatus) && Intrinsics.areEqual(this.url, collectionDTO.url) && this.esCarrusel == collectionDTO.esCarrusel && this.esCliente == collectionDTO.esCliente && this.orden == collectionDTO.orden && Intrinsics.areEqual(this.fechaCreacion, collectionDTO.fechaCreacion) && this.plantillaMenu == collectionDTO.plantillaMenu && Intrinsics.areEqual(this.metadata, collectionDTO.metadata) && Intrinsics.areEqual(this.carrusel, collectionDTO.carrusel);
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((((((((((((Integer.hashCode(this.idColeccion) * 31) + Integer.hashCode(this.idLista)) * 31) + this.titulo.hashCode()) * 31) + this.descripcion.hashCode()) * 31) + Integer.hashCode(this.accion)) * 31) + this.reglas.hashCode()) * 31) + this.estatus.hashCode()) * 31) + this.url.hashCode()) * 31) + Boolean.hashCode(this.esCarrusel)) * 31) + Boolean.hashCode(this.esCliente)) * 31) + Integer.hashCode(this.orden)) * 31) + this.fechaCreacion.hashCode()) * 31) + Integer.hashCode(this.plantillaMenu)) * 31) + this.metadata.hashCode()) * 31;
        String str = this.carrusel;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "CollectionDTO(idColeccion=" + this.idColeccion + ", idLista=" + this.idLista + ", titulo=" + this.titulo + ", descripcion=" + this.descripcion + ", accion=" + this.accion + ", reglas=" + this.reglas + ", estatus=" + this.estatus + ", url=" + this.url + ", esCarrusel=" + this.esCarrusel + ", esCliente=" + this.esCliente + ", orden=" + this.orden + ", fechaCreacion=" + this.fechaCreacion + ", plantillaMenu=" + this.plantillaMenu + ", metadata=" + this.metadata + ", carrusel=" + this.carrusel + ")";
    }

    /* compiled from: CollectionDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/CollectionDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/CollectionDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<CollectionDTO> serializer() {
            return CollectionDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CollectionDTO(int i, int i2, int i3, String str, String str2, int i4, String str3, String str4, String str5, boolean z, boolean z2, int i5, String str6, int i6, String str7, String str8, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.idColeccion = 0;
        } else {
            this.idColeccion = i2;
        }
        if ((i & 2) == 0) {
            this.idLista = 0;
        } else {
            this.idLista = i3;
        }
        if ((i & 4) == 0) {
            this.titulo = "";
        } else {
            this.titulo = str;
        }
        if ((i & 8) == 0) {
            this.descripcion = "";
        } else {
            this.descripcion = str2;
        }
        if ((i & 16) == 0) {
            this.accion = 0;
        } else {
            this.accion = i4;
        }
        if ((i & 32) == 0) {
            this.reglas = "";
        } else {
            this.reglas = str3;
        }
        if ((i & 64) == 0) {
            this.estatus = "";
        } else {
            this.estatus = str4;
        }
        if ((i & 128) == 0) {
            this.url = "";
        } else {
            this.url = str5;
        }
        if ((i & 256) == 0) {
            this.esCarrusel = false;
        } else {
            this.esCarrusel = z;
        }
        if ((i & 512) == 0) {
            this.esCliente = false;
        } else {
            this.esCliente = z2;
        }
        if ((i & 1024) == 0) {
            this.orden = 0;
        } else {
            this.orden = i5;
        }
        if ((i & 2048) == 0) {
            this.fechaCreacion = "";
        } else {
            this.fechaCreacion = str6;
        }
        if ((i & 4096) == 0) {
            this.plantillaMenu = 0;
        } else {
            this.plantillaMenu = i6;
        }
        if ((i & 8192) == 0) {
            this.metadata = "";
        } else {
            this.metadata = str7;
        }
        this.carrusel = (i & 16384) == 0 ? null : str8;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(CollectionDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.idColeccion != 0) {
            output.encodeIntElement(serialDesc, 0, self.idColeccion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.idLista != 0) {
            output.encodeIntElement(serialDesc, 1, self.idLista);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.titulo, "")) {
            output.encodeStringElement(serialDesc, 2, self.titulo);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.descripcion, "")) {
            output.encodeStringElement(serialDesc, 3, self.descripcion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.accion != 0) {
            output.encodeIntElement(serialDesc, 4, self.accion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.reglas, "")) {
            output.encodeStringElement(serialDesc, 5, self.reglas);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.estatus, "")) {
            output.encodeStringElement(serialDesc, 6, self.estatus);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.url, "")) {
            output.encodeStringElement(serialDesc, 7, self.url);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.esCarrusel) {
            output.encodeBooleanElement(serialDesc, 8, self.esCarrusel);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.esCliente) {
            output.encodeBooleanElement(serialDesc, 9, self.esCliente);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.orden != 0) {
            output.encodeIntElement(serialDesc, 10, self.orden);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || !Intrinsics.areEqual(self.fechaCreacion, "")) {
            output.encodeStringElement(serialDesc, 11, self.fechaCreacion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.plantillaMenu != 0) {
            output.encodeIntElement(serialDesc, 12, self.plantillaMenu);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || !Intrinsics.areEqual(self.metadata, "")) {
            output.encodeStringElement(serialDesc, 13, self.metadata);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 14) && self.carrusel == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 14, StringSerializer.INSTANCE, self.carrusel);
    }

    public CollectionDTO(int i, int i2, String titulo, String descripcion, int i3, String reglas, String estatus, String url, boolean z, boolean z2, int i4, String fechaCreacion, int i5, String metadata, String str) {
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(descripcion, "descripcion");
        Intrinsics.checkNotNullParameter(reglas, "reglas");
        Intrinsics.checkNotNullParameter(estatus, "estatus");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fechaCreacion, "fechaCreacion");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.idColeccion = i;
        this.idLista = i2;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.accion = i3;
        this.reglas = reglas;
        this.estatus = estatus;
        this.url = url;
        this.esCarrusel = z;
        this.esCliente = z2;
        this.orden = i4;
        this.fechaCreacion = fechaCreacion;
        this.plantillaMenu = i5;
        this.metadata = metadata;
        this.carrusel = str;
    }

    public /* synthetic */ CollectionDTO(int i, int i2, String str, String str2, int i3, String str3, String str4, String str5, boolean z, boolean z2, int i4, String str6, int i5, String str7, String str8, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0 : i, (i6 & 2) != 0 ? 0 : i2, (i6 & 4) != 0 ? "" : str, (i6 & 8) != 0 ? "" : str2, (i6 & 16) != 0 ? 0 : i3, (i6 & 32) != 0 ? "" : str3, (i6 & 64) != 0 ? "" : str4, (i6 & 128) != 0 ? "" : str5, (i6 & 256) != 0 ? false : z, (i6 & 512) != 0 ? false : z2, (i6 & 1024) != 0 ? 0 : i4, (i6 & 2048) != 0 ? "" : str6, (i6 & 4096) == 0 ? i5 : 0, (i6 & 8192) == 0 ? str7 : "", (i6 & 16384) != 0 ? null : str8);
    }

    public final int getIdColeccion() {
        return this.idColeccion;
    }

    public final void setIdColeccion(int i) {
        this.idColeccion = i;
    }

    public final int getIdLista() {
        return this.idLista;
    }

    public final void setIdLista(int i) {
        this.idLista = i;
    }

    public final String getTitulo() {
        return this.titulo;
    }

    public final void setTitulo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.titulo = str;
    }

    public final String getDescripcion() {
        return this.descripcion;
    }

    public final void setDescripcion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.descripcion = str;
    }

    public final int getAccion() {
        return this.accion;
    }

    public final void setAccion(int i) {
        this.accion = i;
    }

    public final String getReglas() {
        return this.reglas;
    }

    public final void setReglas(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reglas = str;
    }

    public final String getEstatus() {
        return this.estatus;
    }

    public final void setEstatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.estatus = str;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public final boolean getEsCarrusel() {
        return this.esCarrusel;
    }

    public final void setEsCarrusel(boolean z) {
        this.esCarrusel = z;
    }

    public final boolean getEsCliente() {
        return this.esCliente;
    }

    public final void setEsCliente(boolean z) {
        this.esCliente = z;
    }

    public final int getOrden() {
        return this.orden;
    }

    public final void setOrden(int i) {
        this.orden = i;
    }

    public final String getFechaCreacion() {
        return this.fechaCreacion;
    }

    public final void setFechaCreacion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fechaCreacion = str;
    }

    public final int getPlantillaMenu() {
        return this.plantillaMenu;
    }

    public final void setPlantillaMenu(int i) {
        this.plantillaMenu = i;
    }

    public final String getMetadata() {
        return this.metadata;
    }

    public final void setMetadata(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.metadata = str;
    }

    public final String getCarrusel() {
        return this.carrusel;
    }

    public final void setCarrusel(String str) {
        this.carrusel = str;
    }

    public final ActionCollection getAccionEnum() {
        Object obj;
        Iterator<E> it = ActionCollection.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((ActionCollection) obj).getValue() == this.accion) {
                break;
            }
        }
        ActionCollection actionCollection = (ActionCollection) obj;
        return actionCollection == null ? ActionCollection.SIN_ACCION : actionCollection;
    }
}
