package com.grupopakar.zapateriaspakarapp.dto;

import androidx.camera.video.AudioStats;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: ProductDTO.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bk\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u009f\u00012\u00020\u0001:\u0004\u009e\u0001\u009f\u0001Bá\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f\u0012\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u001f\u0012\b\b\u0002\u0010#\u001a\u00020\u001a\u0012\b\b\u0002\u0010$\u001a\u00020%\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b'\u0010(BÇ\u0002\b\u0010\u0012\u0006\u0010)\u001a\u00020%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0011\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u0011\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f\u0012\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u001f\u0012\u0006\u0010#\u001a\u00020\u001a\u0012\u0006\u0010$\u001a\u00020%\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010*\u001a\u0004\u0018\u00010+¢\u0006\u0004\b'\u0010,J\u0006\u0010r\u001a\u00020\u0003J\u0006\u0010I\u001a\u00020\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010t\u001a\u00020\u0003HÆ\u0003J\t\u0010u\u001a\u00020\u0003HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010x\u001a\u00020\u0003HÆ\u0003J\t\u0010y\u001a\u00020\u0003HÆ\u0003J\t\u0010z\u001a\u00020\u0003HÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010}\u001a\u00020\u0003HÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020\u0011HÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010\u0082\u0001\u001a\u00020\u0003HÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010\u0087\u0001\u001a\u00020\u0011HÆ\u0003J\n\u0010\u0088\u0001\u001a\u00020\u001aHÆ\u0003J\n\u0010\u0089\u0001\u001a\u00020\u0011HÆ\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010\u008c\u0001\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fHÆ\u0003J\u0012\u0010\u008d\u0001\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u001fHÆ\u0003J\n\u0010\u008e\u0001\u001a\u00020\u001aHÆ\u0003J\n\u0010\u008f\u0001\u001a\u00020%HÆ\u0003J\f\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jä\u0002\u0010\u0091\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00112\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00112\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u001f2\b\b\u0002\u0010#\u001a\u00020\u001a2\b\b\u0002\u0010$\u001a\u00020%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0015\u0010\u0092\u0001\u001a\u00020\u001a2\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u0094\u0001\u001a\u00020%HÖ\u0001J\n\u0010\u0095\u0001\u001a\u00020\u0003HÖ\u0001J-\u0010\u0096\u0001\u001a\u00030\u0097\u00012\u0007\u0010\u0098\u0001\u001a\u00020\u00002\b\u0010\u0099\u0001\u001a\u00030\u009a\u00012\b\u0010\u009b\u0001\u001a\u00030\u009c\u0001H\u0001¢\u0006\u0003\b\u009d\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010.\"\u0004\b2\u00100R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010.\"\u0004\b4\u00100R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010.\"\u0004\b6\u00100R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010.\"\u0004\b8\u00100R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010.\"\u0004\b:\u00100R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010.\"\u0004\b<\u00100R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010.\"\u0004\b>\u00100R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010.\"\u0004\b@\u00100R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010.\"\u0004\bB\u00100R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010.\"\u0004\bD\u00100R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010.\"\u0004\bF\u00100R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010.\"\u0004\bH\u00100R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010.\"\u0004\bN\u00100R\u001a\u0010\u0013\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010.\"\u0004\bP\u00100R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010.\"\u0004\bR\u00100R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010.\"\u0004\bT\u00100R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010.\"\u0004\bV\u00100R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010.\"\u0004\bX\u00100R\u001a\u0010\u0018\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010J\"\u0004\bZ\u0010LR\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u001a\u0010\u001b\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010J\"\u0004\b`\u0010LR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010.\"\u0004\bb\u00100R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010.\"\u0004\bd\u00100R\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010!\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010f\"\u0004\bj\u0010hR\u001a\u0010#\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\\\"\u0004\bl\u0010^R\u001a\u0010$\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u0013\u0010&\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bq\u0010.¨\u0006 \u0001"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;", "", "codigoVisible", "", "codigo", "llave", "talla", "marca", "nombreMarca", "modelo", "nombreColor", "color", "hexColor", "corridaVisible", "corrida", "material", "precio", "", "nombreComercial", ImagesContract.URL, "tipo", "tacon", "dimensiones", "promocionTexto", "descuento", "oferta", "", "precioOferta", "descuentoDoble", "descuentoTexto", "tallasDisponibles", "", "Lcom/grupopakar/zapateriaspakarapp/dto/SizeDTO;", "filtros", "Lcom/grupopakar/zapateriaspakarapp/dto/FilterDTO;", "esFavorito", "inventario", "", "codigoVariante", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DZDLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZILjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DZDLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCodigoVisible", "()Ljava/lang/String;", "setCodigoVisible", "(Ljava/lang/String;)V", "getCodigo", "setCodigo", "getLlave", "setLlave", "getTalla", "setTalla", "getMarca", "setMarca", "getNombreMarca", "setNombreMarca", "getModelo", "setModelo", "getNombreColor", "setNombreColor", "getColor", "setColor", "getHexColor", "setHexColor", "getCorridaVisible", "setCorridaVisible", "getCorrida", "setCorrida", "getMaterial", "setMaterial", "getPrecio", "()D", "setPrecio", "(D)V", "getNombreComercial", "setNombreComercial", "getUrl", "setUrl", "getTipo", "setTipo", "getTacon", "setTacon", "getDimensiones", "setDimensiones", "getPromocionTexto", "setPromocionTexto", "getDescuento", "setDescuento", "getOferta", "()Z", "setOferta", "(Z)V", "getPrecioOferta", "setPrecioOferta", "getDescuentoDoble", "setDescuentoDoble", "getDescuentoTexto", "setDescuentoTexto", "getTallasDisponibles", "()Ljava/util/List;", "setTallasDisponibles", "(Ljava/util/List;)V", "getFiltros", "setFiltros", "getEsFavorito", "setEsFavorito", "getInventario", "()I", "setInventario", "(I)V", "getCodigoVariante", "getDescripcionProducto", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class ProductDTO {
    private String codigo;
    private final String codigoVariante;
    private String codigoVisible;
    private String color;
    private String corrida;
    private String corridaVisible;
    private double descuento;
    private String descuentoDoble;
    private String descuentoTexto;
    private String dimensiones;
    private boolean esFavorito;
    private List<FilterDTO> filtros;
    private String hexColor;
    private int inventario;
    private String llave;
    private String marca;
    private String material;
    private String modelo;
    private String nombreColor;
    private String nombreComercial;
    private String nombreMarca;
    private boolean oferta;
    private double precio;
    private double precioOferta;
    private String promocionTexto;
    private String tacon;
    private String talla;
    private List<SizeDTO> tallasDisponibles;
    private String tipo;
    private String url;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.grupopakar.zapateriaspakarapp.dto.ProductDTO$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = ProductDTO._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.grupopakar.zapateriaspakarapp.dto.ProductDTO$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = ProductDTO._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), null, null, null};

    public ProductDTO() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, AudioStats.AUDIO_AMPLITUDE_NONE, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, AudioStats.AUDIO_AMPLITUDE_NONE, false, AudioStats.AUDIO_AMPLITUDE_NONE, (String) null, (String) null, (List) null, (List) null, false, 0, (String) null, LockFreeTaskQueueCore.MAX_CAPACITY_MASK, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(SizeDTO$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(FilterDTO$$serializer.INSTANCE);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCodigoVisible() {
        return this.codigoVisible;
    }

    /* renamed from: component10, reason: from getter */
    public final String getHexColor() {
        return this.hexColor;
    }

    /* renamed from: component11, reason: from getter */
    public final String getCorridaVisible() {
        return this.corridaVisible;
    }

    /* renamed from: component12, reason: from getter */
    public final String getCorrida() {
        return this.corrida;
    }

    /* renamed from: component13, reason: from getter */
    public final String getMaterial() {
        return this.material;
    }

    /* renamed from: component14, reason: from getter */
    public final double getPrecio() {
        return this.precio;
    }

    /* renamed from: component15, reason: from getter */
    public final String getNombreComercial() {
        return this.nombreComercial;
    }

    /* renamed from: component16, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component17, reason: from getter */
    public final String getTipo() {
        return this.tipo;
    }

    /* renamed from: component18, reason: from getter */
    public final String getTacon() {
        return this.tacon;
    }

    /* renamed from: component19, reason: from getter */
    public final String getDimensiones() {
        return this.dimensiones;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCodigo() {
        return this.codigo;
    }

    /* renamed from: component20, reason: from getter */
    public final String getPromocionTexto() {
        return this.promocionTexto;
    }

    /* renamed from: component21, reason: from getter */
    public final double getDescuento() {
        return this.descuento;
    }

    /* renamed from: component22, reason: from getter */
    public final boolean getOferta() {
        return this.oferta;
    }

    /* renamed from: component23, reason: from getter */
    public final double getPrecioOferta() {
        return this.precioOferta;
    }

    /* renamed from: component24, reason: from getter */
    public final String getDescuentoDoble() {
        return this.descuentoDoble;
    }

    /* renamed from: component25, reason: from getter */
    public final String getDescuentoTexto() {
        return this.descuentoTexto;
    }

    public final List<SizeDTO> component26() {
        return this.tallasDisponibles;
    }

    public final List<FilterDTO> component27() {
        return this.filtros;
    }

    /* renamed from: component28, reason: from getter */
    public final boolean getEsFavorito() {
        return this.esFavorito;
    }

    /* renamed from: component29, reason: from getter */
    public final int getInventario() {
        return this.inventario;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLlave() {
        return this.llave;
    }

    /* renamed from: component30, reason: from getter */
    public final String getCodigoVariante() {
        return this.codigoVariante;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTalla() {
        return this.talla;
    }

    /* renamed from: component5, reason: from getter */
    public final String getMarca() {
        return this.marca;
    }

    /* renamed from: component6, reason: from getter */
    public final String getNombreMarca() {
        return this.nombreMarca;
    }

    /* renamed from: component7, reason: from getter */
    public final String getModelo() {
        return this.modelo;
    }

    /* renamed from: component8, reason: from getter */
    public final String getNombreColor() {
        return this.nombreColor;
    }

    /* renamed from: component9, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    public final ProductDTO copy(String codigoVisible, String codigo, String llave, String talla, String marca, String nombreMarca, String modelo, String nombreColor, String color, String hexColor, String corridaVisible, String corrida, String material, double precio, String nombreComercial, String url, String tipo, String tacon, String dimensiones, String promocionTexto, double descuento, boolean oferta, double precioOferta, String descuentoDoble, String descuentoTexto, List<SizeDTO> tallasDisponibles, List<FilterDTO> filtros, boolean esFavorito, int inventario, String codigoVariante) {
        Intrinsics.checkNotNullParameter(codigo, "codigo");
        Intrinsics.checkNotNullParameter(llave, "llave");
        Intrinsics.checkNotNullParameter(nombreMarca, "nombreMarca");
        Intrinsics.checkNotNullParameter(modelo, "modelo");
        Intrinsics.checkNotNullParameter(nombreColor, "nombreColor");
        Intrinsics.checkNotNullParameter(corridaVisible, "corridaVisible");
        Intrinsics.checkNotNullParameter(url, "url");
        return new ProductDTO(codigoVisible, codigo, llave, talla, marca, nombreMarca, modelo, nombreColor, color, hexColor, corridaVisible, corrida, material, precio, nombreComercial, url, tipo, tacon, dimensiones, promocionTexto, descuento, oferta, precioOferta, descuentoDoble, descuentoTexto, tallasDisponibles, filtros, esFavorito, inventario, codigoVariante);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductDTO)) {
            return false;
        }
        ProductDTO productDTO = (ProductDTO) other;
        return Intrinsics.areEqual(this.codigoVisible, productDTO.codigoVisible) && Intrinsics.areEqual(this.codigo, productDTO.codigo) && Intrinsics.areEqual(this.llave, productDTO.llave) && Intrinsics.areEqual(this.talla, productDTO.talla) && Intrinsics.areEqual(this.marca, productDTO.marca) && Intrinsics.areEqual(this.nombreMarca, productDTO.nombreMarca) && Intrinsics.areEqual(this.modelo, productDTO.modelo) && Intrinsics.areEqual(this.nombreColor, productDTO.nombreColor) && Intrinsics.areEqual(this.color, productDTO.color) && Intrinsics.areEqual(this.hexColor, productDTO.hexColor) && Intrinsics.areEqual(this.corridaVisible, productDTO.corridaVisible) && Intrinsics.areEqual(this.corrida, productDTO.corrida) && Intrinsics.areEqual(this.material, productDTO.material) && Double.compare(this.precio, productDTO.precio) == 0 && Intrinsics.areEqual(this.nombreComercial, productDTO.nombreComercial) && Intrinsics.areEqual(this.url, productDTO.url) && Intrinsics.areEqual(this.tipo, productDTO.tipo) && Intrinsics.areEqual(this.tacon, productDTO.tacon) && Intrinsics.areEqual(this.dimensiones, productDTO.dimensiones) && Intrinsics.areEqual(this.promocionTexto, productDTO.promocionTexto) && Double.compare(this.descuento, productDTO.descuento) == 0 && this.oferta == productDTO.oferta && Double.compare(this.precioOferta, productDTO.precioOferta) == 0 && Intrinsics.areEqual(this.descuentoDoble, productDTO.descuentoDoble) && Intrinsics.areEqual(this.descuentoTexto, productDTO.descuentoTexto) && Intrinsics.areEqual(this.tallasDisponibles, productDTO.tallasDisponibles) && Intrinsics.areEqual(this.filtros, productDTO.filtros) && this.esFavorito == productDTO.esFavorito && this.inventario == productDTO.inventario && Intrinsics.areEqual(this.codigoVariante, productDTO.codigoVariante);
    }

    public int hashCode() {
        String str = this.codigoVisible;
        int hashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.codigo.hashCode()) * 31) + this.llave.hashCode()) * 31;
        String str2 = this.talla;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.marca;
        int hashCode3 = (((((((hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.nombreMarca.hashCode()) * 31) + this.modelo.hashCode()) * 31) + this.nombreColor.hashCode()) * 31;
        String str4 = this.color;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.hexColor;
        int hashCode5 = (((hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.corridaVisible.hashCode()) * 31;
        String str6 = this.corrida;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.material;
        int hashCode7 = (((hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + Double.hashCode(this.precio)) * 31;
        String str8 = this.nombreComercial;
        int hashCode8 = (((hashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.url.hashCode()) * 31;
        String str9 = this.tipo;
        int hashCode9 = (hashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.tacon;
        int hashCode10 = (hashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.dimensiones;
        int hashCode11 = (hashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.promocionTexto;
        int hashCode12 = (((((((hashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31) + Double.hashCode(this.descuento)) * 31) + Boolean.hashCode(this.oferta)) * 31) + Double.hashCode(this.precioOferta)) * 31;
        String str13 = this.descuentoDoble;
        int hashCode13 = (hashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.descuentoTexto;
        int hashCode14 = (hashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        List<SizeDTO> list = this.tallasDisponibles;
        int hashCode15 = (hashCode14 + (list == null ? 0 : list.hashCode())) * 31;
        List<FilterDTO> list2 = this.filtros;
        int hashCode16 = (((((hashCode15 + (list2 == null ? 0 : list2.hashCode())) * 31) + Boolean.hashCode(this.esFavorito)) * 31) + Integer.hashCode(this.inventario)) * 31;
        String str15 = this.codigoVariante;
        return hashCode16 + (str15 != null ? str15.hashCode() : 0);
    }

    public String toString() {
        return "ProductDTO(codigoVisible=" + this.codigoVisible + ", codigo=" + this.codigo + ", llave=" + this.llave + ", talla=" + this.talla + ", marca=" + this.marca + ", nombreMarca=" + this.nombreMarca + ", modelo=" + this.modelo + ", nombreColor=" + this.nombreColor + ", color=" + this.color + ", hexColor=" + this.hexColor + ", corridaVisible=" + this.corridaVisible + ", corrida=" + this.corrida + ", material=" + this.material + ", precio=" + this.precio + ", nombreComercial=" + this.nombreComercial + ", url=" + this.url + ", tipo=" + this.tipo + ", tacon=" + this.tacon + ", dimensiones=" + this.dimensiones + ", promocionTexto=" + this.promocionTexto + ", descuento=" + this.descuento + ", oferta=" + this.oferta + ", precioOferta=" + this.precioOferta + ", descuentoDoble=" + this.descuentoDoble + ", descuentoTexto=" + this.descuentoTexto + ", tallasDisponibles=" + this.tallasDisponibles + ", filtros=" + this.filtros + ", esFavorito=" + this.esFavorito + ", inventario=" + this.inventario + ", codigoVariante=" + this.codigoVariante + ")";
    }

    /* compiled from: ProductDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ProductDTO> serializer() {
            return ProductDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ProductDTO(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, double d, String str14, String str15, String str16, String str17, String str18, String str19, double d2, boolean z, double d3, String str20, String str21, List list, List list2, boolean z2, int i2, String str22, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.codigoVisible = null;
        } else {
            this.codigoVisible = str;
        }
        if ((i & 2) == 0) {
            this.codigo = "";
        } else {
            this.codigo = str2;
        }
        if ((i & 4) == 0) {
            this.llave = "";
        } else {
            this.llave = str3;
        }
        if ((i & 8) == 0) {
            this.talla = null;
        } else {
            this.talla = str4;
        }
        if ((i & 16) == 0) {
            this.marca = null;
        } else {
            this.marca = str5;
        }
        if ((i & 32) == 0) {
            this.nombreMarca = "";
        } else {
            this.nombreMarca = str6;
        }
        if ((i & 64) == 0) {
            this.modelo = "";
        } else {
            this.modelo = str7;
        }
        if ((i & 128) == 0) {
            this.nombreColor = "";
        } else {
            this.nombreColor = str8;
        }
        if ((i & 256) == 0) {
            this.color = null;
        } else {
            this.color = str9;
        }
        if ((i & 512) == 0) {
            this.hexColor = null;
        } else {
            this.hexColor = str10;
        }
        if ((i & 1024) == 0) {
            this.corridaVisible = "";
        } else {
            this.corridaVisible = str11;
        }
        if ((i & 2048) == 0) {
            this.corrida = null;
        } else {
            this.corrida = str12;
        }
        if ((i & 4096) == 0) {
            this.material = null;
        } else {
            this.material = str13;
        }
        int i3 = i & 8192;
        double d4 = AudioStats.AUDIO_AMPLITUDE_NONE;
        if (i3 == 0) {
            this.precio = AudioStats.AUDIO_AMPLITUDE_NONE;
        } else {
            this.precio = d;
        }
        if ((i & 16384) == 0) {
            this.nombreComercial = null;
        } else {
            this.nombreComercial = str14;
        }
        if ((32768 & i) == 0) {
            this.url = "";
        } else {
            this.url = str15;
        }
        if ((65536 & i) == 0) {
            this.tipo = null;
        } else {
            this.tipo = str16;
        }
        if ((131072 & i) == 0) {
            this.tacon = null;
        } else {
            this.tacon = str17;
        }
        if ((262144 & i) == 0) {
            this.dimensiones = null;
        } else {
            this.dimensiones = str18;
        }
        if ((524288 & i) == 0) {
            this.promocionTexto = null;
        } else {
            this.promocionTexto = str19;
        }
        if ((1048576 & i) == 0) {
            this.descuento = AudioStats.AUDIO_AMPLITUDE_NONE;
        } else {
            this.descuento = d2;
        }
        if ((2097152 & i) == 0) {
            this.oferta = false;
        } else {
            this.oferta = z;
        }
        this.precioOferta = (4194304 & i) != 0 ? d3 : d4;
        if ((8388608 & i) == 0) {
            this.descuentoDoble = null;
        } else {
            this.descuentoDoble = str20;
        }
        if ((16777216 & i) == 0) {
            this.descuentoTexto = null;
        } else {
            this.descuentoTexto = str21;
        }
        if ((33554432 & i) == 0) {
            this.tallasDisponibles = null;
        } else {
            this.tallasDisponibles = list;
        }
        if ((67108864 & i) == 0) {
            this.filtros = null;
        } else {
            this.filtros = list2;
        }
        if ((134217728 & i) == 0) {
            this.esFavorito = false;
        } else {
            this.esFavorito = z2;
        }
        if ((268435456 & i) == 0) {
            this.inventario = 0;
        } else {
            this.inventario = i2;
        }
        if ((i & 536870912) == 0) {
            this.codigoVariante = null;
        } else {
            this.codigoVariante = str22;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(ProductDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.codigoVisible != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.codigoVisible);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.codigo, "")) {
            output.encodeStringElement(serialDesc, 1, self.codigo);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.llave, "")) {
            output.encodeStringElement(serialDesc, 2, self.llave);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.talla != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.talla);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.marca != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.marca);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.nombreMarca, "")) {
            output.encodeStringElement(serialDesc, 5, self.nombreMarca);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.modelo, "")) {
            output.encodeStringElement(serialDesc, 6, self.modelo);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.nombreColor, "")) {
            output.encodeStringElement(serialDesc, 7, self.nombreColor);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.color != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.color);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.hexColor != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.hexColor);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || !Intrinsics.areEqual(self.corridaVisible, "")) {
            output.encodeStringElement(serialDesc, 10, self.corridaVisible);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.corrida != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.corrida);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.material != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, StringSerializer.INSTANCE, self.material);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || Double.compare(self.precio, AudioStats.AUDIO_AMPLITUDE_NONE) != 0) {
            output.encodeDoubleElement(serialDesc, 13, self.precio);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.nombreComercial != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, StringSerializer.INSTANCE, self.nombreComercial);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || !Intrinsics.areEqual(self.url, "")) {
            output.encodeStringElement(serialDesc, 15, self.url);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.tipo != null) {
            output.encodeNullableSerializableElement(serialDesc, 16, StringSerializer.INSTANCE, self.tipo);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.tacon != null) {
            output.encodeNullableSerializableElement(serialDesc, 17, StringSerializer.INSTANCE, self.tacon);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || self.dimensiones != null) {
            output.encodeNullableSerializableElement(serialDesc, 18, StringSerializer.INSTANCE, self.dimensiones);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 19) || self.promocionTexto != null) {
            output.encodeNullableSerializableElement(serialDesc, 19, StringSerializer.INSTANCE, self.promocionTexto);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 20) || Double.compare(self.descuento, AudioStats.AUDIO_AMPLITUDE_NONE) != 0) {
            output.encodeDoubleElement(serialDesc, 20, self.descuento);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 21) || self.oferta) {
            output.encodeBooleanElement(serialDesc, 21, self.oferta);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 22) || Double.compare(self.precioOferta, AudioStats.AUDIO_AMPLITUDE_NONE) != 0) {
            output.encodeDoubleElement(serialDesc, 22, self.precioOferta);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 23) || self.descuentoDoble != null) {
            output.encodeNullableSerializableElement(serialDesc, 23, StringSerializer.INSTANCE, self.descuentoDoble);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 24) || self.descuentoTexto != null) {
            output.encodeNullableSerializableElement(serialDesc, 24, StringSerializer.INSTANCE, self.descuentoTexto);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 25) || self.tallasDisponibles != null) {
            output.encodeNullableSerializableElement(serialDesc, 25, lazyArr[25].getValue(), self.tallasDisponibles);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 26) || self.filtros != null) {
            output.encodeNullableSerializableElement(serialDesc, 26, lazyArr[26].getValue(), self.filtros);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 27) || self.esFavorito) {
            output.encodeBooleanElement(serialDesc, 27, self.esFavorito);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 28) || self.inventario != 0) {
            output.encodeIntElement(serialDesc, 28, self.inventario);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 29) && self.codigoVariante == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 29, StringSerializer.INSTANCE, self.codigoVariante);
    }

    public ProductDTO(String str, String codigo, String llave, String str2, String str3, String nombreMarca, String modelo, String nombreColor, String str4, String str5, String corridaVisible, String str6, String str7, double d, String str8, String url, String str9, String str10, String str11, String str12, double d2, boolean z, double d3, String str13, String str14, List<SizeDTO> list, List<FilterDTO> list2, boolean z2, int i, String str15) {
        Intrinsics.checkNotNullParameter(codigo, "codigo");
        Intrinsics.checkNotNullParameter(llave, "llave");
        Intrinsics.checkNotNullParameter(nombreMarca, "nombreMarca");
        Intrinsics.checkNotNullParameter(modelo, "modelo");
        Intrinsics.checkNotNullParameter(nombreColor, "nombreColor");
        Intrinsics.checkNotNullParameter(corridaVisible, "corridaVisible");
        Intrinsics.checkNotNullParameter(url, "url");
        this.codigoVisible = str;
        this.codigo = codigo;
        this.llave = llave;
        this.talla = str2;
        this.marca = str3;
        this.nombreMarca = nombreMarca;
        this.modelo = modelo;
        this.nombreColor = nombreColor;
        this.color = str4;
        this.hexColor = str5;
        this.corridaVisible = corridaVisible;
        this.corrida = str6;
        this.material = str7;
        this.precio = d;
        this.nombreComercial = str8;
        this.url = url;
        this.tipo = str9;
        this.tacon = str10;
        this.dimensiones = str11;
        this.promocionTexto = str12;
        this.descuento = d2;
        this.oferta = z;
        this.precioOferta = d3;
        this.descuentoDoble = str13;
        this.descuentoTexto = str14;
        this.tallasDisponibles = list;
        this.filtros = list2;
        this.esFavorito = z2;
        this.inventario = i;
        this.codigoVariante = str15;
    }

    public /* synthetic */ ProductDTO(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, double d, String str14, String str15, String str16, String str17, String str18, String str19, double d2, boolean z, double d3, String str20, String str21, List list, List list2, boolean z2, int i, String str22, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? "" : str7, (i2 & 128) != 0 ? "" : str8, (i2 & 256) != 0 ? null : str9, (i2 & 512) != 0 ? null : str10, (i2 & 1024) != 0 ? "" : str11, (i2 & 2048) != 0 ? null : str12, (i2 & 4096) != 0 ? null : str13, (i2 & 8192) != 0 ? 0.0d : d, (i2 & 16384) != 0 ? null : str14, (i2 & 32768) == 0 ? str15 : "", (i2 & 65536) != 0 ? null : str16, (i2 & 131072) != 0 ? null : str17, (i2 & 262144) != 0 ? null : str18, (i2 & 524288) != 0 ? null : str19, (i2 & 1048576) != 0 ? 0.0d : d2, (i2 & 2097152) != 0 ? false : z, (i2 & 4194304) == 0 ? d3 : AudioStats.AUDIO_AMPLITUDE_NONE, (i2 & 8388608) != 0 ? null : str20, (i2 & 16777216) != 0 ? null : str21, (i2 & 33554432) != 0 ? null : list, (i2 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? null : list2, (i2 & 134217728) != 0 ? false : z2, (i2 & 268435456) == 0 ? i : 0, (i2 & 536870912) != 0 ? null : str22);
    }

    public final String getCodigoVisible() {
        return this.codigoVisible;
    }

    public final void setCodigoVisible(String str) {
        this.codigoVisible = str;
    }

    public final String getCodigo() {
        return this.codigo;
    }

    public final void setCodigo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.codigo = str;
    }

    public final String getLlave() {
        return this.llave;
    }

    public final void setLlave(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.llave = str;
    }

    public final String getTalla() {
        return this.talla;
    }

    public final void setTalla(String str) {
        this.talla = str;
    }

    public final String getMarca() {
        return this.marca;
    }

    public final void setMarca(String str) {
        this.marca = str;
    }

    public final String getNombreMarca() {
        return this.nombreMarca;
    }

    public final void setNombreMarca(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nombreMarca = str;
    }

    public final String getModelo() {
        return this.modelo;
    }

    public final void setModelo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.modelo = str;
    }

    public final String getNombreColor() {
        return this.nombreColor;
    }

    public final void setNombreColor(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nombreColor = str;
    }

    public final String getColor() {
        return this.color;
    }

    public final void setColor(String str) {
        this.color = str;
    }

    public final String getHexColor() {
        return this.hexColor;
    }

    public final void setHexColor(String str) {
        this.hexColor = str;
    }

    public final String getCorridaVisible() {
        return this.corridaVisible;
    }

    public final void setCorridaVisible(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.corridaVisible = str;
    }

    public final String getCorrida() {
        return this.corrida;
    }

    public final void setCorrida(String str) {
        this.corrida = str;
    }

    public final String getMaterial() {
        return this.material;
    }

    public final void setMaterial(String str) {
        this.material = str;
    }

    public final double getPrecio() {
        return this.precio;
    }

    public final void setPrecio(double d) {
        this.precio = d;
    }

    public final String getNombreComercial() {
        return this.nombreComercial;
    }

    public final void setNombreComercial(String str) {
        this.nombreComercial = str;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public final String getTipo() {
        return this.tipo;
    }

    public final void setTipo(String str) {
        this.tipo = str;
    }

    public final String getTacon() {
        return this.tacon;
    }

    public final void setTacon(String str) {
        this.tacon = str;
    }

    public final String getDimensiones() {
        return this.dimensiones;
    }

    public final void setDimensiones(String str) {
        this.dimensiones = str;
    }

    public final String getPromocionTexto() {
        return this.promocionTexto;
    }

    public final void setPromocionTexto(String str) {
        this.promocionTexto = str;
    }

    public final double getDescuento() {
        return this.descuento;
    }

    public final void setDescuento(double d) {
        this.descuento = d;
    }

    public final boolean getOferta() {
        return this.oferta;
    }

    public final void setOferta(boolean z) {
        this.oferta = z;
    }

    public final double getPrecioOferta() {
        return this.precioOferta;
    }

    public final void setPrecioOferta(double d) {
        this.precioOferta = d;
    }

    public final String getDescuentoDoble() {
        return this.descuentoDoble;
    }

    public final void setDescuentoDoble(String str) {
        this.descuentoDoble = str;
    }

    public final String getDescuentoTexto() {
        return this.descuentoTexto;
    }

    public final void setDescuentoTexto(String str) {
        this.descuentoTexto = str;
    }

    public final List<SizeDTO> getTallasDisponibles() {
        return this.tallasDisponibles;
    }

    public final void setTallasDisponibles(List<SizeDTO> list) {
        this.tallasDisponibles = list;
    }

    public final List<FilterDTO> getFiltros() {
        return this.filtros;
    }

    public final void setFiltros(List<FilterDTO> list) {
        this.filtros = list;
    }

    public final boolean getEsFavorito() {
        return this.esFavorito;
    }

    public final void setEsFavorito(boolean z) {
        this.esFavorito = z;
    }

    public final int getInventario() {
        return this.inventario;
    }

    public final void setInventario(int i) {
        this.inventario = i;
    }

    public final String getCodigoVariante() {
        return this.codigoVariante;
    }

    public final String getDescripcionProducto() {
        return this.nombreMarca + " / " + this.modelo + " / " + this.nombreColor;
    }

    /* renamed from: getPrecio, reason: collision with other method in class */
    public final String m8201getPrecio() {
        double d = this.descuento;
        if (d > AudioStats.AUDIO_AMPLITUDE_NONE) {
            return this.precioOferta + " (Descuento: " + d + ")";
        }
        return String.valueOf(Double.valueOf(this.precio));
    }
}
